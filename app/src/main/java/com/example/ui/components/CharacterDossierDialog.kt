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
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.R
import com.example.ui.theme.BizuContainer
import com.example.ui.theme.BizuPrimary
import com.example.ui.theme.BizuSecondary
import com.example.ui.theme.BizuSurface
import com.example.ui.theme.BizuText
import com.example.ui.theme.DarkBackground
import com.example.ui.theme.DarkSurface
import com.example.ui.theme.DarkSurfaceCard
import com.example.ui.theme.DarkSurfaceVariant
import com.example.ui.theme.FrostedBorderSubtle
import com.example.ui.theme.FrostedWhite05
import com.example.ui.theme.VoltAccent
import com.example.ui.theme.VoltContainer
import com.example.ui.theme.VoltPrimary
import com.example.ui.theme.VoltSecondary
import com.example.ui.theme.VoltSurface
import com.example.ui.theme.VoltText

@Composable
fun CharacterDossierDialog(
    onDismiss: () -> Unit,
    onOpenVoiceSettings: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            modifier = modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .border(1.dp, com.example.ui.theme.FrostedBorderProminent, RoundedCornerShape(24.dp))
                .testTag("dossier_dialog"),
            color = com.example.ui.theme.GlassSurface,
            tonalElevation = 12.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp)
                    .verticalScroll(scrollState)
            ) {
                // Header Row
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
                            painter = painterResource(id = R.drawable.app_logo),
                            contentDescription = "App Logo",
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .border(1.dp, Color(0xFFFDE047), CircleShape),
                            contentScale = ContentScale.Crop
                        )
                        Column {
                            Text(
                                text = "DUO DOSSIER",
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontWeight = FontWeight.Black,
                                    letterSpacing = 1.sp,
                                    color = com.example.ui.theme.GlassTextPrimary,
                                    fontSize = 20.sp
                                )
                            )
                            Text(
                                text = "The Buddy-Cop Dynamic Duo",
                                style = MaterialTheme.typography.bodySmall.copy(
                                    color = com.example.ui.theme.GlassTextSecondary,
                                    fontSize = 12.sp
                                )
                            )
                        }
                    }

                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .size(32.dp)
                            .testTag("close_dossier_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = com.example.ui.theme.GlassTextSecondary
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Hero Banner
                Image(
                    painter = painterResource(id = R.drawable.duo_hero),
                    contentDescription = "Bizu and Volt Hero Banner",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .border(1.dp, com.example.ui.theme.FrostedBorderProminent, RoundedCornerShape(16.dp)),
                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.height(16.dp))

                // 1. Bizu Dossier Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0x334A148C)),
                    border = androidx.compose.foundation.BorderStroke(1.dp, BizuPrimary.copy(alpha = 0.4f))
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.bizu_avatar),
                                contentDescription = "Bizu Portrait",
                                modifier = Modifier
                                    .size(48.dp)
                                    .clip(CircleShape)
                                    .border(2.dp, BizuPrimary, CircleShape),
                                contentScale = ContentScale.Crop
                            )
                            Column {
                                Text(
                                    text = "Bizu 🌸",
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = BizuPrimary,
                                        fontSize = 16.sp
                                    )
                                )
                                Text(
                                    text = "Role: The Voice of Reason & Wisdom",
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = BizuSecondary,
                                        fontSize = 11.sp
                                    )
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "\"Speak softly, listen deeply, and allow patience to solve what haste will only break.\"",
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontStyle = FontStyle.Italic,
                                color = BizuText,
                                fontSize = 12.sp,
                                lineHeight = 16.sp
                            )
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        // Bizu Stats
                        StatBar(label = "Emotional Wisdom", value = 0.98f, color = BizuPrimary)
                        StatBar(label = "Patience & Restraint", value = 0.95f, color = BizuSecondary)
                        StatBar(label = "Tolerance for Volt's Karate", value = 0.45f, color = Color(0xFFC084FC))
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // 2. Volt Dossier Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0x33E65100)),
                    border = androidx.compose.foundation.BorderStroke(1.dp, VoltPrimary.copy(alpha = 0.4f))
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.volt_avatar),
                                contentDescription = "Volt Portrait",
                                modifier = Modifier
                                    .size(48.dp)
                                    .clip(CircleShape)
                                    .border(2.dp, VoltPrimary, CircleShape),
                                contentScale = ContentScale.Crop
                            )
                            Column {
                                Text(
                                    text = "Volt ⚡",
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = VoltPrimary,
                                        fontSize = 16.sp
                                    )
                                )
                                Text(
                                    text = "Role: The Flashy Action Hero",
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = VoltAccent,
                                        fontSize = 11.sp
                                    )
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "\"Why walk out the front door quietly when you can backflip through the window with theme music playing?!\"",
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontStyle = FontStyle.Italic,
                                color = VoltText,
                                fontSize = 12.sp,
                                lineHeight = 16.sp
                            )
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        // Volt Stats
                        StatBar(label = "Confidence & Swagger", value = 1.0f, color = VoltPrimary)
                        StatBar(label = "Flashy Karate Mastery", value = 0.92f, color = VoltSecondary)
                        StatBar(label = "Ability to Sit Still", value = 0.15f, color = Color(0xFFEF4444))
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // 3. Buddy-Cop Chemistry
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(com.example.ui.theme.FrostedWhite10)
                        .border(1.dp, com.example.ui.theme.FrostedBorderSubtle, RoundedCornerShape(14.dp))
                        .padding(12.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = "✨ Duo Chemistry Matrix",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = com.example.ui.theme.GlassTextPrimary
                            )
                        )
                        Text(
                            text = "While Bizu keeps everyone safe, grounded, and sane, Volt provides the hype, courage, and unapologetic fun. Together, they give you the complete picture for any dilemma.",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = com.example.ui.theme.GlassTextSecondary,
                                fontSize = 12.sp,
                                lineHeight = 17.sp
                            )
                        )
                    }
                }

                if (onOpenVoiceSettings != null) {
                    Spacer(modifier = Modifier.height(14.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(FrostedWhite05)
                            .border(1.dp, FrostedBorderSubtle, RoundedCornerShape(14.dp))
                            .clickable {
                                onDismiss()
                                onOpenVoiceSettings()
                            }
                            .padding(horizontal = 14.dp, vertical = 10.dp)
                            .testTag("dossier_voice_tuning_button"),
                        contentAlignment = Alignment.Center
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.GraphicEq,
                                contentDescription = null,
                                tint = VoltAccent,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = "Customize Voice Playback Speeds 🎙️",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    fontSize = 12.5.sp
                                )
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StatBar(
    label: String,
    value: Float,
    color: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 3.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall.copy(
                    color = com.example.ui.theme.GlassTextSecondary,
                    fontSize = 10.sp
                )
            )
            Text(
                text = "${(value * 100).toInt()}%",
                style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = FontWeight.Bold,
                    color = color,
                    fontSize = 10.sp
                )
            )
        }
        Spacer(modifier = Modifier.height(2.dp))
        LinearProgressIndicator(
            progress = { value },
            modifier = Modifier
                .fillMaxWidth()
                .height(5.dp)
                .clip(RoundedCornerShape(4.dp)),
            color = color,
            trackColor = Color.White.copy(alpha = 0.1f)
        )
    }
}
