package de.syntax_institut.socialmedia.ui.components

// app/src/main/java/de/syntax_institut/socialmedia/ui/components/StoryItem.kt
// StoryItem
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
// TODO: ║        StoryItem.kt        ║
// TODO: ╚════════════════════════════╝

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import de.syntax_institut.socialmedia.R
import de.syntax_institut.socialmedia.ui.theme.SocialMediaTheme

// TODO: ┏━ TASK #1.4 | #561
// TODO: ┗━ StoryItem

/**
 * Zeigt Storybild mit Namen.
 *
 * @param imgResId Definiert Profilbild aus Ressourcen.
 * @param userName Definiert angezeigten Nutzernamen.
 * @param modifier Steuert Layout und Styling von außen.
 * @param imageSize Definiert Größe vom Storybild.
 * @return `Unit`
 */
@Composable
fun StoryItem(
    imgResId: Int,
    userName: String,
    modifier: Modifier = Modifier,
    imageSize: Dp = 72.dp
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        CircleImage(
            imgResId = imgResId,
            size = imageSize
        )

        Text(
            text = userName,
            modifier = Modifier.padding(top = 8.dp),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center
        )
    }
}

// TODO: ┏━ TASK #1.5 | #562
// TODO: ┗━ Story Item Kreis

/**
 * Zeigt Storybild mit buntem Ring.
 *
 * @param imgResId Definiert Profilbild aus Ressourcen.
 * @param userName Definiert angezeigten Nutzernamen.
 * @param modifier Steuert Layout und Styling von außen.
 * @param imageSize Definiert Größe vom Storybild.
 * @return `Unit`
 */
@Composable
fun StoryItemRing(
    imgResId: Int,
    userName: String,
    modifier: Modifier = Modifier,
    imageSize: Dp = 78.dp
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(imageSize)
                .border(
                    width = 4.dp,
                    brush = Brush.sweepGradient(
                        listOf(
                            Color(0xFFF9CE34),
                            Color(0xFFEE2A7B),
                            Color(0xFF6228D7),
                            Color(0xFFF9CE34)
                        )
                    ),
                    shape = CircleShape
                )
                .padding(4.dp),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(imageSize - 8.dp)
                    .background(
                        color = MaterialTheme.colorScheme.surface,
                        shape = CircleShape
                    )
                    .padding(3.dp),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = imgResId),
                    contentDescription = "Profilbild",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(imageSize - 14.dp)
                        .clip(CircleShape)
                )
            }
        }

        Text(
            text = userName,
            modifier = Modifier.padding(top = 8.dp),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center
        )
    }
}

/**
 * Zeigt Vorschau für StoryItemRing in mehreren Modi.
 *
 * @return `Unit`
 */
@ComponentPreviews
@Composable
private fun StoryItemRingPreview() {
    SocialMediaTheme {
        StoryItemRing(
            imgResId = R.drawable.arjang_profile,
            userName = "Arjang",
            modifier = Modifier.padding(16.dp)
        )
    }
}
