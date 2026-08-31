package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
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
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ElectricBolt
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.ui.theme.BizuAuraAccent
import com.example.ui.theme.BizuPrimary
import com.example.ui.theme.BizuSecondary
import com.example.ui.theme.DarkSurface
import com.example.ui.theme.DarkSurfaceCard
import com.example.ui.theme.DuoAuraAccent
import com.example.ui.theme.FrostedBorderProminent
import com.example.ui.theme.FrostedBorderSubtle
import com.example.ui.theme.FrostedWhite05
import com.example.ui.theme.FrostedWhite10
import com.example.ui.theme.FrostedWhite15
import com.example.ui.theme.GlassBackgroundBase
import com.example.ui.theme.GlassTextPrimary
import com.example.ui.theme.GlassTextSecondary
import com.example.ui.theme.ObsidianAuraGlowTop
import com.example.ui.theme.VoltAccent
import com.example.ui.theme.VoltAuraAccent
import com.example.ui.theme.VoltPrimary
import com.example.ui.theme.VoltSecondary
import com.example.ui.viewmodel.GlassThemeMode

@Composable
fun AtmosphereThemeDialog(
    currentMode: GlassThemeMode,
    currentSpeakerTone: String,
    onSelectMode: (GlassThemeMode) -> Unit,
    onSetSpeakerMood: (String) -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = modifier
                .fillMaxWidth(0.92f)
                .clip(RoundedCornerShape(24.dp))
                .border(1.dp, FrostedBorderProminent, RoundedCornerShape(24.dp))
                .testTag("atmosphere_dialog"),
            color = DarkSurface.copy(alpha = 0.95f),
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
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(FrostedWhite15)
                                .border(1.dp, FrostedBorderSubtle, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Palette,
                                contentDescription = null,
                                tint = VoltAccent,
                                modifier = Modifier.size(20.dp)
                            )
                        }

                        Column {
                            Text(
                                text = "ATMOSPHERE & GLASS",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Black,
                                    letterSpacing = 1.sp,
                                    color = GlassTextPrimary,
                                    fontSize = 17.sp
                                )
                            )
                            Text(
                                text = "Dynamic Frosted Canvas Theme",
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = GlassTextSecondary,
                                    fontSize = 11.sp
                                )
                            )
                        }
                    }

                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .size(32.dp)
                            .testTag("close_atmosphere_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = GlassTextSecondary
                        )
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                // Reactive Mode Highlight Card
                Text(
                    text = "THEME PRESETS",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.8.sp,
                        color = Color.White.copy(alpha = 0.5f),
                        fontSize = 11.sp
                    )
                )

                Spacer(modifier = Modifier.height(10.dp))

                ThemeOptionCard(
                    title = "⚡ Reactive Atmosphere (Auto)",
                    description = "Frosted glass tints dynamically between Bizu (Warm Zen) & Volt (Electric Surge) depending on the latest response, vote, or active speaker.",
                    isSelected = currentMode == GlassThemeMode.REACTIVE_SPEAKER,
                    gradient = Brush.horizontalGradient(listOf(BizuAuraAccent.copy(alpha = 0.5f), VoltAuraAccent.copy(alpha = 0.5f))),
                    badgeText = "RECOMMENDED",
                    badgeColor = VoltAccent,
                    onClick = { onSelectMode(GlassThemeMode.REACTIVE_SPEAKER) },
                    testTag = "theme_option_reactive"
                )

                Spacer(modifier = Modifier.height(8.dp))

                ThemeOptionCard(
                    title = "🌸 Bizu Zen Aura",
                    description = "Serene Lavender & Golden Honey frosted glass aura for calm mindfulness and grounded focus.",
                    isSelected = currentMode == GlassThemeMode.BIZU_ZEN,
                    gradient = Brush.horizontalGradient(listOf(BizuPrimary.copy(alpha = 0.35f), BizuSecondary.copy(alpha = 0.25f))),
                    onClick = { onSelectMode(GlassThemeMode.BIZU_ZEN) },
                    testTag = "theme_option_bizu"
                )

                Spacer(modifier = Modifier.height(8.dp))

                ThemeOptionCard(
                    title = "⚡ Volt Surge Aura",
                    description = "High-voltage Electric Cyan & Ember lightning frosted glass aura for maximum energy and hype.",
                    isSelected = currentMode == GlassThemeMode.VOLT_SURGE,
                    gradient = Brush.horizontalGradient(listOf(VoltAccent.copy(alpha = 0.35f), VoltPrimary.copy(alpha = 0.25f))),
                    onClick = { onSelectMode(GlassThemeMode.VOLT_SURGE) },
                    testTag = "theme_option_volt"
                )

                Spacer(modifier = Modifier.height(8.dp))

                ThemeOptionCard(
                    title = "✨ Duo Synergy",
                    description = "Balanced dual violet and neon amber synergy aura blending wisdom and swagger.",
                    isSelected = currentMode == GlassThemeMode.DUO_FUSION,
                    gradient = Brush.horizontalGradient(listOf(DuoAuraAccent.copy(alpha = 0.35f), VoltPrimary.copy(alpha = 0.25f))),
                    onClick = { onSelectMode(GlassThemeMode.DUO_FUSION) },
                    testTag = "theme_option_duo"
                )

                Spacer(modifier = Modifier.height(8.dp))

                ThemeOptionCard(
                    title = "🌑 Obsidian Classic",
                    description = "Minimalist deep obsidian translucent glass with pure subtle contrast.",
                    isSelected = currentMode == GlassThemeMode.OBSIDIAN_DEEP,
                    gradient = Brush.horizontalGradient(listOf(ObsidianAuraGlowTop.copy(alpha = 0.5f), GlassBackgroundBase)),
                    onClick = { onSelectMode(GlassThemeMode.OBSIDIAN_DEEP) },
                    testTag = "theme_option_obsidian"
                )

                Spacer(modifier = Modifier.height(18.dp))

                // Reactive Speaker Quick Mood Switcher (Active if reactive mode is on)
                if (currentMode == GlassThemeMode.REACTIVE_SPEAKER) {
                    Text(
                        text = "ACTIVE PERSONA TINT",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.8.sp,
                            color = Color.White.copy(alpha = 0.5f),
                            fontSize = 11.sp
                        )
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        PersonaMoodPill(
                            name = "Bizu Zen",
                            icon = Icons.Default.Spa,
                            color = BizuPrimary,
                            isActive = currentSpeakerTone == "BIZU",
                            onClick = { onSetSpeakerMood("BIZU") },
                            modifier = Modifier.weight(1f),
                            testTag = "mood_pill_bizu"
                        )

                        PersonaMoodPill(
                            name = "Volt Surge",
                            icon = Icons.Default.ElectricBolt,
                            color = VoltPrimary,
                            isActive = currentSpeakerTone == "VOLT",
                            onClick = { onSetSpeakerMood("VOLT") },
                            modifier = Modifier.weight(1f),
                            testTag = "mood_pill_volt"
                        )

                        PersonaMoodPill(
                            name = "Dual Synergy",
                            icon = Icons.Default.AutoAwesome,
                            color = Color(0xFFE0AAFF),
                            isActive = currentSpeakerTone == "DUO",
                            onClick = { onSetSpeakerMood("DUO") },
                            modifier = Modifier.weight(1f),
                            testTag = "mood_pill_duo"
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ThemeOptionCard(
    title: String,
    description: String,
    isSelected: Boolean,
    gradient: Brush,
    badgeText: String? = null,
    badgeColor: Color = VoltAccent,
    onClick: () -> Unit,
    testTag: String
) {
    val borderColor by animateColorAsState(
        targetValue = if (isSelected) VoltAccent else FrostedBorderSubtle,
        animationSpec = tween(300),
        label = "border"
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(DarkSurfaceCard)
            .border(if (isSelected) 1.5.dp else 1.dp, borderColor, RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .padding(14.dp)
            .testTag(testTag)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = if (isSelected) Color.White else GlassTextPrimary,
                            fontSize = 14.sp
                        )
                    )

                    if (badgeText != null) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(badgeColor.copy(alpha = 0.2f))
                                .border(0.5.dp, badgeColor.copy(alpha = 0.6f), RoundedCornerShape(6.dp))
                                .padding(horizontal = 5.dp, vertical = 1.dp)
                        ) {
                            Text(
                                text = badgeText,
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Black,
                                    color = badgeColor,
                                    fontSize = 9.sp
                                )
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(3.dp))

                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = GlassTextSecondary,
                        fontSize = 11.5.sp,
                        lineHeight = 15.sp
                    )
                )
            }

            Spacer(modifier = Modifier.width(10.dp))

            // Selection Radio / Check
            Box(
                modifier = Modifier
                    .size(24.dp)
                    .clip(CircleShape)
                    .background(if (isSelected) VoltAccent else FrostedWhite10)
                    .border(
                        1.dp,
                        if (isSelected) VoltAccent else FrostedBorderSubtle,
                        CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (isSelected) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = "Selected",
                        tint = Color.Black,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun PersonaMoodPill(
    name: String,
    icon: ImageVector,
    color: Color,
    isActive: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    testTag: String
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(if (isActive) color.copy(alpha = 0.25f) else FrostedWhite05)
            .border(
                1.dp,
                if (isActive) color.copy(alpha = 0.8f) else FrostedBorderSubtle,
                RoundedCornerShape(12.dp)
            )
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp, horizontal = 6.dp)
            .testTag(testTag),
        contentAlignment = Alignment.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (isActive) color else GlassTextSecondary,
                modifier = Modifier.size(14.dp)
            )
            Text(
                text = name,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = if (isActive) FontWeight.Bold else FontWeight.Medium,
                    color = if (isActive) Color.White else GlassTextSecondary,
                    fontSize = 11.sp
                )
            )
        }
    }
}
