package com.example.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ElectricBolt
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.R
import com.example.ui.theme.BizuPrimary
import com.example.ui.theme.BizuSecondary
import com.example.ui.theme.DarkSurface
import com.example.ui.theme.DarkSurfaceCard
import com.example.ui.theme.FrostedBorderProminent
import com.example.ui.theme.FrostedBorderSubtle
import com.example.ui.theme.FrostedWhite05
import com.example.ui.theme.FrostedWhite10
import com.example.ui.theme.FrostedWhite15
import com.example.ui.theme.GlassTextPrimary
import com.example.ui.theme.GlassTextSecondary
import com.example.ui.theme.VoltAccent
import com.example.ui.theme.VoltPrimary
import com.example.ui.theme.VoltSecondary
import java.util.Locale

@Composable
fun VoiceSettingsDialog(
    bizuSpeedRate: Float,
    voltSpeedRate: Float,
    isBizuTesting: Boolean,
    isVoltTesting: Boolean,
    onBizuSpeedChange: (Float) -> Unit,
    onVoltSpeedChange: (Float) -> Unit,
    onTestBizu: () -> Unit,
    onTestVolt: () -> Unit,
    onResetDefaults: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = modifier
                .fillMaxWidth(0.94f)
                .clip(RoundedCornerShape(24.dp))
                .border(1.dp, FrostedBorderProminent, RoundedCornerShape(24.dp))
                .testTag("voice_settings_dialog"),
            color = DarkSurface.copy(alpha = 0.96f),
            tonalElevation = 12.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(
                                    Brush.linearGradient(
                                        listOf(BizuPrimary.copy(alpha = 0.35f), VoltPrimary.copy(alpha = 0.35f))
                                    )
                                )
                                .border(1.dp, FrostedBorderSubtle, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.GraphicEq,
                                contentDescription = null,
                                tint = VoltAccent,
                                modifier = Modifier.size(22.dp)
                            )
                        }

                        Column {
                            Text(
                                text = "VOICE SPEED TUNING",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Black,
                                    letterSpacing = 1.sp,
                                    color = GlassTextPrimary,
                                    fontSize = 17.sp
                                )
                            )
                            Text(
                                text = "Independent Character Tempo Controls",
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = GlassTextSecondary,
                                    fontSize = 11.5.sp
                                )
                            )
                        }
                    }

                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .size(32.dp)
                            .testTag("close_voice_settings_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = GlassTextSecondary
                        )
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                // Bizu Voice Speed Card
                VoiceSpeedControlCard(
                    characterName = "Bizu",
                    titleDesc = "Soft Wisdom & Mindful Cadence",
                    avatarRes = R.drawable.bizu_avatar,
                    accentColor = BizuPrimary,
                    secondaryColor = BizuSecondary,
                    icon = Icons.Default.Spa,
                    currentRate = bizuSpeedRate,
                    recommendedDefault = 0.88f,
                    traitDescription = when {
                        bizuSpeedRate < 0.75f -> "Zen Meditation (Ultra Slow & Grounded)"
                        bizuSpeedRate <= 0.95f -> "Serene & Mindful (Recommended Signature)"
                        bizuSpeedRate <= 1.20f -> "Gentle Conversational"
                        else -> "Brisk Reflection"
                    },
                    presets = listOf(
                        "Meditative" to 0.70f,
                        "Default (0.88x)" to 0.88f,
                        "Standard (1.0x)" to 1.00f,
                        "Brisk (1.2x)" to 1.20f
                    ),
                    isPlayingTest = isBizuTesting,
                    onRateChange = onBizuSpeedChange,
                    onTestVoice = onTestBizu,
                    sliderTag = "bizu_speed_slider",
                    testButtonTag = "test_bizu_voice_button"
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Volt Voice Speed Card
                VoiceSpeedControlCard(
                    characterName = "Volt",
                    titleDesc = "High-Octane Swagger & Hyperdrive",
                    avatarRes = R.drawable.volt_avatar,
                    accentColor = VoltPrimary,
                    secondaryColor = VoltSecondary,
                    icon = Icons.Default.ElectricBolt,
                    currentRate = voltSpeedRate,
                    recommendedDefault = 1.24f,
                    traitDescription = when {
                        voltSpeedRate < 0.90f -> "Mellow Chill (Unusually Calm)"
                        voltSpeedRate <= 1.15f -> "Steady Swagger"
                        voltSpeedRate <= 1.45f -> "Hyper-Energetic Surge (Recommended Signature)"
                        else -> "⚡ MAXIMUM HYPERDRIVE (Lightning Fast!)"
                    },
                    presets = listOf(
                        "Chill (0.95x)" to 0.95f,
                        "Standard (1.0x)" to 1.00f,
                        "Default (1.24x)" to 1.24f,
                        "Hyper (1.60x)" to 1.60f
                    ),
                    isPlayingTest = isVoltTesting,
                    onRateChange = onVoltSpeedChange,
                    onTestVoice = onTestVolt,
                    sliderTag = "volt_speed_slider",
                    testButtonTag = "test_volt_voice_button"
                )

                Spacer(modifier = Modifier.height(20.dp))

                // Bottom Action Buttons: Reset & Done
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(
                        onClick = onResetDefaults,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("reset_voice_speeds_button"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = GlassTextSecondary
                        ),
                        border = androidx.compose.foundation.BorderStroke(1.dp, FrostedBorderSubtle)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp),
                            tint = GlassTextSecondary
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Reset Defaults",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 12.sp
                            )
                        )
                    }

                    Button(
                        onClick = onDismiss,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("save_voice_speeds_button"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = VoltAccent,
                            contentColor = Color.Black
                        )
                    ) {
                        Text(
                            text = "Done",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun VoiceSpeedControlCard(
    characterName: String,
    titleDesc: String,
    avatarRes: Int,
    accentColor: Color,
    secondaryColor: Color,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    currentRate: Float,
    recommendedDefault: Float,
    traitDescription: String,
    presets: List<Pair<String, Float>>,
    isPlayingTest: Boolean,
    onRateChange: (Float) -> Unit,
    onTestVoice: () -> Unit,
    sliderTag: String,
    testButtonTag: String
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(DarkSurfaceCard)
            .border(1.dp, accentColor.copy(alpha = 0.35f), RoundedCornerShape(18.dp))
            .padding(16.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Character Header Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Image(
                        painter = painterResource(id = avatarRes),
                        contentDescription = "$characterName Avatar",
                        modifier = Modifier
                            .size(42.dp)
                            .clip(CircleShape)
                            .border(2.dp, Brush.linearGradient(listOf(accentColor, secondaryColor)), CircleShape),
                        contentScale = ContentScale.Crop
                    )

                    Column {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = characterName,
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Black,
                                    color = accentColor,
                                    fontSize = 16.sp
                                )
                            )
                            Icon(
                                imageVector = icon,
                                contentDescription = null,
                                tint = accentColor,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                        Text(
                            text = titleDesc,
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = GlassTextSecondary,
                                fontSize = 11.sp
                            )
                        )
                    }
                }

                // Speed Badge
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .background(accentColor.copy(alpha = 0.18f))
                        .border(1.dp, accentColor.copy(alpha = 0.5f), RoundedCornerShape(10.dp))
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = String.format(Locale.US, "%.2fx", currentRate),
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Black,
                            color = accentColor,
                            fontSize = 13.sp
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Dynamic Character Trait Mood Caption
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(FrostedWhite05)
                    .padding(horizontal = 10.dp, vertical = 5.dp)
            ) {
                Text(
                    text = "🎭 $traitDescription",
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = Color.White.copy(alpha = 0.85f),
                        fontSize = 11.5.sp,
                        fontWeight = FontWeight.Medium
                    )
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Speed Slider
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "0.5x",
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = GlassTextSecondary,
                        fontSize = 10.sp
                    )
                )
                Slider(
                    value = currentRate,
                    onValueChange = onRateChange,
                    valueRange = 0.5f..2.0f,
                    steps = 29, // 0.05 increments between 0.5 and 2.0
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 8.dp)
                        .testTag(sliderTag),
                    colors = SliderDefaults.colors(
                        thumbColor = accentColor,
                        activeTrackColor = accentColor,
                        inactiveTrackColor = FrostedWhite15
                    )
                )
                Text(
                    text = "2.0x",
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = GlassTextSecondary,
                        fontSize = 10.sp
                    )
                )
            }

            // Quick Preset Chips
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                presets.forEach { (label, rate) ->
                    val isSelected = kotlin.math.abs(currentRate - rate) < 0.03f
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(8.dp))
                            .background(if (isSelected) accentColor.copy(alpha = 0.25f) else FrostedWhite05)
                            .border(
                                1.dp,
                                if (isSelected) accentColor else FrostedBorderSubtle,
                                RoundedCornerShape(8.dp)
                            )
                            .clickable { onRateChange(rate) }
                            .padding(vertical = 5.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                color = if (isSelected) accentColor else GlassTextSecondary,
                                fontSize = 10.sp
                            )
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Test Voice Audio Preview Button
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(if (isPlayingTest) accentColor.copy(alpha = 0.3f) else FrostedWhite10)
                    .border(
                        1.dp,
                        if (isPlayingTest) accentColor else FrostedBorderSubtle,
                        RoundedCornerShape(12.dp)
                    )
                    .clickable(onClick = onTestVoice)
                    .padding(horizontal = 12.dp, vertical = 9.dp)
                    .testTag(testButtonTag),
                contentAlignment = Alignment.Center
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = if (isPlayingTest) Icons.Default.Stop else Icons.Default.PlayArrow,
                        contentDescription = if (isPlayingTest) "Stop Voice Sample" else "Play Voice Sample",
                        tint = if (isPlayingTest) accentColor else Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = if (isPlayingTest) "Speaking sample at ${String.format(Locale.US, "%.2fx", currentRate)} (Tap to Stop)..." else "Test $characterName Voice Sample (${String.format(Locale.US, "%.2fx", currentRate)})",
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = if (isPlayingTest) accentColor else Color.White,
                            fontSize = 12.sp
                        )
                    )
                }
            }
        }
    }
}
