package de.syntax_institut.socialmedia.ui.components

// app/src/main/java/de/syntax_institut/socialmedia/ui/components/HomeHeader.kt
// HomeHeader
//
// Created by Arjang Khademi on 18.06.2026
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
// TODO: ║       HomeHeader.kt        ║
// TODO: ╚════════════════════════════╝

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import de.syntax_institut.socialmedia.ui.theme.SocialMediaTheme

// TODO: ┏━ TASK #2.4 | #568
// TODO: ┗━ HomeHeader

/**
 * Zeigt Kopfbereich für Startseite.
 *
 * @param appName Definiert Namen von App im Header.
 * @param modifier Steuert Layout und Styling von außen.
 * @param leftActionText Definiert linke Aktion im Header.
 * @param rightActionText Definiert rechte Aktion im Header.
 * @return `Unit`
 */
@Composable
fun HomeHeader(
    appName: String,
    modifier: Modifier = Modifier,
    leftActionText: String = "📷",
    rightActionText: String = "📥"
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(26.dp),
        tonalElevation = 6.dp,
        color = MaterialTheme.colorScheme.surfaceContainerLow
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            HeaderActionBubble(
                actionText = leftActionText
            )

            Text(
                text = appName,
                style = MaterialTheme.typography.headlineSmall,
                fontFamily = FontFamily.Cursive,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 28.sp,
                color = MaterialTheme.colorScheme.onSurface
            )

            HeaderActionBubble(
                actionText = rightActionText
            )
        }
    }
}

/**
 * Zeigt runde Aktionsfläche im Header.
 *
 * @param actionText Definiert Zeichen oder Icon in Bubble.
 * @param modifier Steuert Layout und Styling von außen.
 * @return `Unit`
 */
@Composable
private fun HeaderActionBubble(
    actionText: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .background(
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                shape = CircleShape
            )
            .padding(horizontal = 12.dp, vertical = 10.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = actionText,
            style = MaterialTheme.typography.titleMedium
        )
    }
}

/**
 * Zeigt Vorschau für HomeHeader in mehreren Modi.
 *
 * @return `Unit`
 */
@ComponentPreviews
@Composable
private fun HomeHeaderPreview() {
    SocialMediaTheme {
        HomeHeader(
            appName = "FotoFreunde",
            modifier = Modifier.padding(16.dp)
        )
    }
}
