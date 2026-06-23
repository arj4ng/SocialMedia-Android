package de.syntax_institut.socialmedia.ui.screens

// app/src/main/java/de/syntax_institut/socialmedia/ui/screens/HomeScreen.kt
// HomeScreen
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
// TODO: ║       HomeScreen.kt        ║
// TODO: ╚════════════════════════════╝

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import de.syntax_institut.socialmedia.R
import de.syntax_institut.socialmedia.ui.components.ComponentPreviews
import de.syntax_institut.socialmedia.ui.components.HomeHeader
import de.syntax_institut.socialmedia.ui.components.PostItem
import de.syntax_institut.socialmedia.ui.components.PostListItemData
import de.syntax_institut.socialmedia.ui.components.StoryList
import de.syntax_institut.socialmedia.ui.components.StoryListItemData
import de.syntax_institut.socialmedia.ui.theme.SocialMediaTheme

// TODO: ┏━ TASK #1.1 | #583
// TODO: ┗━ Home Screen

/**
 * Zeigt Startseite mit Storys und Post Feed.
 *
 * @param modifier Steuert Layout und Styling von außen.
 * @return `Unit`
 */
@Composable
fun HomeScreen(
    modifier: Modifier = Modifier
) {
    val stories = listOf(
        StoryListItemData(R.drawable.arjang_profile, "Arjang"),
        StoryListItemData(R.drawable.arjang_profile, "Mila"),
        StoryListItemData(R.drawable.arjang_profile, "Noah"),
        StoryListItemData(R.drawable.arjang_profile, "Lina"),
        StoryListItemData(R.drawable.arjang_profile, "Sami")
    )

    val posts = listOf(
        PostListItemData(
            profileImgResId = R.drawable.arjang_profile,
            postImgResId = R.drawable.florian_olivo_4hbj_eymz1o_unsplash,
            userName = "Arjang Khademi",
            postTime = "Vor 12 Minuten",
            captionText = "Neuer Feed Test mit klaren Karten und dunklerem Header Look.",
            likeCount = "2,1 Tsd.",
            commentCount = "184",
            shareCount = "29"
        ),
        PostListItemData(
            profileImgResId = R.drawable.arjang_profile,
            postImgResId = R.drawable.florian_olivo_4hbj_eymz1o_unsplash,
            userName = "Mila Weber",
            postTime = "Vor 1 Stunde",
            captionText = "Heute neue Ideen gesammelt und direkt erste Screens umgesetzt.",
            likeCount = "842",
            commentCount = "56",
            shareCount = "11"
        ),
        PostListItemData(
            profileImgResId = R.drawable.arjang_profile,
            postImgResId = R.drawable.florian_olivo_4hbj_eymz1o_unsplash,
            userName = "Noah Klein",
            postTime = "Gestern",
            captionText = "Farben, Rhythmus und Komponenten machen App sofort lebendiger.",
            likeCount = "4,8 Tsd.",
            commentCount = "231",
            shareCount = "74"
        )
    )

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                HomeHeader(
                    appName = "Socially",
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
            }

            item {
                StoryList(
                    stories = stories
                )
            }

            item {
                Text(
                    text = "Neu im Feed",
                    modifier = Modifier.padding(horizontal = 16.dp),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            items(posts) { post ->
                PostItem(
                    profileImgResId = post.profileImgResId,
                    postImgResId = post.postImgResId,
                    userName = post.userName,
                    postTime = post.postTime,
                    captionText = post.captionText,
                    likeCount = post.likeCount,
                    commentCount = post.commentCount,
                    shareCount = post.shareCount,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }
        }
    }
}

/**
 * Zeigt Vorschau für HomeScreen in mehreren Modi.
 *
 * @return `Unit`
 */
@ComponentPreviews
@Composable
private fun HomeScreenPreview() {
    SocialMediaTheme {
        HomeScreen()
    }
}
