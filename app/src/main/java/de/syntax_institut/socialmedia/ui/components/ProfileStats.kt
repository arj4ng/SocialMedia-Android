package de.syntax_institut.socialmedia.ui.components

// app/src/main/java/de/syntax_institut/socialmedia/ui/components/ProfileStats.kt
// ProfileStats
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
// TODO: ║       ProfileStats.kt      ║
// TODO: ╚════════════════════════════╝

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import de.syntax_institut.socialmedia.ui.theme.SocialMediaTheme

// TODO: ┏━ TASK #2.2 | #566
// TODO: ┗━ ProfileStats

/**
 * Zeigt Profilstatistiken nebeneinander.
 *
 * @param postCount Definiert Anzahl Posts.
 * @param followerCount Definiert Anzahl Follower.
 * @param followingCount Definiert Anzahl gefolgter Accounts.
 * @param modifier Steuert Layout und Styling von außen.
 * @return `Unit`
 */
@Composable
fun ProfileStats(
    postCount: String,
    followerCount: String,
    followingCount: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        ProfileStatItem(
            valueText = postCount,
            labelText = "Posts",
            modifier = Modifier.widthIn(min = 92.dp)
        )

        ProfileStatItem(
            valueText = followerCount,
            labelText = "Follower",
            modifier = Modifier.widthIn(min = 120.dp)
        )

        ProfileStatItem(
            valueText = followingCount,
            labelText = "Following",
            modifier = Modifier.widthIn(min = 92.dp)
        )
    }
}

/**
 * Zeigt einzelnen Statistikblock.
 *
 * @param valueText Definiert angezeigten Wert.
 * @param labelText Definiert Bezeichnung unter dem Wert.
 * @param modifier Steuert Layout und Styling von außen.
 * @return `Unit`
 */
@Composable
private fun ProfileStatItem(
    valueText: String,
    labelText: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
                        .background(
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                shape = RoundedCornerShape(18.dp)
            )
            .padding(horizontal = 12.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = valueText,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.onSurface
        )

        Text(
            text = labelText,
            modifier = Modifier.padding(top = 4.dp),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
    }
}

/**
 * Zeigt Vorschau für ProfileStats in mehreren Modi.
 *
 * @return `Unit`
 */
@ComponentPreviews
@Composable
private fun ProfileStatsPreview() {
    SocialMediaTheme {
        ProfileStats(
            postCount = "128",
            followerCount = "12,4 Tsd.",
            followingCount = "532",
            modifier = Modifier.padding(16.dp)
        )
    }
}
