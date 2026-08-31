package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Balance
import androidx.compose.material.icons.filled.ElectricBolt
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Psychology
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
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.BizuPrimary
import com.example.ui.theme.BizuSecondary
import com.example.ui.theme.DarkSurface
import com.example.ui.theme.DarkSurfaceCard
import com.example.ui.theme.FrostedBorderSubtle
import com.example.ui.theme.FrostedWhite10
import com.example.ui.theme.GlassSurface
import com.example.ui.theme.GlassTextSecondary
import com.example.ui.theme.VoltAccent
import com.example.ui.theme.VoltPrimary
import com.example.ui.theme.VoltSecondary
import com.example.ui.viewmodel.AdviceVibe
import com.example.ui.viewmodel.DuoMode

@Composable
fun DuoHeader(
    activeMode: DuoMode,
    onModeChange: (DuoMode) -> Unit,
    activeVibe: AdviceVibe = AdviceVibe.BALANCED,
    onVibeChange: (AdviceVibe) -> Unit = {},
    onOpenVoiceSettings: () -> Unit = {},
    onOpenHistory: () -> Unit,
    onOpenDossier: () -> Unit,
    onOpenAtmosphere: () -> Unit,
    onNewChat: () -> Unit,
    bizuVotes: Int,
    voltVotes: Int,
    isGenerating: Boolean = false,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1.0f,
        targetValue = if (isGenerating) 1.08f else 1.02f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseScale"
    )

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .testTag("duo_header"),
        color = GlassSurface.copy(alpha = 0.85f),
        tonalElevation = 6.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .border(
                    width = 1.dp,
                    color = com.example.ui.theme.FrostedBorderSubtle
                )
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            // Top Row: Title + Action Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Title and Duo Logos
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // Overlapping Avatar Pair
                    Box(modifier = Modifier.size(width = 68.dp, height = 40.dp)) {
                        // Bizu avatar left
                        Image(
                            painter = painterResource(id = R.drawable.bizu_avatar),
                            contentDescription = "Bizu Avatar",
                            modifier = Modifier
                                .size(38.dp)
                                .align(Alignment.CenterStart)
                                .clip(CircleShape)
                                .border(
                                    2.dp,
                                    Brush.linearGradient(listOf(BizuPrimary, BizuSecondary)),
                                    CircleShape
                                )
                                .scale(if (isGenerating) pulseScale else 1f),
                            contentScale = ContentScale.Crop
                        )
                        // Volt avatar right overlapping
                        Image(
                            painter = painterResource(id = R.drawable.volt_avatar),
                            contentDescription = "Volt Avatar",
                            modifier = Modifier
                                .size(38.dp)
                                .align(Alignment.CenterEnd)
                                .clip(CircleShape)
                                .border(
                                    2.dp,
                                    Brush.linearGradient(listOf(VoltPrimary, VoltSecondary)),
                                    CircleShape
                                )
                                .scale(if (isGenerating) pulseScale else 1f),
                            contentScale = ContentScale.Crop
                        )
                    }

                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "bizu",
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontWeight = FontWeight.Black,
                                    fontSize = 20.sp,
                                    color = BizuPrimary
                                )
                            )
                            Text(
                                text = "x",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Light,
                                    fontSize = 16.sp,
                                    color = Color.White.copy(alpha = 0.6f)
                                ),
                                modifier = Modifier.padding(horizontal = 2.dp)
                            )
                            Text(
                                text = "volt",
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontWeight = FontWeight.Black,
                                    fontSize = 20.sp,
                                    color = VoltPrimary
                                )
                            )
                        }
                        Text(
                            text = "Soft Wisdom × Flashy Swagger",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = com.example.ui.theme.GlassTextSecondary,
                                fontSize = 10.sp
                            )
                        )
                    }
                }

                // Action Icons
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = onOpenVoiceSettings,
                        modifier = Modifier.testTag("voice_settings_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.GraphicEq,
                            contentDescription = "Voice Speed Tuning",
                            tint = Color(0xFF64D2FF),
                            modifier = Modifier.size(22.dp)
                        )
                    }

                    IconButton(
                        onClick = onOpenAtmosphere,
                        modifier = Modifier.testTag("atmosphere_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Palette,
                            contentDescription = "Atmosphere & Glass Theme",
                            tint = VoltAccent,
                            modifier = Modifier.size(22.dp)
                        )
                    }

                    IconButton(
                        onClick = onOpenDossier,
                        modifier = Modifier.testTag("dossier_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = "Duo Dossier",
                            tint = Color.White.copy(alpha = 0.85f),
                            modifier = Modifier.size(22.dp)
                        )
                    }

                    IconButton(
                        onClick = onOpenHistory,
                        modifier = Modifier.testTag("history_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.History,
                            contentDescription = "Chat History",
                            tint = Color.White.copy(alpha = 0.85f),
                            modifier = Modifier.size(22.dp)
                        )
                    }

                    IconButton(
                        onClick = onNewChat,
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(
                                Brush.linearGradient(
                                    listOf(BizuPrimary.copy(alpha = 0.35f), VoltPrimary.copy(alpha = 0.35f))
                                )
                            )
                            .border(1.dp, com.example.ui.theme.FrostedBorderSubtle, CircleShape)
                            .testTag("new_chat_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "New Conversation",
                            tint = Color.White,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Mode Selector Bar & Dynamic Vote Score
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Mode Toggle Pills
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(com.example.ui.theme.FrostedWhite10)
                        .border(1.dp, com.example.ui.theme.FrostedBorderSubtle, RoundedCornerShape(20.dp))
                        .padding(3.dp),
                    horizontalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    ModeChip(
                        label = "Duo",
                        icon = null,
                        isSelected = activeMode == DuoMode.DUO_MIXED,
                        activeColor = Brush.horizontalGradient(listOf(BizuPrimary, VoltPrimary)),
                        onClick = { onModeChange(DuoMode.DUO_MIXED) },
                        testTag = "mode_duo"
                    )
                    ModeChip(
                        label = "Bizu",
                        icon = Icons.Default.Spa,
                        isSelected = activeMode == DuoMode.BIZU_ONLY,
                        activeColor = Brush.horizontalGradient(listOf(BizuPrimary, BizuSecondary)),
                        onClick = { onModeChange(DuoMode.BIZU_ONLY) },
                        testTag = "mode_bizu"
                    )
                    ModeChip(
                        label = "Volt",
                        icon = Icons.Default.ElectricBolt,
                        isSelected = activeMode == DuoMode.VOLT_ONLY,
                        activeColor = Brush.horizontalGradient(listOf(VoltPrimary, VoltSecondary)),
                        onClick = { onModeChange(DuoMode.VOLT_ONLY) },
                        testTag = "mode_volt"
                    )
                }

                // Dynamic Score Pill
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(com.example.ui.theme.FrostedWhite10)
                        .border(1.dp, com.example.ui.theme.FrostedBorderSubtle, RoundedCornerShape(12.dp))
                        .padding(horizontal = 8.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "🌸 $bizuVotes",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = BizuPrimary,
                            fontSize = 11.sp
                        )
                    )
                    Text(
                        text = "vs",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = Color.White.copy(alpha = 0.4f),
                            fontSize = 10.sp
                        )
                    )
                    Text(
                        text = "⚡ $voltVotes",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = VoltPrimary,
                            fontSize = 11.sp
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Advice Vibe Weighting Selector
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(com.example.ui.theme.FrostedWhite05)
                    .border(1.dp, com.example.ui.theme.FrostedBorderSubtle, RoundedCornerShape(14.dp))
                    .padding(horizontal = 6.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Vibe:",
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = Color.White.copy(alpha = 0.6f),
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 11.sp
                    ),
                    modifier = Modifier.padding(start = 4.dp)
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    VibeChip(
                        label = "Serious",
                        icon = Icons.Default.Psychology,
                        isSelected = activeVibe == AdviceVibe.SERIOUS,
                        accentColor = BizuPrimary,
                        onClick = { onVibeChange(AdviceVibe.SERIOUS) },
                        testTag = "vibe_serious"
                    )
                    VibeChip(
                        label = "Balanced",
                        icon = Icons.Default.Balance,
                        isSelected = activeVibe == AdviceVibe.BALANCED,
                        accentColor = Color(0xFFE0E0E0),
                        onClick = { onVibeChange(AdviceVibe.BALANCED) },
                        testTag = "vibe_balanced"
                    )
                    VibeChip(
                        label = "Chaos",
                        icon = Icons.Default.LocalFireDepartment,
                        isSelected = activeVibe == AdviceVibe.CHAOS,
                        accentColor = VoltPrimary,
                        onClick = { onVibeChange(AdviceVibe.CHAOS) },
                        testTag = "vibe_chaos"
                    )
                }
            }
        }
    }
}

@Composable
private fun ModeChip(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector?,
    isSelected: Boolean,
    activeColor: Brush,
    onClick: () -> Unit,
    testTag: String
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .then(
                if (isSelected) Modifier.background(activeColor)
                else Modifier.background(Color.Transparent)
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 4.dp)
            .testTag(testTag),
        contentAlignment = Alignment.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = if (isSelected) Color.Black else Color.White.copy(alpha = 0.7f),
                    modifier = Modifier.size(12.dp)
                )
            }
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                    color = if (isSelected) Color.Black else Color.White.copy(alpha = 0.7f),
                    fontSize = 11.sp
                )
            )
        }
    }
}

@Composable
private fun VibeChip(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    isSelected: Boolean,
    accentColor: Color,
    onClick: () -> Unit,
    testTag: String
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .then(
                if (isSelected) Modifier
                    .background(accentColor.copy(alpha = 0.25f))
                    .border(1.dp, accentColor, RoundedCornerShape(12.dp))
                else Modifier
                    .background(Color.Transparent)
                    .border(1.dp, Color.Transparent, RoundedCornerShape(12.dp))
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 8.dp, vertical = 3.dp)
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
                tint = if (isSelected) accentColor else Color.White.copy(alpha = 0.55f),
                modifier = Modifier.size(12.dp)
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                    color = if (isSelected) accentColor else Color.White.copy(alpha = 0.65f),
                    fontSize = 10.5.sp
                )
            )
        }
    }
}
