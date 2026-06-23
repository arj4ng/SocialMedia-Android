package de.syntax_institut.socialmedia.ui.components

// app/src/main/java/de/syntax_institut/socialmedia/ui/components/PostGrid.kt
// PostGrid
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
// TODO: ║        PostGrid.kt         ║
// TODO: ╚════════════════════════════╝

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import de.syntax_institut.socialmedia.R
import de.syntax_institut.socialmedia.ui.theme.SocialMediaTheme

// TODO: ┏━ TASK #3.3 | #573
// TODO: ┗━ PostGrid

/**
 * Zeigt Posts als Bildgitter.
 *
 * @param posts Definiert angezeigte Liste von Grid Einträgen.
 * @param modifier Steuert Layout und Styling von außen.
 * @return `Unit`
 */
@Composable
fun PostGrid(
    posts: List<PostGridItemData>,
    modifier: Modifier = Modifier
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(posts) { post ->
            Image(
                painter = painterResource(id = post.imgResId),
                contentDescription = post.description,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .clip(RoundedCornerShape(18.dp))
            )
        }
    }
}

// Hier liegen Platzhalterdaten für Post Gitter
data class PostGridItemData(
    val imgResId: Int,
    val description: String
)

/**
 * Zeigt Vorschau für PostGrid in mehreren Modi.
 *
 * @return `Unit`
 */
@ComponentPreviews
@Composable
private fun PostGridPreview() {
    val postGrid = listOf(
        PostGridItemData(
            imgResId = R.drawable.florian_olivo_4hbj_eymz1o_unsplash,
            description = "Technik Bild 1"
        ),
        PostGridItemData(
            imgResId = R.drawable.arjang_profile,
            description = "Profil Bild 1"
        ),
        PostGridItemData(
            imgResId = R.drawable.florian_olivo_4hbj_eymz1o_unsplash,
            description = "Technik Bild 2"
        ),
        PostGridItemData(
            imgResId = R.drawable.arjang_profile,
            description = "Profil Bild 2"
        ),
        PostGridItemData(
            imgResId = R.drawable.florian_olivo_4hbj_eymz1o_unsplash,
            description = "Technik Bild 3"
        ),
        PostGridItemData(
            imgResId = R.drawable.arjang_profile,
            description = "Profil Bild 3"
        ),
        PostGridItemData(
            imgResId = R.drawable.florian_olivo_4hbj_eymz1o_unsplash,
            description = "Technik Bild 4"
        ),
        PostGridItemData(
            imgResId = R.drawable.arjang_profile,
            description = "Profil Bild 4"
        ),
        PostGridItemData(
            imgResId = R.drawable.florian_olivo_4hbj_eymz1o_unsplash,
            description = "Technik Bild 5"
        )
    )

    SocialMediaTheme {
        PostGrid(
            posts = postGrid,
            modifier = Modifier.padding(8.dp)
        )
    }
}
