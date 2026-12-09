
package com.example.liver.navigation

import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import kotlinx.coroutines.delay
import com.example.liver.screens.DonationOptionsScreen
import com.example.liver.screens.EvaluationProcessScreen
import com.example.liver.screens.ExpectationsScreen
import com.example.liver.screens.GetStartedScreen
import com.example.liver.screens.HomeScreen
import com.example.liver.screens.LaunchSplashScreen
import com.example.liver.screens.LoginScreen
import com.example.liver.screens.PrivacyScreen
import com.example.liver.screens.RegisterScreen

private enum class AppScreen {
    Splash,
    GetStarted,
    Login,
    Register,
    Home,
    DonationOptions,
    EvaluationProcess,
    Expectations,
    Privacy
}

@Composable
fun AppNavigation() {

    var currentScreen by rememberSaveable {
        mutableStateOf(AppScreen.Splash)
    }

    // Automatically move from the logo screen to Get Started.
    LaunchedEffect(currentScreen) {
        if (currentScreen == AppScreen.Splash) {
            delay(1500)
            currentScreen = AppScreen.GetStarted
        }
    }

    when (currentScreen) {

        AppScreen.Splash -> {
            LaunchSplashScreen()
        }

        AppScreen.GetStarted -> {
            GetStartedScreen(
                onLoginClick = {
                    currentScreen = AppScreen.Login
                },
                onRegisterClick = {
                    currentScreen = AppScreen.Register
                }
            )
        }

        AppScreen.Login -> {
            BackHandler {
                currentScreen = AppScreen.GetStarted
            }
            LoginScreen(
                onLoginSuccess = {
                    currentScreen = AppScreen.Home
                }
            )
        }

        AppScreen.Register -> {
            BackHandler {
                currentScreen = AppScreen.GetStarted
            }
            RegisterScreen()
        }

        AppScreen.Home -> {
            BackHandler {
                currentScreen = AppScreen.GetStarted
            }
            HomeScreen(
                onLearnAboutProcessClick = {
                    currentScreen = AppScreen.DonationOptions
                },
                onCheckEligibilityClick = {
                    currentScreen = AppScreen.DonationOptions
                }
            )
        }

        AppScreen.DonationOptions -> {
            BackHandler {
                currentScreen = AppScreen.Home
            }
            DonationOptionsScreen(
                onHomeClick = {
                    currentScreen = AppScreen.Home
                },
                onEvaluationProcessClick = {
                    currentScreen = AppScreen.EvaluationProcess
                }
            )
        }

        AppScreen.EvaluationProcess -> {
            BackHandler {
                currentScreen = AppScreen.DonationOptions
            }
            EvaluationProcessScreen(
                onNextClick = {
                    currentScreen = AppScreen.Expectations
                }
            )
        }

        AppScreen.Expectations -> {
            BackHandler {
                currentScreen = AppScreen.EvaluationProcess
            }
            ExpectationsScreen(
                onNextClick = {
                    currentScreen = AppScreen.Privacy
                }
            )
        }

        AppScreen.Privacy -> {
            BackHandler {
                currentScreen = AppScreen.Expectations
            }
            PrivacyScreen(
                onNextClick = {
                    currentScreen = AppScreen.Home
                }
            )
        }
    }
}
