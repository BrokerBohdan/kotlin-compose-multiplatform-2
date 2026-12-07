
package ua.kpi.its.compose.profile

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.testTag
import org.jetbrains.compose.resources.stringResource
import ua.kpi.its.compose.UserProfileTestTag
import ua.kpi.its.compose.resources.Res
import ua.kpi.its.compose.resources.profile_bio
import ua.kpi.its.compose.resources.profile_followers
import ua.kpi.its.compose.resources.profile_following
import ua.kpi.its.compose.resources.profile_posts

@Composable
fun UserProfileScreen() {
    val colors = MaterialTheme.colorScheme

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Spacer(modifier = Modifier.height(36.dp))

        // User avatar
        Box(
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
                .background(colors.primary)
                .testTag(UserProfileTestTag.UserAvatar.tag),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "AM",
                color = colors.onPrimary,
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // User name
        Text(
            text = "Alex Morgan",
            modifier = Modifier.testTag(UserProfileTestTag.UserName.tag),
            fontSize = 27.sp,
            fontWeight = FontWeight.Bold,
            color = colors.onBackground
        )

        Spacer(modifier = Modifier.height(8.dp))

        // User location
        Text(
            text = "Kyiv, Ukraine",
            modifier = Modifier.testTag(UserProfileTestTag.UserLocation.tag),
            fontSize = 15.sp,
            color = colors.secondary
        )

        Spacer(modifier = Modifier.height(28.dp))

        // User bio
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .testTag(UserProfileTestTag.UserBio.tag),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = colors.surfaceVariant
            )
        ) {
            Text(
                text = stringResource(Res.string.profile_bio),
                modifier = Modifier.padding(20.dp),
                fontSize = 15.sp,
                lineHeight = 23.sp,
                textAlign = TextAlign.Center,
                color = colors.onSurfaceVariant
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        // User statistics
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .testTag(UserProfileTestTag.UserStatistics.tag),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = colors.surface
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 3.dp
            )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 24.dp, horizontal = 8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                StatisticItem(
                    value = "24",
                    label = stringResource(Res.string.profile_posts)
                )

                StatisticItem(
                    value = "1.2K",
                    label = stringResource(Res.string.profile_followers)
                )

                StatisticItem(
                    value = "350",
                    label = stringResource(Res.string.profile_following)
                )
            }
        }
    }
}

@Composable
private fun StatisticItem(
    value: String,
    label: String
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = value,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = label,
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
