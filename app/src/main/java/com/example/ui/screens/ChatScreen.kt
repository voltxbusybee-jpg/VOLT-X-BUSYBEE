package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.ElectricBolt
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.ui.components.AtmosphereThemeDialog
import com.example.ui.components.CharacterDossierDialog
import com.example.ui.components.ChatInputBar
import com.example.ui.components.DuoHeader
import com.example.ui.components.DuoMessageItem
import com.example.ui.components.HistoryBottomSheet
import com.example.ui.components.SuggestionChips
import com.example.ui.components.VoiceSettingsDialog
import com.example.ui.theme.BizuAuraGlowCenter
import com.example.ui.theme.BizuAuraGlowTop
import com.example.ui.theme.BizuPrimary
import com.example.ui.theme.BizuSecondary
import com.example.ui.theme.DarkBackground
import com.example.ui.theme.DarkSurfaceCard
import com.example.ui.theme.DuoAuraGlowCenter
import com.example.ui.theme.DuoAuraGlowTop
import com.example.ui.theme.FrostedBorderProminent
import com.example.ui.theme.FrostedGlowPurple
import com.example.ui.theme.GlassBackgroundBase
import com.example.ui.theme.GlassSurfaceCard
import com.example.ui.theme.GlassTextPrimary
import com.example.ui.theme.GlassTextSecondary
import com.example.ui.theme.ObsidianAuraGlowCenter
import com.example.ui.theme.ObsidianAuraGlowTop
import com.example.ui.theme.VoltAccent
import com.example.ui.theme.VoltAuraGlowCenter
import com.example.ui.theme.VoltAuraGlowTop
import com.example.ui.theme.VoltPrimary
import com.example.ui.theme.VoltSecondary
import com.example.ui.viewmodel.ChatViewModel
import com.example.ui.viewmodel.DuoMode
import com.example.ui.viewmodel.GlassThemeMode

@Composable
fun ChatScreen(
    viewModel: ChatViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val listState = rememberLazyListState()
    val snackbarHostState = remember { SnackbarHostState() }

    // Dynamic Atmosphere Mood Aura calculation
    val (targetTopGlow, targetCenterGlow) = when (uiState.atmosphereMode) {
        GlassThemeMode.BIZU_ZEN -> Pair(BizuAuraGlowTop, BizuAuraGlowCenter)
        GlassThemeMode.VOLT_SURGE -> Pair(VoltAuraGlowTop, VoltAuraGlowCenter)
        GlassThemeMode.DUO_FUSION -> Pair(DuoAuraGlowTop, DuoAuraGlowCenter)
        GlassThemeMode.OBSIDIAN_DEEP -> Pair(ObsidianAuraGlowTop, ObsidianAuraGlowCenter)
        GlassThemeMode.REACTIVE_SPEAKER -> {
            // Evaluates dynamically from the latest response/speaker or vote
            val effectiveSpeaker = when {
                uiState.speakingCharacter == "BIZU" -> "BIZU"
                uiState.speakingCharacter == "VOLT" -> "VOLT"
                uiState.activeMode == DuoMode.BIZU_ONLY -> "BIZU"
                uiState.activeMode == DuoMode.VOLT_ONLY -> "VOLT"
                uiState.lastActiveSpeaker == "BIZU" -> "BIZU"
                uiState.lastActiveSpeaker == "VOLT" -> "VOLT"
                else -> "DUO"
            }
            when (effectiveSpeaker) {
                "BIZU" -> Pair(BizuAuraGlowTop, BizuAuraGlowCenter)
                "VOLT" -> Pair(VoltAuraGlowTop, VoltAuraGlowCenter)
                else -> Pair(DuoAuraGlowTop, DuoAuraGlowCenter)
            }
        }
    }

    val animatedTopGlow by animateColorAsState(
        targetValue = targetTopGlow,
        animationSpec = tween(durationMillis = 800),
        label = "animatedTopGlow"
    )
    val animatedCenterGlow by animateColorAsState(
        targetValue = targetCenterGlow,
        animationSpec = tween(durationMillis = 800),
        label = "animatedCenterGlow"
    )

    // Scroll to bottom when messages update
    LaunchedEffect(uiState.messages.size, uiState.isLoading) {
        if (uiState.messages.isNotEmpty()) {
            listState.animateScrollToItem(uiState.messages.size - 1)
        }
    }

    LaunchedEffect(uiState.errorMessage) {
        uiState.errorMessage?.let { error ->
            snackbarHostState.showSnackbar(error)
        }
    }

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .windowInsetsPadding(WindowInsets.statusBars)
            .windowInsetsPadding(WindowInsets.navigationBars)
            .imePadding()
            .testTag("chat_screen"),
        containerColor = GlassBackgroundBase,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            DuoHeader(
                activeMode = uiState.activeMode,
                onModeChange = { viewModel.setMode(it) },
                activeVibe = uiState.activeVibe,
                onVibeChange = { viewModel.setVibe(it) },
                onOpenVoiceSettings = { viewModel.setVoiceSettingsDialogVisible(true) },
                onOpenHistory = { viewModel.setHistoryDrawerVisible(true) },
                onOpenDossier = { viewModel.setDossierDialogVisible(true) },
                onOpenAtmosphere = { viewModel.setAtmosphereDialogVisible(true) },
                onNewChat = { viewModel.createNewChat() },
                bizuVotes = uiState.bizuVoteCount,
                voltVotes = uiState.voltVoteCount,
                isGenerating = uiState.isLoading
            )
        },
        bottomBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            listOf(
                                Color.Transparent,
                                animatedCenterGlow.copy(alpha = 0.75f),
                                GlassBackgroundBase
                            )
                        )
                    )
            ) {
                // Quick suggestions when chat is short
                if (uiState.messages.size <= 2) {
                    SuggestionChips(
                        onSelectScenario = { prompt ->
                            viewModel.sendMessage(prompt)
                        }
                    )
                }

                ChatInputBar(
                    text = uiState.inputText,
                    onTextChange = { viewModel.updateInputText(it) },
                    onSend = { viewModel.sendMessage() },
                    isLoading = uiState.isLoading
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            animatedTopGlow.copy(alpha = 0.65f),
                            animatedCenterGlow.copy(alpha = 0.40f),
                            GlassBackgroundBase
                        ),
                        radius = 1400f
                    )
                )
                .padding(innerPadding)
        ) {
            if (uiState.messages.isEmpty()) {
                // Welcome Empty State
                WelcomeEmptyState(
                    onSelectScenario = { prompt ->
                        viewModel.sendMessage(prompt)
                    },
                    onOpenDossier = { viewModel.setDossierDialogVisible(true) }
                )
            } else {
                LazyColumn(
                    state = listState,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(uiState.messages, key = { it.id }) { message ->
                        DuoMessageItem(
                            message = message,
                            activeMode = uiState.activeMode,
                            isSpeakingBizu = uiState.speakingMessageId == message.id && uiState.speakingCharacter == "BIZU",
                            isSpeakingVolt = uiState.speakingMessageId == message.id && uiState.speakingCharacter == "VOLT",
                            isSpeakingBanter = uiState.speakingMessageId == message.id && uiState.speakingCharacter == "BANTER",
                            onSpeakBizu = { viewModel.speak(message.id, "BIZU", message.bizuText) },
                            onSpeakVolt = { viewModel.speak(message.id, "VOLT", message.voltText) },
                            onSpeakBanter = { viewModel.speakBanter(message.id, message.banterText) },
                            onVote = { choice -> viewModel.vote(message.id, choice) },
                            onToggleFavorite = { viewModel.toggleFavorite(message.id, message.isFavorite) },
                            onDelete = { viewModel.deleteMessage(message.id) }
                        )
                    }

                    // Generating indicator card
                    if (uiState.isLoading) {
                        item {
                            GeneratingIndicatorItem()
                        }
                    }

                    item {
                        Spacer(modifier = Modifier.height(16.dp))
                    }
                }
            }
        }
    }

    // Dialogs & Bottom Sheets
    if (uiState.showVoiceSettingsDialog) {
        VoiceSettingsDialog(
            bizuSpeedRate = uiState.bizuSpeechRate,
            voltSpeedRate = uiState.voltSpeechRate,
            isBizuTesting = uiState.speakingCharacter == "BIZU_TEST",
            isVoltTesting = uiState.speakingCharacter == "VOLT_TEST",
            onBizuSpeedChange = { viewModel.setBizuSpeechRate(it) },
            onVoltSpeedChange = { viewModel.setVoltSpeechRate(it) },
            onTestBizu = { viewModel.testBizuVoice() },
            onTestVolt = { viewModel.testVoltVoice() },
            onResetDefaults = { viewModel.resetSpeechRates() },
            onDismiss = { viewModel.setVoiceSettingsDialogVisible(false) }
        )
    }

    if (uiState.showAtmosphereDialog) {
        AtmosphereThemeDialog(
            currentMode = uiState.atmosphereMode,
            currentSpeakerTone = uiState.lastActiveSpeaker,
            onSelectMode = { viewModel.setAtmosphereMode(it) },
            onSetSpeakerMood = { viewModel.setFocusedSpeaker(it) },
            onDismiss = { viewModel.setAtmosphereDialogVisible(false) }
        )
    }

    if (uiState.showDossierDialog) {
        CharacterDossierDialog(
            onDismiss = { viewModel.setDossierDialogVisible(false) },
            onOpenVoiceSettings = { viewModel.setVoiceSettingsDialogVisible(true) }
        )
    }

    if (uiState.showHistoryDrawer) {
        HistoryBottomSheet(
            sessions = uiState.sessions,
            currentSessionId = uiState.currentSessionId,
            onSelectSession = { viewModel.switchSession(it) },
            onDeleteSession = { viewModel.deleteSession(it) },
            onNewChat = { viewModel.createNewChat() },
            onDismiss = { viewModel.setHistoryDrawerVisible(false) }
        )
    }
}

@Composable
private fun WelcomeEmptyState(
    onSelectScenario: (String) -> Unit,
    onOpenDossier: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Official App Logo Badge
        Box(
            modifier = Modifier
                .size(110.dp)
                .clip(CircleShape)
                .background(Color.Black)
                .border(
                    2.dp,
                    Brush.sweepGradient(listOf(VoltAccent, BizuPrimary, VoltPrimary, VoltAccent)),
                    CircleShape
                )
                .padding(2.dp),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.app_logo),
                contentDescription = "VOLT x BUSYBEE Official App Logo",
                modifier = Modifier
                    .fillMaxSize()
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Welcome to bizuxvolt",
            style = MaterialTheme.typography.headlineSmall.copy(
                fontWeight = FontWeight.Black,
                color = Color.White,
                fontSize = 22.sp
            ),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Ask any dilemma or thought to receive dual contrasting answers: Bizu's gentle wisdom vs. Volt's flashy, action-packed advice!",
            style = MaterialTheme.typography.bodyMedium.copy(
                color = Color.White.copy(alpha = 0.7f),
                fontSize = 13.sp,
                lineHeight = 18.sp
            ),
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Character Spotlight Badges
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Bizu Tag
            Surface(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(16.dp)),
                color = GlassSurfaceCard.copy(alpha = 0.7f),
                border = androidx.compose.foundation.BorderStroke(1.dp, FrostedBorderProminent)
            ) {
                Row(
                    modifier = Modifier.padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.bizu_avatar),
                        contentDescription = "Bizu",
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .border(1.dp, BizuPrimary.copy(alpha = 0.5f), CircleShape),
                        contentScale = ContentScale.Crop
                    )
                    Column {
                        Text(
                            text = "Bizu 🌸",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = BizuPrimary
                            )
                        )
                        Text(
                            text = "Soft & Wise",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = BizuSecondary,
                                fontSize = 10.sp
                            )
                        )
                    }
                }
            }

            // Volt Tag
            Surface(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(16.dp)),
                color = GlassSurfaceCard.copy(alpha = 0.7f),
                border = androidx.compose.foundation.BorderStroke(1.dp, FrostedBorderProminent)
            ) {
                Row(
                    modifier = Modifier.padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.volt_avatar),
                        contentDescription = "Volt",
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .border(1.dp, VoltPrimary.copy(alpha = 0.5f), CircleShape),
                        contentScale = ContentScale.Crop
                    )
                    Column {
                        Text(
                            text = "Volt ⚡",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = VoltPrimary
                            )
                        )
                        Text(
                            text = "Flashy & Hyped",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = VoltAccent,
                                fontSize = 10.sp
                            )
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun GeneratingIndicatorItem(
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 6.dp)
            .clip(RoundedCornerShape(18.dp))
            .testTag("generating_indicator"),
        color = GlassSurfaceCard.copy(alpha = 0.65f),
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            FrostedBorderProminent
        )
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            CircularProgressIndicator(
                modifier = Modifier.size(22.dp),
                color = BizuPrimary,
                strokeWidth = 2.5.dp
            )
            Column {
                Text(
                    text = "Bizu & Volt are conferring...",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = GlassTextPrimary,
                        fontSize = 13.sp
                    )
                )
                Text(
                    text = "Bizu is meditating while Volt is stretching his legs!",
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = GlassTextSecondary,
                        fontSize = 11.sp
                    )
                )
            }
        }
    }
}
