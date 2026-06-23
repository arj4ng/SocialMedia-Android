package de.syntax_institut.socialmedia.ui.components

// app/src/main/java/de/syntax_institut/socialmedia/ui/components/PostList.kt
// PostList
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
// TODO: ║        PostList.kt         ║
// TODO: ╚════════════════════════════╝

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import de.syntax_institut.socialmedia.R
import de.syntax_institut.socialmedia.ui.theme.SocialMediaTheme

// TODO: ┏━ TASK #3.1 | #570
// TODO: ┗━ PostList

/**
 * Zeigt mehrere Posts untereinander.
 *
 * @param posts Definiert angezeigte Liste von Posts.
 * @param modifier Steuert Layout und Styling von außen.
 * @return `Unit`
 */
@Composable
fun PostList(
    posts: List<PostListItemData>,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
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

// Hier liegen Platzhalterdaten für Post Liste
data class PostListItemData(
    val profileImgResId: Int,
    val postImgResId: Int,
    val userName: String,
    val postTime: String,
    val captionText: String,
    val likeCount: String,
    val commentCount: String,
    val shareCount: String
)

/**
 * Zeigt Vorschau für PostList in mehreren Modi.
 *
 * @return `Unit`
 */
@ComponentPreviews
@Composable
private fun PostListPreview() {
    val postList = listOf(
        PostListItemData(
            profileImgResId = R.drawable.arjang_profile,
            postImgResId = R.drawable.florian_olivo_4hbj_eymz1o_unsplash,
            userName = "Arjang Khademi",
            postTime = "Vor 12 Minuten",
            captionText = "Neuer Feed Test mit frischem Bild und klareren Karten.",
            likeCount = "2,1 Tsd.",
            commentCount = "184",
            shareCount = "29"
        ),
        PostListItemData(
            profileImgResId = R.drawable.arjang_profile,
            postImgResId = R.drawable.florian_olivo_4hbj_eymz1o_unsplash,
            userName = "Mila Weber",
            postTime = "Vor 1 Stunde",
            captionText = "Heute neue Ideen gesammelt und direkt erste Mockups gebaut.",
            likeCount = "842",
            commentCount = "56",
            shareCount = "11"
        ),
        PostListItemData(
            profileImgResId = R.drawable.arjang_profile,
            postImgResId = R.drawable.florian_olivo_4hbj_eymz1o_unsplash,
            userName = "Noah Klein",
            postTime = "Gestern",
            captionText = "Licht, Farben und gute Typo machen halbe App schon besser.",
            likeCount = "4,8 Tsd.",
            commentCount = "231",
            shareCount = "74"
        )
    )

    SocialMediaTheme {
        PostList(
            posts = postList
        )
    }
}
