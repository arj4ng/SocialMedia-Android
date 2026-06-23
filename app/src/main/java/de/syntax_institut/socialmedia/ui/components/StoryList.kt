package de.syntax_institut.socialmedia.ui.components

// app/src/main/java/de/syntax_institut/socialmedia/ui/components/StoryList.kt
// StoryList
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
// TODO: ║       StoryList.kt         ║
// TODO: ╚════════════════════════════╝

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import de.syntax_institut.socialmedia.R
import de.syntax_institut.socialmedia.ui.theme.SocialMediaTheme

// TODO: ┏━ TASK #3.2 | #571
// TODO: ┗━ StoryList

/**
 * Zeigt mehrere Storys nebeneinander.
 *
 * @param stories Definiert angezeigte Liste von Storys.
 * @param modifier Steuert Layout und Styling von außen.
 * @return `Unit`
 */
@Composable
fun StoryList(
    stories: List<StoryListItemData>,
    modifier: Modifier = Modifier
) {
    LazyRow(
        modifier = modifier,
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        items(stories) { story ->
            StoryItemRing(
                imgResId = story.imgResId,
                userName = story.userName
            )
        }
    }
}

// Hier liegen Platzhalterdaten für Story Liste
data class StoryListItemData(
    val imgResId: Int,
    val userName: String
)

/**
 * Zeigt Vorschau für StoryList in mehreren Modi.
 *
 * @return `Unit`
 */
@ComponentPreviews
@Composable
private fun StoryListPreview() {
    val storyList = listOf(
        StoryListItemData(
            imgResId = R.drawable.arjang_profile,
            userName = "Arjang"
        ),
        StoryListItemData(
            imgResId = R.drawable.arjang_profile,
            userName = "Mila"
        ),
        StoryListItemData(
            imgResId = R.drawable.arjang_profile,
            userName = "Noah"
        ),
        StoryListItemData(
            imgResId = R.drawable.arjang_profile,
            userName = "Lina"
        ),
        StoryListItemData(
            imgResId = R.drawable.arjang_profile,
            userName = "Sami"
        )
    )

    SocialMediaTheme {
        StoryList(
            stories = storyList
        )
    }
}
