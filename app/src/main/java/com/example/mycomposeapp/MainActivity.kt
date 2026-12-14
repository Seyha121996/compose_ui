package com.example.mycomposeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.mycomposeapp.di.AppContainer
import com.example.mycomposeapp.domain.model.User
import com.example.mycomposeapp.presentation.home.HomeRoute
import com.example.mycomposeapp.presentation.login.LoginRoute
import com.example.mycomposeapp.presentation.profile.ProfileRoute
import com.example.mycomposeapp.presentation.theme.MyComposeAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        AppContainer.init(applicationContext)
        enableEdgeToEdge()
        setContent {
            MyComposeAppTheme {
                var user by remember { mutableStateOf<User?>(AppContainer.authRepository.getSavedUser()) }
                var showProfileScreen by remember { mutableStateOf(false) }

                val current = user
                if (current == null) {
                    LoginRoute(
                        onLoginSuccess = { user = it },
                        modifier = Modifier.fillMaxSize(),
                    )
                } else if (showProfileScreen) {
                    ProfileRoute(
                        onLogoutClick = {
                            AppContainer.authRepository.logout()
                            showProfileScreen = false
                            user = null
                        },
                        onBackClick = {
                            showProfileScreen = false
                        },
                        modifier = Modifier.fillMaxSize(),
                    )
                } else {
                    HomeRoute(
                        user = current,
                        onProfileClick = { showProfileScreen = true },
                        onLogoutClick = {
                            AppContainer.authRepository.logout()
                            user = null
                        },
                        modifier = Modifier.fillMaxSize(),
                    )
                }
            }
        }
    }
}
