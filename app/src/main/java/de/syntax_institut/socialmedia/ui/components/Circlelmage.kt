package de.syntax_institut.socialmedia.ui.components

// app/src/main/java/de/syntax_institut/socialmedia/ui/components/Circlelmage.kt
// Circlelmage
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
// TODO: ║       Circlelmage.kt       ║
// TODO: ╚════════════════════════════╝

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import de.syntax_institut.socialmedia.R
import de.syntax_institut.socialmedia.ui.theme.SocialMediaTheme

// TODO: ┏━ TASK #1.2 | #559
// TODO: ┗━ CircleImage

/**
 * Zeigt rundes Profilbild.
 *
 * @param imgResId Definiert Bild aus den App Ressourcen.
 * @param size Definiert Größe vom Profilbild.
 * @param modifier Steuert Layout und Styling von außen.
 * @return `Unit`
 */
@Composable
fun CircleImage(
    imgResId: Int,
    size: Dp,
    modifier: Modifier = Modifier
) {
    Image(
        painter = painterResource(id = imgResId),
        contentDescription = "Profilbild",
        contentScale = ContentScale.Crop,
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .border(
                width = 3.dp,
                color = MaterialTheme.colorScheme.primary,
                shape = CircleShape
            )
            .clip(CircleShape)
    )
}

/**
 * Zeigt Vorschau für CircleImage in mehreren Modi.
 *
 * @return `Unit`
 */
@ComponentPreviews
@Composable
private fun ProfileImagePreview() {
    SocialMediaTheme {
        CircleImage(
            imgResId = R.drawable.arjang_profile,
            size = 120.dp,
            modifier = Modifier.padding(16.dp)
        )
    }
}
