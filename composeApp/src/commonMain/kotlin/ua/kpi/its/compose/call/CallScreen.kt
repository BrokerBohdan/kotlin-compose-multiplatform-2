
package ua.kpi.its.compose.call

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import ua.kpi.its.compose.CallScreenTestTag
import ua.kpi.its.compose.resources.Res
import ua.kpi.its.compose.resources.caller_mute
import ua.kpi.its.compose.resources.caller_end
import ua.kpi.its.compose.resources.caller_speaker
import ua.kpi.its.compose.resources.caller_name
import ua.kpi.its.compose.resources.caller_status
import ua.kpi.its.compose.resources.caller_mute_description
import ua.kpi.its.compose.resources.caller_end_description
import ua.kpi.its.compose.resources.caller_speaker_description
import ua.kpi.its.compose.resources.caller_photo

@Composable
fun CallScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        // Background image
        Image(
            painter = painterResource(Res.drawable.caller_photo),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .testTag(CallScreenTestTag.BackgroundImage.tag)
        )

        // Dark overlay
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Black.copy(alpha = 0.25f),
                            Color.Transparent,
                            Color.Black.copy(alpha = 0.85f)
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 48.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Caller information
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = stringResource(Res.string.caller_status),
                    fontSize = 15.sp,
                    color = Color.White.copy(alpha = 0.8f)
                )

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = stringResource(Res.string.caller_name),
                    modifier = Modifier.testTag(
                        CallScreenTestTag.CallerName.tag
                    ),
                    fontSize = 34.sp,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.headlineLarge.copy(
                        brush = Brush.linearGradient(
                            colors = listOf(
                                Color(0xFF80DEEA),
                                Color(0xFFCE93D8),
                                Color(0xFFFFD180)
                            )
                        )
                    )
                )
            }

            // Call control buttons
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag(CallScreenTestTag.CallButtons.tag),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                CallControlButton(
                    symbol = "🎙",
                    label = stringResource(Res.string.caller_mute),
                    description = stringResource(
                        Res.string.caller_mute_description
                    ),
                    backgroundColor = Color(0xFF424242),
                    tag = CallScreenTestTag.MuteButton.tag
                )

                CallControlButton(
                    symbol = "☎",
                    label = stringResource(Res.string.caller_end),
                    description = stringResource(
                        Res.string.caller_end_description
                    ),
                    backgroundColor = Color(0xFFE53935),
                    tag = CallScreenTestTag.EndCallButton.tag
                )

                CallControlButton(
                    symbol = "🔊",
                    label = stringResource(Res.string.caller_speaker),
                    description = stringResource(
                        Res.string.caller_speaker_description
                    ),
                    backgroundColor = Color(0xFF424242),
                    tag = CallScreenTestTag.SpeakerButton.tag
                )
            }
        }
    }
}

@Composable
private fun CallControlButton(
    symbol: String,
    label: String,
    description: String,
    backgroundColor: Color,
    tag: String
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(68.dp)
                .clip(CircleShape)
                .background(backgroundColor)
                .testTag(tag)
                .semantics {
                    contentDescription = description
                },
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = symbol,
                fontSize = 27.sp,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = label,
            fontSize = 12.sp,
            color = Color.White
        )
    }
}
