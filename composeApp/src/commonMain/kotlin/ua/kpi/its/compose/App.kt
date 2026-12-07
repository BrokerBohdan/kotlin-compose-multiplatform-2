package ua.kpi.its.compose

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import org.jetbrains.compose.resources.stringResource
import ua.kpi.its.compose.call.CallScreen
import ua.kpi.its.compose.profile.UserProfileScreen
import ua.kpi.its.compose.resources.Res
import ua.kpi.its.compose.resources.language
import ua.kpi.its.compose.resources.screen
import java.util.Locale

@Composable
fun App() {
    // TODO: Додайте власну тему: кольори, форми та типографіку
    MaterialTheme(
//        colorScheme = ...,
//        shapes = ...,
//        typography = ...,
    ) {

        /**
         * ***********************************************************************
         * ***********************************************************************
         * *************** NO NEED TO EDIT AFTER THIS POINT **********************
         * ***********************************************************************
         * ***********************************************************************
         */
        var cycleContent by remember { mutableStateOf(false) }
        var cycleLanguage by remember { mutableStateOf(false) }
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxSize()
        ) {
            Row(
                horizontalArrangement = Arrangement.SpaceAround,
                modifier = Modifier.fillMaxWidth()
            ) {
                Button(onClick = { cycleContent = !cycleContent }) {
                    Text(stringResource(resource = Res.string.screen))
                }
                Button(onClick = {
                    // Changing locale in Compose MP is not implemented yet :)
                    // https://youtrack.jetbrains.com/issue/CMP-4197
                    if (cycleLanguage) {
                        Locale.setDefault(Locale("en"))
                    } else {
                        Locale.setDefault(Locale("uk"))
                    }
                    cycleLanguage = !cycleLanguage
                }) {
                    Text(stringResource(resource = Res.string.language))
                }
            }
            // Recompose composable on value change
            // as it does not depend on this state
            key(cycleLanguage) {
                if (cycleContent) {
                    CallScreen()
                } else {
                    UserProfileScreen()
                }
            }
        }
    }
}