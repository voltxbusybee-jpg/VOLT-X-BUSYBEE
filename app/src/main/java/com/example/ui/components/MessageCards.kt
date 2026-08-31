package com.example.ui.components

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeOff
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.ChatBubbleOutline
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.ElectricBolt
import androidx.compose.material.icons.filled.FormatQuote
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.db.ChatMessageEntity
import com.example.ui.theme.BizuContainer
import com.example.ui.theme.BizuPrimary
import com.example.ui.theme.BizuSecondary
import com.example.ui.theme.BizuSurface
import com.example.ui.theme.BizuText
import com.example.ui.theme.DarkSurfaceCard
import com.example.ui.theme.DarkSurfaceVariant
import com.example.ui.theme.FrostedBorderProminent
import com.example.ui.theme.FrostedBorderSubtle
import com.example.ui.theme.FrostedWhite05
import com.example.ui.theme.FrostedWhite10
import com.example.ui.theme.FrostedWhite15
import com.example.ui.theme.GlassSurfaceCard
import com.example.ui.theme.GlassTextPrimary
import com.example.ui.theme.GlassTextSecondary
import com.example.ui.theme.UserBubbleGradientEnd
import com.example.ui.theme.UserBubbleGradientStart
import com.example.ui.theme.VoltAccent
import com.example.ui.theme.VoltContainer
import com.example.ui.theme.VoltPrimary
import com.example.ui.theme.VoltSecondary
import com.example.ui.theme.VoltSurface
import com.example.ui.theme.VoltText
import com.example.ui.viewmodel.DuoMode

@Composable
fun EqualizerWaveform(
    color: Color,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "equalizer")
    val height1 by infiniteTransition.animateFloat(
        initialValue = 0.35f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(380, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "bar1"
    )
    val height2 by infiniteTransition.animateFloat(
        initialValue = 0.9f,
        targetValue = 0.25f,
        animationSpec = infiniteRepeatable(
            animation = tween(320, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "bar2"
    )
    val height3 by infiniteTransition.animateFloat(
        initialValue = 0.25f,
        targetValue = 0.95f,
        animationSpec = infiniteRepeatable(
            animation = tween(420, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "bar3"
    )

    Row(
        modifier = modifier.height(14.dp),
        horizontalArrangement = Arrangement.spacedBy(2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .width(2.5.dp)
                .fillMaxHeight(height1)
                .clip(RoundedCornerShape(2.dp))
                .background(color)
        )
        Box(
            modifier = Modifier
                .width(2.5.dp)
                .fillMaxHeight(height2)
                .clip(RoundedCornerShape(2.dp))
                .background(color)
        )
        Box(
            modifier = Modifier
                .width(2.5.dp)
                .fillMaxHeight(height3)
                .clip(RoundedCornerShape(2.dp))
                .background(color)
        )
    }
}

@Composable
fun UserMessageBubble(
    prompt: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(start = 48.dp, end = 8.dp, top = 10.dp, bottom = 4.dp),
        horizontalArrangement = Arrangement.End
    ) {
        Box(
            modifier = Modifier
                .clip(
                    RoundedCornerShape(
                        topStart = 18.dp,
                        topEnd = 18.dp,
                        bottomStart = 18.dp,
                        bottomEnd = 4.dp
                    )
                )
                .background(
                    Brush.linearGradient(
                        listOf(UserBubbleGradientStart, UserBubbleGradientEnd)
                    )
                )
                .border(
                    1.dp,
                    FrostedBorderProminent,
                    RoundedCornerShape(
                        topStart = 18.dp,
                        topEnd = 18.dp,
                        bottomStart = 18.dp,
                        bottomEnd = 4.dp
                    )
                )
                .padding(horizontal = 16.dp, vertical = 10.dp)
        ) {
            Text(
                text = prompt,
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = Color.White,
                    fontWeight = FontWeight.Medium,
                    fontSize = 15.sp,
                    lineHeight = 21.sp
                )
            )
        }
    }
}

@Composable
fun DuoMessageItem(
    message: ChatMessageEntity,
    activeMode: DuoMode,
    isSpeakingBizu: Boolean,
    isSpeakingVolt: Boolean,
    isSpeakingBanter: Boolean = false,
    onSpeakBizu: () -> Unit,
    onSpeakVolt: () -> Unit,
    onSpeakBanter: () -> Unit = {},
    onVote: (String) -> Unit,
    onToggleFavorite: () -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    fun copyToClipboard(text: String, label: String) {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        val clip = ClipData.newPlainText(label, text)
        clipboard.setPrimaryClip(clip)
        Toast.makeText(context, "$label copied to clipboard!", Toast.LENGTH_SHORT).show()
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 6.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // User's Prompt Display
        UserMessageBubble(prompt = message.userPrompt)

        // Duo Responses Frosted Glass Container
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(22.dp))
                .background(
                    Brush.verticalGradient(
                        listOf(
                            GlassSurfaceCard.copy(alpha = 0.85f),
                            GlassSurfaceCard.copy(alpha = 0.65f)
                        )
                    )
                )
                .border(1.dp, FrostedBorderProminent, RoundedCornerShape(22.dp))
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // 1. Bizu Card (Show if DUO or BIZU_ONLY)
            if (activeMode == DuoMode.DUO_MIXED || activeMode == DuoMode.BIZU_ONLY) {
                BizuResponseCard(
                    text = message.bizuText,
                    mood = message.bizuMood,
                    isSpeaking = isSpeakingBizu,
                    onSpeak = onSpeakBizu,
                    onCopy = { copyToClipboard(message.bizuText, "Bizu's Advice") }
                )
            }

            // 2. Volt Card (Show if DUO or VOLT_ONLY)
            if (activeMode == DuoMode.DUO_MIXED || activeMode == DuoMode.VOLT_ONLY) {
                VoltResponseCard(
                    text = message.voltText,
                    mood = message.voltMood,
                    isSpeaking = isSpeakingVolt,
                    onSpeak = onSpeakVolt,
                    onCopy = { copyToClipboard(message.voltText, "Volt's Action Plan") }
                )
            }

            // 3. Dynamic Banter (Show in DUO mode if banter exists)
            if (activeMode == DuoMode.DUO_MIXED && message.banterText.isNotBlank()) {
                BanterCard(
                    banter = message.banterText,
                    isSpeaking = isSpeakingBanter,
                    onSpeak = onSpeakBanter
                )
            }

            // 4. Interactive Voting & Action Toolbar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Vote Pill Choice
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Whose side?",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = GlassTextSecondary,
                            fontSize = 11.sp
                        )
                    )

                    // Bizu Vote Button
                    VotePill(
                        label = "🌸 Bizu",
                        isSelected = message.userVote == "BIZU",
                        activeColor = BizuPrimary,
                        onClick = { onVote(if (message.userVote == "BIZU") "NONE" else "BIZU") },
                        testTag = "vote_bizu_${message.id}"
                    )

                    // Volt Vote Button
                    VotePill(
                        label = "⚡ Volt",
                        isSelected = message.userVote == "VOLT",
                        activeColor = VoltPrimary,
                        onClick = { onVote(if (message.userVote == "VOLT") "NONE" else "VOLT") },
                        testTag = "vote_volt_${message.id}"
                    )
                }

                // Bookmark & Delete
                Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                    IconButton(
                        onClick = onToggleFavorite,
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            imageVector = if (message.isFavorite) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                            contentDescription = "Favorite",
                            tint = if (message.isFavorite) BizuPrimary else GlassTextSecondary,
                            modifier = Modifier.size(18.dp)
                        )
                    }

                    IconButton(
                        onClick = onDelete,
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Delete",
                            tint = GlassTextSecondary.copy(alpha = 0.6f),
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun BizuResponseCard(
    text: String,
    mood: String,
    isSpeaking: Boolean,
    onSpeak: () -> Unit,
    onCopy: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("bizu_card"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0x334A148C)
        ),
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            if (isSpeaking) BizuPrimary else BizuPrimary.copy(alpha = 0.35f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            // Header Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.bizu_avatar),
                        contentDescription = "Bizu",
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .border(
                                if (isSpeaking) 2.dp else 1.5.dp,
                                if (isSpeaking) BizuPrimary else BizuPrimary.copy(alpha = 0.7f),
                                CircleShape
                            ),
                        contentScale = ContentScale.Crop
                    )

                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "Bizu",
                                style = MaterialTheme.typography.labelLarge.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = BizuPrimary,
                                    fontSize = 14.sp
                                )
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(BizuContainer)
                                    .border(0.5.dp, BizuPrimary.copy(alpha = 0.3f), RoundedCornerShape(6.dp))
                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    text = "Wise & Gentle",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = BizuSecondary,
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                )
                            }
                            if (isSpeaking) {
                                Spacer(modifier = Modifier.width(6.dp))
                                EqualizerWaveform(color = BizuPrimary)
                            }
                        }
                    }
                }

                // Voice & Copy Actions
                Row(
                    horizontalArrangement = Arrangement.spacedBy(2.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = onSpeak,
                        modifier = Modifier
                            .size(32.dp)
                            .testTag("speak_bizu_button")
                    ) {
                        Icon(
                            imageVector = if (isSpeaking) Icons.AutoMirrored.Filled.VolumeOff else Icons.AutoMirrored.Filled.VolumeUp,
                            contentDescription = if (isSpeaking) "Stop Bizu Voice" else "Listen to Bizu Voice",
                            tint = if (isSpeaking) BizuPrimary else GlassTextSecondary,
                            modifier = Modifier.size(19.dp)
                        )
                    }
                    IconButton(
                        onClick = onCopy,
                        modifier = Modifier.size(30.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.ContentCopy,
                            contentDescription = "Copy Bizu's Response",
                            tint = GlassTextSecondary,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Body text
            Text(
                text = text,
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = BizuText,
                    fontSize = 14.sp,
                    lineHeight = 20.sp
                )
            )
        }
    }
}

@Composable
fun VoltResponseCard(
    text: String,
    mood: String,
    isSpeaking: Boolean,
    onSpeak: () -> Unit,
    onCopy: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("volt_card"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0x33E65100)
        ),
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            if (isSpeaking) VoltPrimary else VoltPrimary.copy(alpha = 0.4f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            // Header Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.volt_avatar),
                        contentDescription = "Volt",
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .border(
                                if (isSpeaking) 2.dp else 1.5.dp,
                                if (isSpeaking) VoltPrimary else VoltPrimary.copy(alpha = 0.7f),
                                CircleShape
                            ),
                        contentScale = ContentScale.Crop
                    )

                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "Volt",
                                style = MaterialTheme.typography.labelLarge.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = VoltPrimary,
                                    fontSize = 14.sp
                                )
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(VoltContainer)
                                    .border(0.5.dp, VoltPrimary.copy(alpha = 0.3f), RoundedCornerShape(6.dp))
                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    text = "Flashy & Hyped",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = VoltAccent,
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                )
                            }
                            if (isSpeaking) {
                                Spacer(modifier = Modifier.width(6.dp))
                                EqualizerWaveform(color = VoltAccent)
                            }
                        }
                    }
                }

                // Voice & Copy Actions
                Row(
                    horizontalArrangement = Arrangement.spacedBy(2.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = onSpeak,
                        modifier = Modifier
                            .size(32.dp)
                            .testTag("speak_volt_button")
                    ) {
                        Icon(
                            imageVector = if (isSpeaking) Icons.AutoMirrored.Filled.VolumeOff else Icons.AutoMirrored.Filled.VolumeUp,
                            contentDescription = if (isSpeaking) "Stop Volt Voice" else "Listen to Volt Voice",
                            tint = if (isSpeaking) VoltAccent else GlassTextSecondary,
                            modifier = Modifier.size(19.dp)
                        )
                    }
                    IconButton(
                        onClick = onCopy,
                        modifier = Modifier.size(30.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.ContentCopy,
                            contentDescription = "Copy Volt's Response",
                            tint = GlassTextSecondary,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Body text
            Text(
                text = text,
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = VoltText,
                    fontSize = 14.sp,
                    lineHeight = 20.sp
                )
            )
        }
    }
}

@Composable
fun BanterCard(
    banter: String,
    isSpeaking: Boolean = false,
    onSpeak: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(
                Brush.horizontalGradient(
                    listOf(
                        BizuContainer.copy(alpha = 0.85f),
                        VoltContainer.copy(alpha = 0.85f)
                    )
                )
            )
            .border(
                1.dp,
                if (isSpeaking) Color(0xFFFDE047) else FrostedBorderProminent,
                RoundedCornerShape(14.dp)
            )
            .padding(10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.ChatBubbleOutline,
                    contentDescription = null,
                    tint = Color(0xFFFDE047),
                    modifier = Modifier
                        .size(16.dp)
                        .padding(top = 2.dp)
                )
                Column {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = "Duo Dynamic Banter",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = Color(0xFFFDE047),
                                fontWeight = FontWeight.Bold,
                                fontSize = 10.sp
                            )
                        )
                        if (isSpeaking) {
                            EqualizerWaveform(color = Color(0xFFFDE047))
                        }
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = banter,
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = GlassTextPrimary,
                            fontStyle = FontStyle.Italic,
                            fontSize = 12.sp,
                            lineHeight = 17.sp
                        )
                    )
                }
            }

            IconButton(
                onClick = onSpeak,
                modifier = Modifier
                    .size(28.dp)
                    .testTag("speak_banter_button")
            ) {
                Icon(
                    imageVector = if (isSpeaking) Icons.AutoMirrored.Filled.VolumeOff else Icons.AutoMirrored.Filled.VolumeUp,
                    contentDescription = if (isSpeaking) "Stop Banter Voice" else "Listen to Banter",
                    tint = if (isSpeaking) Color(0xFFFDE047) else GlassTextSecondary,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}

@Composable
private fun VotePill(
    label: String,
    isSelected: Boolean,
    activeColor: Color,
    onClick: () -> Unit,
    testTag: String
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(10.dp))
            .background(
                if (isSelected) activeColor.copy(alpha = 0.25f)
                else FrostedWhite10
            )
            .border(
                1.dp,
                if (isSelected) activeColor else FrostedBorderSubtle,
                RoundedCornerShape(10.dp)
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 8.dp, vertical = 4.dp)
            .testTag(testTag)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(
                color = if (isSelected) activeColor else GlassTextSecondary,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                fontSize = 11.sp
            )
        )
    }
}
