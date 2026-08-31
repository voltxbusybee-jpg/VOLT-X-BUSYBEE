package com.example

import android.app.Application
import androidx.test.core.app.ApplicationProvider
import com.example.ui.viewmodel.ChatViewModel
import com.example.ui.viewmodel.DuoMode
import com.example.ui.viewmodel.GlassThemeMode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class AtmosphereThemeTest {

    private lateinit var viewModel: ChatViewModel

    @Before
    fun setup() {
        val app = ApplicationProvider.getApplicationContext<Application>()
        viewModel = ChatViewModel(app)
    }

    @Test
    fun testDefaultAtmosphereIsReactive() {
        val state = viewModel.uiState.value
        assertEquals(GlassThemeMode.REACTIVE_SPEAKER, state.atmosphereMode)
        assertFalse(state.showAtmosphereDialog)
    }

    @Test
    fun testChangeAtmospherePresets() {
        viewModel.setAtmosphereMode(GlassThemeMode.BIZU_ZEN)
        assertEquals(GlassThemeMode.BIZU_ZEN, viewModel.uiState.value.atmosphereMode)

        viewModel.setAtmosphereMode(GlassThemeMode.VOLT_SURGE)
        assertEquals(GlassThemeMode.VOLT_SURGE, viewModel.uiState.value.atmosphereMode)

        viewModel.setAtmosphereMode(GlassThemeMode.DUO_FUSION)
        assertEquals(GlassThemeMode.DUO_FUSION, viewModel.uiState.value.atmosphereMode)

        viewModel.setAtmosphereMode(GlassThemeMode.OBSIDIAN_DEEP)
        assertEquals(GlassThemeMode.OBSIDIAN_DEEP, viewModel.uiState.value.atmosphereMode)
    }

    @Test
    fun testModeSwitchUpdatesSpeakerAura() {
        viewModel.setMode(DuoMode.BIZU_ONLY)
        assertEquals("BIZU", viewModel.uiState.value.lastActiveSpeaker)

        viewModel.setMode(DuoMode.VOLT_ONLY)
        assertEquals("VOLT", viewModel.uiState.value.lastActiveSpeaker)
    }

    @Test
    fun testAtmosphereDialogVisibility() {
        viewModel.setAtmosphereDialogVisible(true)
        assertTrue(viewModel.uiState.value.showAtmosphereDialog)

        viewModel.setAtmosphereDialogVisible(false)
        assertFalse(viewModel.uiState.value.showAtmosphereDialog)
    }
}
