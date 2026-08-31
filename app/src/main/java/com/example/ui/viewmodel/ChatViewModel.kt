package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.db.AppDatabase
import com.example.data.db.ChatMessageEntity
import com.example.data.db.ChatSessionEntity
import com.example.data.repository.ChatRepository
import com.example.util.TtsManager
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class DuoMode {
    DUO_MIXED,
    BIZU_ONLY,
    VOLT_ONLY
}

enum class AdviceVibe(val label: String, val description: String) {
    BALANCED("Balanced", "Equal blend of Bizu's grounded wisdom and Volt's high-energy swagger"),
    SERIOUS("Serious", "Heavily weights Bizu's calm, thoughtful, and mature practical guidance"),
    CHAOS("Chaos", "Maximum Volt high-octane hype, over-the-top swagger, and hilarious martial arts moves")
}

enum class GlassThemeMode {
    REACTIVE_SPEAKER, // Dynamically shifts frosted background tint between Bizu (Warm Zen) & Volt (Electric Surge)
    BIZU_ZEN,         // Bizu Lavender & Golden Honey aura
    VOLT_SURGE,       // Volt Electric Cyan & Ember aura
    DUO_FUSION,       // Balanced Dual Synergy aura
    OBSIDIAN_DEEP     // Classic Dark Frosted Obsidian
}

data class ChatUiState(
    val currentSessionId: String = "",
    val sessions: List<ChatSessionEntity> = emptyList(),
    val messages: List<ChatMessageEntity> = emptyList(),
    val isLoading: Boolean = false,
    val inputText: String = "",
    val activeMode: DuoMode = DuoMode.DUO_MIXED,
    val activeVibe: AdviceVibe = AdviceVibe.BALANCED,
    val atmosphereMode: GlassThemeMode = GlassThemeMode.REACTIVE_SPEAKER,
    val lastActiveSpeaker: String = "DUO", // "BIZU", "VOLT", "DUO"
    val showDossierDialog: Boolean = false,
    val showHistoryDrawer: Boolean = false,
    val showAtmosphereDialog: Boolean = false,
    val bizuVoteCount: Int = 0,
    val voltVoteCount: Int = 0,
    val bizuSpeechRate: Float = 0.88f,
    val voltSpeechRate: Float = 1.24f,
    val showVoiceSettingsDialog: Boolean = false,
    val speakingMessageId: Long? = null,
    val speakingCharacter: String? = null,
    val errorMessage: String? = null
)

class ChatViewModel(application: Application) : AndroidViewModel(application) {

    private val database = AppDatabase.getDatabase(application)
    private val repository = ChatRepository(database.chatDao())
    val ttsManager = TtsManager(application)

    private val _uiState = MutableStateFlow(ChatUiState())
    val uiState: StateFlow<ChatUiState> = _uiState.asStateFlow()

    private var messagesJob: Job? = null

    init {
        ttsManager.onSpeechStatusListener = { utteranceId, isSpeaking ->
            viewModelScope.launch {
                if (!isSpeaking) {
                    _uiState.update { currentState ->
                        if (currentState.speakingCharacter != null) {
                            currentState.copy(speakingMessageId = null, speakingCharacter = null)
                        } else {
                            currentState
                        }
                    }
                }
            }
        }

        viewModelScope.launch {
            repository.allSessions.collectLatest { sessionList ->
                _uiState.update { it.copy(sessions = sessionList) }
                if (_uiState.value.currentSessionId.isEmpty()) {
                    if (sessionList.isNotEmpty()) {
                        switchSession(sessionList.first().id)
                    } else {
                        createNewChat()
                    }
                }
            }
        }
    }

    fun switchSession(sessionId: String) {
        _uiState.update { it.copy(currentSessionId = sessionId, showHistoryDrawer = false) }
        messagesJob?.cancel()
        messagesJob = viewModelScope.launch {
            repository.getMessagesForSession(sessionId).collectLatest { msgs ->
                val bizuVotes = msgs.count { it.userVote == "BIZU" }
                val voltVotes = msgs.count { it.userVote == "VOLT" }
                _uiState.update {
                    it.copy(
                        messages = msgs,
                        bizuVoteCount = bizuVotes,
                        voltVoteCount = voltVotes
                    )
                }
            }
        }
    }

    fun createNewChat() {
        viewModelScope.launch {
            val newSession = repository.createNewSession()
            switchSession(newSession.id)
        }
    }

    fun deleteSession(sessionId: String) {
        viewModelScope.launch {
            repository.deleteSession(sessionId)
            if (_uiState.value.currentSessionId == sessionId) {
                val remaining = _uiState.value.sessions.filter { it.id != sessionId }
                if (remaining.isNotEmpty()) {
                    switchSession(remaining.first().id)
                } else {
                    createNewChat()
                }
            }
        }
    }

    fun updateInputText(text: String) {
        _uiState.update { it.copy(inputText = text) }
    }

    fun setMode(mode: DuoMode) {
        val speaker = when (mode) {
            DuoMode.BIZU_ONLY -> "BIZU"
            DuoMode.VOLT_ONLY -> "VOLT"
            DuoMode.DUO_MIXED -> _uiState.value.lastActiveSpeaker
        }
        _uiState.update { it.copy(activeMode = mode, lastActiveSpeaker = speaker) }
    }

    fun sendMessage(customPrompt: String? = null) {
        val promptToSend = customPrompt ?: _uiState.value.inputText.trim()
        if (promptToSend.isBlank() || _uiState.value.isLoading) return

        val sessionId = _uiState.value.currentSessionId
        if (sessionId.isEmpty()) return

        _uiState.update { it.copy(inputText = "", isLoading = true, errorMessage = null) }

        viewModelScope.launch {
            try {
                val sent = repository.sendPrompt(
                    sessionId = sessionId,
                    userPrompt = promptToSend,
                    conversationHistory = _uiState.value.messages,
                    vibe = _uiState.value.activeVibe.name
                )
                // In reactive atmosphere mode, set the active mood based on mode or alternating energy
                val speaker = when (_uiState.value.activeMode) {
                    DuoMode.BIZU_ONLY -> "BIZU"
                    DuoMode.VOLT_ONLY -> "VOLT"
                    DuoMode.DUO_MIXED -> if (_uiState.value.lastActiveSpeaker == "BIZU") "VOLT" else "BIZU"
                }
                _uiState.update { it.copy(lastActiveSpeaker = speaker) }
            } catch (e: Exception) {
                _uiState.update { it.copy(errorMessage = "Could not reach the duo: ${e.localizedMessage}") }
            } finally {
                _uiState.update { it.copy(isLoading = false) }
            }
        }
    }

    fun setVibe(vibe: AdviceVibe) {
        _uiState.update { it.copy(activeVibe = vibe) }
    }

    fun vote(messageId: Long, choice: String) {
        viewModelScope.launch {
            repository.voteResponse(messageId, choice)
            if (choice == "BIZU" || choice == "VOLT") {
                _uiState.update { it.copy(lastActiveSpeaker = choice) }
            }
        }
    }

    fun toggleFavorite(messageId: Long, currentFav: Boolean) {
        viewModelScope.launch {
            repository.toggleFavorite(messageId, !currentFav)
        }
    }

    fun deleteMessage(messageId: Long) {
        viewModelScope.launch {
            repository.deleteMessage(messageId)
        }
    }

    fun speak(messageId: Long, character: String, text: String) {
        if (_uiState.value.speakingMessageId == messageId && _uiState.value.speakingCharacter == character) {
            ttsManager.stop()
            _uiState.update { it.copy(speakingMessageId = null, speakingCharacter = null) }
            return
        }

        _uiState.update { it.copy(speakingMessageId = messageId, speakingCharacter = character, lastActiveSpeaker = character) }
        val utteranceId = "${character.lowercase()}_$messageId"
        if (character == "BIZU") {
            ttsManager.speakBizu(text, utteranceId)
        } else {
            ttsManager.speakVolt(text, utteranceId)
        }
    }

    fun speakBanter(messageId: Long, text: String) {
        if (_uiState.value.speakingMessageId == messageId && _uiState.value.speakingCharacter == "BANTER") {
            ttsManager.stop()
            _uiState.update { it.copy(speakingMessageId = null, speakingCharacter = null) }
            return
        }

        _uiState.update { it.copy(speakingMessageId = messageId, speakingCharacter = "BANTER", lastActiveSpeaker = "DUO") }
        val utteranceId = "banter_$messageId"
        ttsManager.speakBanter(text, utteranceId)
    }

    fun stopSpeaking() {
        ttsManager.stop()
        _uiState.update { it.copy(speakingMessageId = null, speakingCharacter = null) }
    }

    fun setAtmosphereMode(mode: GlassThemeMode) {
        _uiState.update { it.copy(atmosphereMode = mode) }
    }

    fun setAtmosphereDialogVisible(visible: Boolean) {
        _uiState.update { it.copy(showAtmosphereDialog = visible) }
    }

    fun setVoiceSettingsDialogVisible(visible: Boolean) {
        _uiState.update { it.copy(showVoiceSettingsDialog = visible) }
    }

    fun setBizuSpeechRate(rate: Float) {
        val clamped = (rate * 100).toInt() / 100f
        ttsManager.bizuSpeechRate = clamped
        _uiState.update { it.copy(bizuSpeechRate = clamped) }
    }

    fun setVoltSpeechRate(rate: Float) {
        val clamped = (rate * 100).toInt() / 100f
        ttsManager.voltSpeechRate = clamped
        _uiState.update { it.copy(voltSpeechRate = clamped) }
    }

    fun resetSpeechRates() {
        ttsManager.bizuSpeechRate = 0.88f
        ttsManager.voltSpeechRate = 1.24f
        _uiState.update { it.copy(bizuSpeechRate = 0.88f, voltSpeechRate = 1.24f) }
    }

    fun testBizuVoice(sampleText: String = "Take a gentle breath. We can navigate this dilemma together with calm and clarity.") {
        if (_uiState.value.speakingCharacter == "BIZU_TEST") {
            ttsManager.stop()
            _uiState.update { it.copy(speakingCharacter = null, speakingMessageId = null) }
        } else {
            _uiState.update { it.copy(speakingCharacter = "BIZU_TEST", speakingMessageId = -1L, lastActiveSpeaker = "BIZU") }
            ttsManager.speakBizu(sampleText, "bizu_test_preview")
        }
    }

    fun testVoltVoice(sampleText: String = "BOOM! Maximum voltage online! Let's conquer this challenge with style and swagger!") {
        if (_uiState.value.speakingCharacter == "VOLT_TEST") {
            ttsManager.stop()
            _uiState.update { it.copy(speakingCharacter = null, speakingMessageId = null) }
        } else {
            _uiState.update { it.copy(speakingCharacter = "VOLT_TEST", speakingMessageId = -2L, lastActiveSpeaker = "VOLT") }
            ttsManager.speakVolt(sampleText, "volt_test_preview")
        }
    }

    fun setFocusedSpeaker(speaker: String) {
        _uiState.update { it.copy(lastActiveSpeaker = speaker) }
    }

    fun setDossierDialogVisible(visible: Boolean) {
        _uiState.update { it.copy(showDossierDialog = visible) }
    }

    fun setHistoryDrawerVisible(visible: Boolean) {
        _uiState.update { it.copy(showHistoryDrawer = visible) }
    }

    override fun onCleared() {
        super.onCleared()
        ttsManager.shutdown()
    }
}
