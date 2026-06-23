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
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import de.syntax_institut.socialmedia.ui.components.HomeHeader
import de.syntax_institut.socialmedia.ui.screens.HomeScreen
import de.syntax_institut.socialmedia.ui.theme.SocialMediaTheme

// TODO: ┏━ TASK #1.3 | #585
// TODO: ┗━ Scaffold

/**
 * Startet App und zeigt Home Screen im klassischen Scaffold Layout.
 *
 * @return `Unit`
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SocialMediaTheme {
                Scaffold(
                    containerColor = MaterialTheme.colorScheme.background,
                    topBar = {
                        HomeHeader(
                            appName = "Socially",
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                            leftActionText = "📷",
                            rightActionText = "✉️"
                        )
                    },
                    floatingActionButton = {
                        SocialFab()
                    }
                ) { innerPadding ->
                    HomeScreen(
                        modifier = Modifier.padding(
                            PaddingValues(
                                start = 0.dp,
                                top = innerPadding.calculateTopPadding(),
                                end = 0.dp,
                                bottom = innerPadding.calculateBottomPadding()
                            )
                        )
                    )
                }
            }
        }
    }
}

/**
 * Zeigt einfachen Action Button für neuen Post.
 *
 * @return `Unit`
 */
@Composable
private fun SocialFab() {
    FloatingActionButton(
        onClick = {},
        containerColor = MaterialTheme.colorScheme.primary,
        contentColor = MaterialTheme.colorScheme.onPrimary
    ) {
        Text(
            text = "+",
            style = MaterialTheme.typography.headlineSmall
        )
    }
}
