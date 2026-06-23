package de.syntax_institut.socialmedia.ui.components

// app/src/main/java/de/syntax_institut/socialmedia/ui/components/PostItem.kt
// PostItem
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
// TODO: ║        PostItem.kt         ║
// TODO: ╚════════════════════════════╝

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import de.syntax_institut.socialmedia.R
import de.syntax_institut.socialmedia.ui.theme.SocialMediaTheme

// TODO: ┏━ TASK #2.3 | #567
// TODO: ┗━ PostItem

// TODO: ┏━ TASK #3.4 | #572
// TODO: ┗━ Posts erweitern

/**
 * Zeigt kompletten Social Media Post.
 *
 * @param profileImgResId Definiert Profilbild aus Ressourcen.
 * @param postImgResId Definiert Post Bild aus Ressourcen.
 * @param userName Definiert angezeigten Nutzernamen.
 * @param postTime Definiert Zeitstempel vom Post.
 * @param captionText Definiert Beschreibungstext vom Post.
 * @param likeCount Definiert Anzahl Likes.
 * @param commentCount Definiert Anzahl Kommentare.
 * @param shareCount Definiert Anzahl Shares.
 * @param modifier Steuert Layout und Styling von außen.
 * @return `Unit`
 */
@Composable
fun PostItem(
    profileImgResId: Int,
    postImgResId: Int,
    userName: String,
    postTime: String,
    captionText: String,
    likeCount: String,
    commentCount: String,
    shareCount: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(28.dp),
        tonalElevation = 6.dp,
        color = MaterialTheme.colorScheme.surfaceContainerLow
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    CircleImage(
                        imgResId = profileImgResId,
                        size = 46.dp
                    )

                    Column {
                        Text(
                            text = userName,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Text(
                            text = postTime,
                            modifier = Modifier.padding(top = 2.dp),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Text(
                    text = "•••",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Image(
                painter = painterResource(id = postImgResId),
                contentDescription = "Post Bild",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(260.dp)
                    .clip(RoundedCornerShape(22.dp))
            )

            // Hier zeigt Komponente Post Aktionen
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    PostActionBubble(actionText = "♥️")
                    PostActionBubble(actionText = "💬")
                    PostActionBubble(actionText = "📤")
                }

                Text(
                    text = "Gespeichert",
                    modifier = Modifier
                        .background(
                            color = MaterialTheme.colorScheme.surfaceContainerHigh,
                            shape = RoundedCornerShape(999.dp)
                        )
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Hier zeigt Komponente Zusatzinfos zum Post
            Column(
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "$likeCount Likes",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Text(
                    text = "$userName  $captionText",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Text(
                    text = "Alle $commentCount Kommentare ansehen · $shareCount geteilt",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

/**
 * Zeigt kleine Aktionsfläche für Post Aktionen.
 *
 * @param actionText Definiert Zeichen oder Icon in Bubble.
 * @param modifier Steuert Layout und Styling von außen.
 * @return `Unit`
 */
@Composable
private fun PostActionBubble(
    actionText: String,
    modifier: Modifier = Modifier
) {
    Text(
        text = actionText,
        modifier = modifier
            .background(
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                shape = RoundedCornerShape(999.dp)
            )
            .padding(horizontal = 12.dp, vertical = 8.dp),
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.onSurface
    )
}

/**
 * Zeigt Vorschau für PostItem in mehreren Modi.
 *
 * @return `Unit`
 */
@ComponentPreviews
@Composable
private fun PostItemPreview() {
    SocialMediaTheme {
        PostItem(
            profileImgResId = R.drawable.arjang_profile,
            postImgResId = R.drawable.florian_olivo_4hbj_eymz1o_unsplash,
            userName = "Arjang Khademi",
            postTime = "Vor 12 Minuten",
            captionText = "Neuer Look, neuer Feed, neue Ideen für nächste App Screens.",
            likeCount = "2,1 Tsd.",
            commentCount = "184",
            shareCount = "29",
            modifier = Modifier.padding(16.dp)
        )
    }
}
