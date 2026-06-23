package de.syntax_institut.socialmedia.ui.components

// app/src/main/java/de/syntax_institut/socialmedia/ui/components/PostInfoRow.kt
// PostInfoRow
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
// TODO: ║       PostInfoRow.kt       ║
// TODO: ╚════════════════════════════╝

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import de.syntax_institut.socialmedia.ui.theme.SocialMediaTheme

// TODO: ┏━ TASK #2.1 | #565
// TODO: ┗━ PostInfoRow

/**
 * Zeigt Post Infos nebeneinander.
 *
 * @param likeCount Definiert Anzahl Likes.
 * @param commentCount Definiert Anzahl Kommentare.
 * @param shareCount Definiert Anzahl Shares.
 * @param modifier Steuert Layout und Styling von außen.
 * @return `Unit`
 */
@Composable
fun PostInfoRow(
    likeCount: String,
    commentCount: String,
    shareCount: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        PostInfoChip(
            iconText = "💗",
            valueText = likeCount
        )

        PostInfoChip(
            iconText = "💬",
            valueText = commentCount
        )

        PostInfoChip(
            iconText = "📤",
            valueText = shareCount
        )
    }
}

/**
 * Zeigt einzelnes Info Feld für Post.
 *
 * @param iconText Definiert Symbol vom Feld.
 * @param valueText Definiert angezeigten Wert.
 * @param modifier Steuert Layout und Styling von außen.
 * @return `Unit`
 */
@Composable
private fun PostInfoChip(
    iconText: String,
    valueText: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .background(
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                shape = RoundedCornerShape(999.dp)
            )
            .padding(horizontal = 12.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text(
            text = iconText,
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary
        )

        Text(
            text = valueText,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

/**
 * Zeigt Vorschau für PostInfoRow in mehreren Modi.
 *
 * @return `Unit`
 */
@ComponentPreviews
@Composable
private fun PostInfoRowPreview() {
    SocialMediaTheme {
        PostInfoRow(
            likeCount = "2,4 Tsd.",
            commentCount = "184",
            shareCount = "32",
            modifier = Modifier.padding(16.dp)
        )
    }
}
