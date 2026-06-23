package de.syntax_institut.socialmedia

// app/src/main/java/de/syntax_institut/socialmedia/MainActivity.kt
// MainActivity
//
// Created by Arjang Khademi on 23.06.2026
/*
  ╔════════════════════════════════════════════════════════╗
  ║  █████╗ ██████╗      ██╗ ██╗  ██╗ ███╗   ██╗  ██████╗  ║
  ║ ██╔══██╗██╔══██╗     ██║ ██║  ██║ ████╗  ██║ ██╔════╝  ║
  ║ ███████║██████╔╝     ██║ ███████║ ██╔██╗ ██║ ██║  ███╗ ║
  ║ ██╔══██║██╔══██╗██   ██║ ╚════██║ ██║╚██╗██║ ██║   ██║ ║
  ║ ██║  ██║██║  ██║╚█████╔╝      ██║ ██║ ╚████║ ╚██████╔╝ ║
  ║ ╚═╝  ╚═╝╚═╝  ╚═╝ ╚════╝       ╚═╝ ╚═╝  ╚═══╝  ╚═════╝  ║
  ╚═════════════════════════════════════════ [ DEV TAG ] ══╝
*/

// TODO: ╔══ [ SocialMedia ] ═════════╗
// TODO: ║       MainActivity.kt      ║
// TODO: ╚════════════════════════════╝

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import de.syntax_institut.socialmedia.ui.components.HomeHeader
import de.syntax_institut.socialmedia.ui.screens.HomeScreen
import de.syntax_institut.socialmedia.ui.screens.ProfileScreen
import de.syntax_institut.socialmedia.ui.theme.SocialMediaTheme

// TODO: ┏━ TASK #1.4 | #586
// TODO: ┗━ Screen Wechsel

/**
 * Startet App und wechselt per FAB zwischen Home und Profil Screen.
 *
 * @return `Unit`
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SocialMediaTheme {
                var showProfileScreen by rememberSaveable { mutableStateOf(false) }

                Scaffold(
                    containerColor = MaterialTheme.colorScheme.background,
                    topBar = {
                        HomeHeader(
                            appName = if (showProfileScreen) "Profil" else "Socially",
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                            leftActionText = if (showProfileScreen) "👤" else "📷",
                            rightActionText = if (showProfileScreen) "⋮" else "✉️"
                        )
                    },
                    floatingActionButton = {
                        ScreenSwitchFab(
                            showProfileScreen = showProfileScreen,
                            onClick = { showProfileScreen = !showProfileScreen }
                        )
                    }
                ) { innerPadding ->
                    val screenModifier = Modifier.padding(
                        PaddingValues(
                            start = 0.dp,
                            top = innerPadding.calculateTopPadding(),
                            end = 0.dp,
                            bottom = innerPadding.calculateBottomPadding()
                        )
                    )

                    if (showProfileScreen) {
                        ProfileScreen(modifier = screenModifier)
                    } else {
                        HomeScreen(modifier = screenModifier)
                    }
                }
            }
        }
    }
}

/**
 * Zeigt FAB für Wechsel zwischen Home und Profil.
 *
 * @param showProfileScreen Definiert aktuell sichtbaren Screen.
 * @param onClick Führt Screen Wechsel aus.
 * @return `Unit`
 */
@Composable
private fun ScreenSwitchFab(
    showProfileScreen: Boolean,
    onClick: () -> Unit
) {
    FloatingActionButton(
        onClick = onClick,
        containerColor = MaterialTheme.colorScheme.primary,
        contentColor = MaterialTheme.colorScheme.onPrimary
    ) {
        Text(
            text = if (showProfileScreen) "🏠" else "👤",
            style = MaterialTheme.typography.titleLarge
        )
    }
}
