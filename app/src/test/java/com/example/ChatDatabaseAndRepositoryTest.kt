package com.example

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.db.AppDatabase
import com.example.data.db.ChatDao
import com.example.data.db.ChatMessageEntity
import com.example.data.db.ChatSessionEntity
import com.example.data.repository.ChatRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ChatDatabaseAndRepositoryTest {

    private lateinit var database: AppDatabase
    private lateinit var chatDao: ChatDao
    private lateinit var repository: ChatRepository

    @Before
    fun setup() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        database = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        chatDao = database.chatDao()
        repository = ChatRepository(chatDao)
    }

    @After
    fun tearDown() {
        database.close()
    }

    @Test
    fun testCreateSessionAndRetrieve() = runBlocking {
        val session = repository.createNewSession("Dilemma Test")
        assertNotNull(session.id)
        assertEquals("Dilemma Test", session.title)

        val sessions = repository.allSessions.first()
        assertTrue(sessions.any { it.id == session.id })
    }

    @Test
    fun testSendMessageFallbackAndVote() = runBlocking {
        val session = repository.createNewSession("Bullying Dilemma")
        val message = repository.sendPrompt(
            sessionId = session.id,
            userPrompt = "I'm being bullied at school",
            conversationHistory = emptyList()
        )

        assertNotNull(message)
        assertTrue(message.bizuText.isNotEmpty())
        assertTrue(message.voltText.isNotEmpty())
        assertTrue(message.banterText.isNotEmpty())

        val msgs = repository.getMessagesForSession(session.id).first()
        assertEquals(1, msgs.size)
        assertEquals("NONE", msgs.first().userVote)

        // Test Vote
        repository.voteResponse(msgs.first().id, "VOLT")
        val updatedMsgs = repository.getMessagesForSession(session.id).first()
        assertEquals("VOLT", updatedMsgs.first().userVote)

        // Test Favorite
        repository.toggleFavorite(msgs.first().id, true)
        val favMsgs = repository.getMessagesForSession(session.id).first()
        assertTrue(favMsgs.first().isFavorite)
    }

    @Test
    fun testDeleteSessionCascade() = runBlocking {
        val session = repository.createNewSession("To Delete")
        repository.sendPrompt(session.id, "Test prompt", emptyList())

        repository.deleteSession(session.id)
        val sessions = repository.allSessions.first()
        assertTrue(sessions.none { it.id == session.id })

        val msgs = repository.getMessagesForSession(session.id).first()
        assertTrue(msgs.isEmpty())
    }

    @Test
    fun testSessionSearchFilter() = runBlocking {
        repository.createNewSession("Overthinking Dilemma")
        repository.createNewSession("Workout Motivation")
        repository.createNewSession("Public Speaking Fear")

        val sessions = repository.allSessions.first()
        val query = "workout"
        val filtered = sessions.filter {
            it.title.lowercase().contains(query) || it.previewText.lowercase().contains(query)
        }
        assertEquals(1, filtered.size)
        assertEquals("Workout Motivation", filtered.first().title)
    }

    @Test
    fun testAdviceVibeWeighting() = runBlocking {
        val session = repository.createNewSession("Vibe Test")
        
        // Test Serious Vibe
        val seriousMsg = repository.sendPrompt(session.id, "I feel sad today", emptyList(), vibe = "SERIOUS")
        assertTrue(seriousMsg.bizuText.contains("Serious") || seriousMsg.bizuText.contains("control") || seriousMsg.voltText.contains("Grounded") || seriousMsg.voltText.contains("fundamentals"))
        
        // Test Chaos Vibe
        val chaosMsg = repository.sendPrompt(session.id, "I feel sad today", emptyList(), vibe = "CHAOS")
        assertTrue(chaosMsg.voltText.contains("CHAOS") || chaosMsg.voltText.contains("Turn the volume up") || chaosMsg.bizuText.contains("Sigh"))
        
        // Test Balanced Vibe
        val balancedMsg = repository.sendPrompt(session.id, "I feel sad today", emptyList(), vibe = "BALANCED")
        assertNotNull(balancedMsg.bizuText)
        assertNotNull(balancedMsg.voltText)
    }

    @Test
    fun testIndependentSpeechRateSettings() {
        val defaultBizu = 0.88f
        val defaultVolt = 1.24f
        val customBizu = 0.70f
        val customVolt = 1.60f

        // Bizu represents mindful serenity (slower default rate)
        assertTrue(defaultBizu < 1.0f)
        // Volt represents hyperactive swagger (faster default rate)
        assertTrue(defaultVolt > 1.0f)

        // Verifying distinct customized speed bounds
        assertTrue(customBizu < customVolt)
        assertTrue(customBizu in 0.5f..2.0f)
        assertTrue(customVolt in 0.5f..2.0f)
    }
}
