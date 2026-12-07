package ua.kpi.its.compose

import androidx.compose.ui.test.ComposeUiTest
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.SemanticsNodeInteraction
import androidx.compose.ui.test.getUnclippedBoundsInRoot
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.v2.runComposeUiTest
import androidx.compose.ui.unit.DpRect
import ua.kpi.its.compose.call.CallScreen
import ua.kpi.its.compose.profile.UserProfileScreen
import kotlin.test.Test
import kotlin.test.assertTrue

/**
 * Each test is an independent grading point.
 * Checks use test tags and relative layout only.
 */
@OptIn(ExperimentalTestApi::class)
class TasksTest {

    @Test
    fun profileAvatarExists() = profile {
        onNodeWithTag(UserProfileTestTag.UserAvatar.tag).assertExists()
    }

    @Test
    fun profileNameExists() = profile {
        onNodeWithTag(UserProfileTestTag.UserName.tag).assertExists()
    }

    @Test
    fun profileLocationExists() = profile {
        onNodeWithTag(UserProfileTestTag.UserLocation.tag).assertExists()
    }

    @Test
    fun profileBioExists() = profile {
        onNodeWithTag(UserProfileTestTag.UserBio.tag).assertExists()
    }

    @Test
    fun profileStatisticsExists() = profile {
        onNodeWithTag(UserProfileTestTag.UserStatistics.tag).assertExists()
    }

    @Test
    fun profileAvatarIsAboveName() = profile {
        assertAbove(
            upper = onNodeWithTag(UserProfileTestTag.UserAvatar.tag),
            lower = onNodeWithTag(UserProfileTestTag.UserName.tag),
            message = "Avatar should be above the name",
        )
    }

    @Test
    fun profileNameIsAboveLocation() = profile {
        assertAbove(
            upper = onNodeWithTag(UserProfileTestTag.UserName.tag),
            lower = onNodeWithTag(UserProfileTestTag.UserLocation.tag),
            message = "Name should be above the location",
        )
    }

    @Test
    fun profileLocationIsAboveBio() = profile {
        assertAbove(
            upper = onNodeWithTag(UserProfileTestTag.UserLocation.tag),
            lower = onNodeWithTag(UserProfileTestTag.UserBio.tag),
            message = "Location should be above the bio",
        )
    }

    @Test
    fun profileBioIsAboveStatistics() = profile {
        assertAbove(
            upper = onNodeWithTag(UserProfileTestTag.UserBio.tag),
            lower = onNodeWithTag(UserProfileTestTag.UserStatistics.tag),
            message = "Bio should be above the statistics",
        )
    }

    @Test
    fun profileStatisticsAreInAHorizontalRow() = profile {
        val stats = onNodeWithTag(UserProfileTestTag.UserStatistics.tag).getUnclippedBoundsInRoot()
        assertTrue(
            stats.width > stats.height,
            "Statistics should be a horizontal row of posts, followers, and following",
        )
    }

    @Test
    fun callBackgroundExists() = call {
        onNodeWithTag(CallScreenTestTag.BackgroundImage.tag).assertExists()
    }

    @Test
    fun callCallerNameExists() = call {
        onNodeWithTag(CallScreenTestTag.CallerName.tag).assertExists()
    }

    @Test
    fun callButtonsExist() = call {
        onNodeWithTag(CallScreenTestTag.CallButtons.tag).assertExists()
    }

    @Test
    fun callMuteButtonExists() = call {
        onNodeWithTag(CallScreenTestTag.MuteButton.tag).assertExists()
    }

    @Test
    fun callEndButtonExists() = call {
        onNodeWithTag(CallScreenTestTag.EndCallButton.tag).assertExists()
    }

    @Test
    fun callSpeakerButtonExists() = call {
        onNodeWithTag(CallScreenTestTag.SpeakerButton.tag).assertExists()
    }

    @Test
    fun callNameIsAboveButtons() = call {
        val name = onNodeWithTag(CallScreenTestTag.CallerName.tag).getUnclippedBoundsInRoot()
        val buttons = onNodeWithTag(CallScreenTestTag.CallButtons.tag).getUnclippedBoundsInRoot()
        assertTrue(
            name.bottom < buttons.top,
            "Caller name should be above the call buttons",
        )
    }

    @Test
    fun callButtonsAreOrderedLeftToRight() = call {
        assertLeftOf(
            left = onNodeWithTag(CallScreenTestTag.MuteButton.tag),
            right = onNodeWithTag(CallScreenTestTag.EndCallButton.tag),
            message = "Mute should be to the left of End call",
        )
        assertLeftOf(
            left = onNodeWithTag(CallScreenTestTag.EndCallButton.tag),
            right = onNodeWithTag(CallScreenTestTag.SpeakerButton.tag),
            message = "End call should be to the left of Speaker",
        )
    }

    @Test
    fun callButtonsShareOneRow() = call {
        val mute = onNodeWithTag(CallScreenTestTag.MuteButton.tag).getUnclippedBoundsInRoot()
        val end = onNodeWithTag(CallScreenTestTag.EndCallButton.tag).getUnclippedBoundsInRoot()
        val speaker = onNodeWithTag(CallScreenTestTag.SpeakerButton.tag).getUnclippedBoundsInRoot()
        assertTrue(
            mute.overlapsVertically(end) && end.overlapsVertically(speaker),
            "Mute, End call, and Speaker should sit on one horizontal row",
        )
    }

    @Test
    fun callButtonsSitInTheLowerHalf() = call {
        val background = onNodeWithTag(CallScreenTestTag.BackgroundImage.tag).getUnclippedBoundsInRoot()
        val midline = background.top + background.height / 2
        listOf(
            CallScreenTestTag.MuteButton,
            CallScreenTestTag.EndCallButton,
            CallScreenTestTag.SpeakerButton,
        ).forEach { tag ->
            val button = onNodeWithTag(tag.tag).getUnclippedBoundsInRoot()
            assertTrue(
                button.top > midline,
                "${tag.tag} should sit in the lower half of the background image",
            )
        }
    }
}

@OptIn(ExperimentalTestApi::class)
private fun profile(block: ComposeUiTest.() -> Unit) = runComposeUiTest {
    setContent { UserProfileScreen() }
    block()
}

@OptIn(ExperimentalTestApi::class)
private fun call(block: ComposeUiTest.() -> Unit) = runComposeUiTest {
    setContent { CallScreen() }
    block()
}

private fun assertAbove(
    upper: SemanticsNodeInteraction,
    lower: SemanticsNodeInteraction,
    message: String,
) {
    val upperBounds = upper.getUnclippedBoundsInRoot()
    val lowerBounds = lower.getUnclippedBoundsInRoot()
    assertTrue(upperBounds.bottom <= lowerBounds.top, message)
}

private fun assertLeftOf(
    left: SemanticsNodeInteraction,
    right: SemanticsNodeInteraction,
    message: String,
) {
    val leftBounds = left.getUnclippedBoundsInRoot()
    val rightBounds = right.getUnclippedBoundsInRoot()
    assertTrue(leftBounds.right <= rightBounds.left, message)
}

private val DpRect.width get() = right - left

private val DpRect.height get() = bottom - top

private fun DpRect.overlapsVertically(other: DpRect): Boolean =
    top < other.bottom && other.top < bottom
