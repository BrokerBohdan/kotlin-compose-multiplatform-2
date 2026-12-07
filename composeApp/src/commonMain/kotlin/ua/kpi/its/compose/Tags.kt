package ua.kpi.its.compose

enum class UserProfileTestTag(val tag: String) {
    UserAvatar("UserAvatar"),
    UserName("UserName"),
    UserLocation("UserLocation"),
    UserBio("UserBio"),
    UserStatistics("UserStatistics")
}

enum class CallScreenTestTag(val tag: String) {
    BackgroundImage("BackgroundImage"),
    CallerName("CallerName"),
    CallButtons("CallButtons"),
    MuteButton("MuteButton"),
    EndCallButton("EndCallButton"),
    SpeakerButton("SpeakerButton")
}