package com.matrusneh.health

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import com.matrusneh.health.theme.MatruSnehTheme
import com.matrusneh.health.ui.home.HomeScreen
import com.matrusneh.health.ui.login.LoginScreen
import com.matrusneh.health.ui.login.LoginScreenContent
import com.matrusneh.health.ui.login.LoginUiState
import com.matrusneh.health.prefs.UserPrefs

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MatruSnehTheme(darkTheme = false) {
                Root()
            }
        }
    }
}

@Composable
private fun Root() {
    val ctx = LocalContext.current
    val loggedIn by UserPrefs.isLoggedIn(ctx).collectAsState(initial = false)
    if (loggedIn) {
        HomeScreen()
    } else {
        LoginScreen()
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MatruSnehTheme(darkTheme = false) {
        // Use LoginScreenContent directly in Preview to avoid ViewModel instantiation issues.
        // This follows the pattern of separating stateful and stateless composables.
        LoginScreenContent(
            state = LoginUiState(name = "John Doe", phone = "1234567890"),
            onNameChange = {},
            onPhoneChange = {},
            onSubmit = {}
        )
    }
}
