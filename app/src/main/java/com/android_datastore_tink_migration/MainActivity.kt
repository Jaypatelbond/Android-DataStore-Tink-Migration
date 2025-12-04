package com.android_datastore_tink_migration

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.android_datastore_tink_migration.local.Preference
import com.android_datastore_tink_migration.ui.theme.AndroidDataStoreTinkMigrationTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var preference: Preference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AndroidDataStoreTinkMigrationTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MainScreen(preference)
                }
            }
        }
    }
}

@Composable
fun MainScreen(preference: Preference) {
    var userId by remember { mutableStateOf("Loading...") }
    var isLogin by remember { mutableStateOf(false) }

    // Load initial data
    LaunchedEffect(Unit) {
        userId = preference.getUserId()
        isLogin = preference.isLogin()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Encrypted DataStore Demo",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(32.dp))

        Text(text = "User ID: $userId")
        Text(text = "Is Logged In: $isLogin")

        Spacer(modifier = Modifier.height(32.dp))

        Button(onClick = {
            val newId = "User_${(1000..9999).random()}"
            preference.setUserId(newId)
            userId = newId // Update UI locally
        }) {
            Text("Generate New User ID")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            val newState = !isLogin
            preference.setLogin(newState)
            isLogin = newState // Update UI locally
        }) {
            Text(if (isLogin) "Logout" else "Login")
        }
    }
}