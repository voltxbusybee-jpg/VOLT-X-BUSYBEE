package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.BizuPrimary
import com.example.ui.theme.DarkSurfaceVariant
import com.example.ui.theme.VoltPrimary

data class ScenarioPrompt(
    val title: String,
    val prompt: String,
    val icon: ImageVector,
    val accentColor: Color
)

val defaultScenarios = listOf(
    ScenarioPrompt(
        title = "I'm being bullied",
        prompt = "I'm being bullied at school and don't know what to do.",
        icon = Icons.Default.Shield,
        accentColor = BizuPrimary
    ),
    ScenarioPrompt(
        title = "I have a crush",
        prompt = "I have a huge crush on my classmate and want to confess.",
        icon = Icons.Default.Favorite,
        accentColor = VoltPrimary
    ),
    ScenarioPrompt(
        title = "Failed math test",
        prompt = "I studied hard but failed my math exam today.",
        icon = Icons.Default.School,
        accentColor = BizuPrimary
    ),
    ScenarioPrompt(
        title = "Job interview nerves",
        prompt = "I have a big job interview tomorrow and I'm super nervous!",
        icon = Icons.Default.Work,
        accentColor = VoltPrimary
    ),
    ScenarioPrompt(
        title = "Learn karate moves",
        prompt = "Volt, what are those flashy karate moves you keep talking about?",
        icon = Icons.Default.FitnessCenter,
        accentColor = VoltPrimary
    ),
    ScenarioPrompt(
        title = "Feeling overwhelmed",
        prompt = "Everything feels so overwhelming right now, any advice?",
        icon = Icons.Default.AutoAwesome,
        accentColor = BizuPrimary
    )
)

@Composable
fun SuggestionChips(
    onSelectScenario: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()

    Row(
        modifier = modifier
            .fillMaxWidth()
            .horizontalScroll(scrollState)
            .padding(horizontal = 12.dp, vertical = 6.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        defaultScenarios.forEachIndexed { index, scenario ->
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(14.dp))
                    .background(com.example.ui.theme.FrostedWhite10)
                    .border(
                        1.dp,
                        scenario.accentColor.copy(alpha = 0.5f),
                        RoundedCornerShape(14.dp)
                    )
                    .clickable { onSelectScenario(scenario.prompt) }
                    .padding(horizontal = 12.dp, vertical = 7.dp)
                    .testTag("scenario_chip_$index")
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = scenario.icon,
                        contentDescription = null,
                        tint = scenario.accentColor,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = scenario.title,
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = com.example.ui.theme.GlassTextPrimary,
                            fontSize = 12.sp
                        )
                    )
                }
            }
        }
    }
}
