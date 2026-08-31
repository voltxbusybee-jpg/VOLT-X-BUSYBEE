package com.example.data.repository

import android.util.Log
import com.example.BuildConfig
import com.example.data.api.CandidateItem
import com.example.data.api.ContentItem
import com.example.data.api.DuoParsedResponse
import com.example.data.api.GeminiRequest
import com.example.data.api.GenerationConfigItem
import com.example.data.api.PartItem
import com.example.data.api.RetrofitClient
import com.example.data.db.ChatDao
import com.example.data.db.ChatMessageEntity
import com.example.data.db.ChatSessionEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.util.UUID

class ChatRepository(private val chatDao: ChatDao) {

    val allSessions: Flow<List<ChatSessionEntity>> = chatDao.getAllSessions()

    fun getMessagesForSession(sessionId: String): Flow<List<ChatMessageEntity>> =
        chatDao.getMessagesForSession(sessionId)

    suspend fun createNewSession(title: String = "New Conversation"): ChatSessionEntity {
        val session = ChatSessionEntity(
            id = UUID.randomUUID().toString(),
            title = title,
            createdAt = System.currentTimeMillis(),
            lastUpdated = System.currentTimeMillis(),
            previewText = "Start chatting with Bizu and Volt..."
        )
        chatDao.insertSession(session)
        return session
    }

    suspend fun deleteSession(sessionId: String) {
        chatDao.deleteMessagesForSession(sessionId)
        chatDao.deleteSession(sessionId)
    }

    suspend fun voteResponse(messageId: Long, vote: String) {
        chatDao.updateVote(messageId, vote)
    }

    suspend fun toggleFavorite(messageId: Long, isFav: Boolean) {
        chatDao.updateFavorite(messageId, isFav)
    }

    suspend fun deleteMessage(messageId: Long) {
        chatDao.deleteMessage(messageId)
    }

    suspend fun sendPrompt(
        sessionId: String,
        userPrompt: String,
        conversationHistory: List<ChatMessageEntity>,
        vibe: String = "BALANCED"
    ): ChatMessageEntity = withContext(Dispatchers.IO) {
        val apiKey = try {
            BuildConfig.GEMINI_API_KEY
        } catch (e: Exception) {
            ""
        }

        val parsedResponse = if (!apiKey.isNullOrBlank() && apiKey != "MY_GEMINI_API_KEY") {
            try {
                fetchDuoResponseFromGemini(apiKey, userPrompt, conversationHistory, vibe)
            } catch (e: Exception) {
                Log.e("ChatRepository", "Gemini call failed, falling back", e)
                generateSmartFallback(userPrompt, vibe)
            }
        } else {
            generateSmartFallback(userPrompt, vibe)
        }

        val message = ChatMessageEntity(
            sessionId = sessionId,
            userPrompt = userPrompt,
            bizuText = parsedResponse.bizuResponse,
            voltText = parsedResponse.voltResponse,
            banterText = parsedResponse.banter,
            bizuMood = parsedResponse.bizuMood,
            voltMood = parsedResponse.voltMood,
            timestamp = System.currentTimeMillis()
        )

        val insertedId = chatDao.insertMessage(message)

        // Update session preview and timestamp
        val preview = if (userPrompt.length > 40) userPrompt.take(40) + "..." else userPrompt
        chatDao.updateSession(
            ChatSessionEntity(
                id = sessionId,
                title = if (conversationHistory.isEmpty()) preview else preview,
                lastUpdated = System.currentTimeMillis(),
                previewText = "Bizu: ${parsedResponse.bizuResponse.take(25)}... | Volt: ${parsedResponse.voltResponse.take(25)}..."
            )
        )

        message.copy(id = insertedId)
    }

    private suspend fun fetchDuoResponseFromGemini(
        apiKey: String,
        userPrompt: String,
        history: List<ChatMessageEntity>,
        vibe: String = "BALANCED"
    ): DuoParsedResponse {
        val vibeInstruction = when (vibe) {
            "SERIOUS" -> """
                ADVICE VIBE WEIGHTING: [SERIOUS - BIZU WEIGHTED]
                - Ground the advice in practical wisdom, emotional maturity, structured actionable steps, and deep empathy.
                - Bizu delivers comprehensive, calming, and deeply thoughtful guidance.
                - Volt dials down the wild silliness into crisp, focused encouragement and real confidence.
                - Banter demonstrates Bizu providing structure while Volt respects the serious tone.
            """.trimIndent()
            "CHAOS" -> """
                ADVICE VIBE WEIGHTING: [CHAOS - MAXIMUM VOLT HYPE]
                - Maximize comedy, overconfidence, flashy theatrics, and wild swagger!
                - Volt dominates with hilarious, adrenaline-fueled solutions (secret martial arts, hype intros, wild cinematic flair).
                - Bizu is exasperated yet caring, offering mild warnings while facepalming at Volt's chaos.
                - Banter is fast, lively, and delightfully unhinged.
            """.trimIndent()
            else -> """
                ADVICE VIBE WEIGHTING: [BALANCED - 50/50 SYNERGY]
                - Equal balance between Bizu's gentle, grounded advice and Volt's high-energy action swagger.
            """.trimIndent()
        }

        val systemInstructionText = """
            You are Bizu and Volt, a dynamic buddy-cop style AI advice duo answering the user's dilemmas, questions, and thoughts.
            
            $vibeInstruction
            
            1. BIZU'S CHARACTER:
               - Soft-spoken, humble, emotionally intelligent, wise, and grounded.
               - Gives calm, thoughtful, safe, mature, and constructive real-world guidance.
               - Speaks with kindness, empathy, and warm restraint.
            
            2. VOLT'S CHARACTER:
               - Dashing, overconfident, energetic, comedic, flashy, and full of swagger.
               - Proposes bold, high-octane, hilarious action solutions (e.g. "flashy karate moves", "walk in slow-mo with an electric guitar", "let me handle the backup", "intimidate them with sheer aura").
               - Always supportive of the user in his own ridiculous, high-energy way.
            
            3. BANTER:
               - Include a quick 1-2 sentence comedic back-and-forth between Bizu and Volt reacting to each other's ideas.
            
            You MUST return ONLY a JSON object with this exact schema:
            {
              "bizuResponse": "Bizu's soft, wise, mature response",
              "voltResponse": "Volt's flashy, confident, action-packed comedic response",
              "banter": "Bizu: (calm reaction) / Volt: (flashy rebuttal)",
              "bizuMood": "calm" | "thoughtful" | "caring" | "sigh",
              "voltMood": "hyped" | "smug" | "flexing" | "ready"
            }
        """.trimIndent()

        // Build recent context
        val contents = mutableListOf<ContentItem>()
        history.takeLast(4).forEach { prevMsg ->
            contents.add(
                ContentItem(
                    role = "user",
                    parts = listOf(PartItem(text = prevMsg.userPrompt))
                )
            )
            val prevModelText = """
                {"bizuResponse":"${escapeJson(prevMsg.bizuText)}","voltResponse":"${escapeJson(prevMsg.voltText)}","banter":"${escapeJson(prevMsg.banterText)}","bizuMood":"${prevMsg.bizuMood}","voltMood":"${prevMsg.voltMood}"}
            """.trimIndent()
            contents.add(
                ContentItem(
                    role = "model",
                    parts = listOf(PartItem(text = prevModelText))
                )
            )
        }

        // Add current prompt
        contents.add(
            ContentItem(
                role = "user",
                parts = listOf(PartItem(text = userPrompt))
            )
        )

        val request = GeminiRequest(
            contents = contents,
            systemInstruction = ContentItem(parts = listOf(PartItem(text = systemInstructionText))),
            generationConfig = GenerationConfigItem(
                temperature = if (vibe == "CHAOS") 0.95f else if (vibe == "SERIOUS") 0.65f else 0.85f,
                topP = 0.95f,
                responseMimeType = "application/json"
            )
        )

        val response = RetrofitClient.apiService.generateContent(apiKey, request)
        val text = response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text ?: ""
        return parseDuoJson(text, userPrompt, vibe)
    }

    private fun escapeJson(str: String): String {
        return str.replace("\\", "\\\\")
            .replace("\"", "\\\"")
            .replace("\n", " ")
            .replace("\r", " ")
    }

    private fun parseDuoJson(rawJson: String, prompt: String, vibe: String = "BALANCED"): DuoParsedResponse {
        return try {
            val cleanJson = rawJson.trim()
                .removePrefix("```json")
                .removePrefix("```")
                .removeSuffix("```")
                .trim()
            val obj = JSONObject(cleanJson)
            DuoParsedResponse(
                bizuResponse = obj.optString("bizuResponse", "").ifBlank { "I hear you, take a deep breath." },
                voltResponse = obj.optString("voltResponse", "").ifBlank { "Let's roll with style!" },
                banter = obj.optString("banter", ""),
                bizuMood = obj.optString("bizuMood", "calm"),
                voltMood = obj.optString("voltMood", "hyped")
            )
        } catch (e: Exception) {
            Log.e("ChatRepository", "JSON parsing failed for: $rawJson", e)
            generateSmartFallback(prompt, vibe)
        }
    }

    private fun generateSmartFallback(prompt: String, vibe: String = "BALANCED"): DuoParsedResponse {
        val lower = prompt.lowercase()
        val base = when {
            lower.contains("bull") || lower.contains("bully") || lower.contains("picked on") -> {
                DuoParsedResponse(
                    bizuResponse = "You should definitely report this to your school principal or a counselor you trust. You don't have to carry this burden alone, and your safety and peace of mind come first.",
                    voltResponse = "Or hear me out... you deal with it in style! Tell me if you want me to teach you a few flashy karate moves and a lightning-fast counter-stance! They won't know what hit 'em!",
                    banter = "Bizu: Volt, please do not teach unlicensed martial arts in the hallways.\nVolt: Intimidation and flashy sidekicks are 90% of tactical defense, Bizu!",
                    bizuMood = "caring",
                    voltMood = "flexing"
                )
            }
            lower.contains("crush") || lower.contains("like") && lower.contains("girl") || lower.contains("boy") || lower.contains("confess") || lower.contains("love") -> {
                DuoParsedResponse(
                    bizuResponse = "Be genuine and honest. You could invite them for a simple coffee or chat about shared interests. Sincerity and listening always leave the warmest impression.",
                    voltResponse = "No way, go big or go home! Show up with a boombox on your shoulder, execute a clean 360-degree spin, and say 'Looks like fate brought the coolest person in the room to you.' Instant spark guaranteed!",
                    banter = "Bizu: Please don't do that, they will call building security...\nVolt: Security? More like the romance police because that entrance is criminally smooth!",
                    bizuMood = "thoughtful",
                    voltMood = "smug"
                )
            }
            lower.contains("fail") || lower.contains("exam") || lower.contains("test") || lower.contains("grade") || lower.contains("score") -> {
                DuoParsedResponse(
                    bizuResponse = "A single test does not define your intelligence or worth. Review the mistakes calmly, make a steady 20-minute daily revision plan, and reach out to your teacher for clarification.",
                    voltResponse = "Bah, exams are just paper trying to test diamond-level greatness! Next time, we sprint into that exam hall fueled by raw adrenaline, flip the pencil like a ninja, and ace every question with sheer instinct!",
                    banter = "Bizu: Instinct won't solve quadratic equations, Volt.\nVolt: Details, Bizu! With enough swagger, math solves itself!",
                    bizuMood = "caring",
                    voltMood = "hyped"
                )
            }
            lower.contains("tired") || lower.contains("exhaust") || lower.contains("burnout") || lower.contains("sleep") -> {
                DuoParsedResponse(
                    bizuResponse = "Rest is not a reward, it's a necessity. Dim the lights, drink warm chamomile tea, put your phone away, and let your mind recharge peacefully tonight.",
                    voltResponse = "Power down for what?! Just kidding, even supercars need a pit stop. Hit the snooze button like a champion, sleep like a legendary warrior, and wake up ready to conquer the universe tomorrow!",
                    banter = "Bizu: I'm glad we agree on resting for once.\nVolt: Of course! Even lightning needs clouds to recharge its epic thunder!",
                    bizuMood = "calm",
                    voltMood = "ready"
                )
            }
            lower.contains("job") || lower.contains("interview") || lower.contains("career") || lower.contains("boss") -> {
                DuoParsedResponse(
                    bizuResponse = "Research the company's core values, prepare concrete examples of your past problem-solving using the STAR method, and practice speaking at a calm, steady pace.",
                    voltResponse = "Walk in, give the interviewer a firm hero handshake that leaves an impression, tell them your biggest weakness is being 'too unstoppable', and offer to run the company by Tuesday!",
                    banter = "Bizu: That is a guaranteed way to get escorted out of the building...\nVolt: Hey, Fortune favors the bold and flashy!",
                    bizuMood = "thoughtful",
                    voltMood = "flexing"
                )
            }
            lower.contains("sad") || lower.contains("depressed") || lower.contains("lonely") || lower.contains("cry") -> {
                DuoParsedResponse(
                    bizuResponse = "It's completely okay to feel this way. Allow yourself to feel your emotions without judgment. Wrap yourself in a warm blanket, and remember that tomorrow brings a gentle fresh start.",
                    voltResponse = "Hey partner, nobody dims your spark on my watch! Grab your favorite snack right now, put on your ultimate hype anthem, and remember you've got the most unbeatable duo in your corner!",
                    banter = "Bizu: Volt is right in his own noisy way. We're here with you.\nVolt: Exactly! We've got your back 1000%!",
                    bizuMood = "caring",
                    voltMood = "hyped"
                )
            }
            else -> {
                DuoParsedResponse(
                    bizuResponse = "Taking a thoughtful step back is usually the wisest approach. Consider the long-term impact, stay true to your values, and proceed with gentle patience.",
                    voltResponse = "Here's my master plan: Maximum energy, zero hesitation, 100% style! Whatever you decide, make it look cinematic and own the moment like the main character you are!",
                    banter = "Bizu: Balance is key, Volt.\nVolt: And looking cool while doing it is mandatory, Bizu!",
                    bizuMood = "calm",
                    voltMood = "hyped"
                )
            }
        }

        return when (vibe) {
            "SERIOUS" -> base.copy(
                bizuResponse = "[Serious Focus] ${base.bizuResponse} Focus on what is directly within your control step by step.",
                voltResponse = "[Grounded Hype] Look, jokes aside, Bizu is right. Lock in with real confidence and execute the fundamentals.",
                banter = "Bizu: Thank you, Volt. Clear focus makes all the difference.\nVolt: You bet! Serious mode engaged, partner."
            )
            "CHAOS" -> base.copy(
                bizuResponse = "[Patient Sigh] Please be cautious... but if we must navigate this chaos: ${base.bizuResponse}",
                voltResponse = "🚨 [MAXIMUM CHAOS ACTIVE] 🚨 Turn the volume up to 11! ${base.voltResponse} Double down with dual electric kicks and theatrical fireworks!",
                banter = "Bizu: Volt! Fireworks are NOT a solution to this!\nVolt: Can't hear you over the explosion of pure aura, Bizu!"
            )
            else -> base
        }
    }
}
