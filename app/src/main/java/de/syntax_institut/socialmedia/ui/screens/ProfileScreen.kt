package de.syntax_institut.socialmedia.ui.screens

// app/src/main/java/de/syntax_institut/socialmedia/ui/screens/ProfileScreen.kt
// ProfileScreen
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
// TODO: ║      ProfileScreen.kt      ║
// TODO: ╚════════════════════════════╝

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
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
import de.syntax_institut.socialmedia.ui.components.CircleImage
import de.syntax_institut.socialmedia.ui.components.ComponentPreviews
import de.syntax_institut.socialmedia.ui.components.HomeHeader
import de.syntax_institut.socialmedia.ui.components.ProfileStats
import de.syntax_institut.socialmedia.ui.theme.SocialMediaTheme

// TODO: ┏━ TASK #1.2 | #584
// TODO: ┗━ Profil Screen

/**
 * Zeigt Profil Screen mit Bild, Daten, Bio und Post Gitter.
 *
 * @param modifier Steuert Layout und Styling von außen.
 * @return `Unit`
 */
@Composable
fun ProfileScreen(
    modifier: Modifier = Modifier
) {
    val postGrid = listOf(
        ProfilePostItemData(R.drawable.florian_olivo_4hbj_eymz1o_unsplash, "Profil Post 1"),
        ProfilePostItemData(R.drawable.arjang_profile, "Profil Post 2"),
        ProfilePostItemData(R.drawable.florian_olivo_4hbj_eymz1o_unsplash, "Profil Post 3"),
        ProfilePostItemData(R.drawable.arjang_profile, "Profil Post 4"),
        ProfilePostItemData(R.drawable.florian_olivo_4hbj_eymz1o_unsplash, "Profil Post 5"),
        ProfilePostItemData(R.drawable.arjang_profile, "Profil Post 6")
    )

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                HomeHeader(
                    appName = "Profil",
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                    leftActionText = "◀️",
                    rightActionText = "⋮"
                )
            }

            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    CircleImage(
                        imgResId = R.drawable.arjang_profile,
                        size = 104.dp
                    )

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "Arjang Khademi",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground
                        )

                        Text(
                            text = "@arj4ng",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    Surface(
                        shape = RoundedCornerShape(28.dp),
                        tonalElevation = 3.dp,
                        color = MaterialTheme.colorScheme.surfaceContainerLow
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 18.dp, vertical = 18.dp),
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            ProfileStats(
                                postCount = "128",
                                followerCount = "12,4 Tsd.",
                                followingCount = "532"
                            )

                            Column(
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = "Über mich",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )

                                Text(
                                    text = "UI, Mobile, Designsysteme und kleine Ideen für bessere Social Apps.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            item {
                Text(
                    text = "Letzte Posts",
                    modifier = Modifier.padding(horizontal = 20.dp),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            item {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(3),
                    state = rememberLazyGridState(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(376.dp)
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    userScrollEnabled = false
                ) {
                    items(postGrid) { post ->
                        Image(
                            painter = painterResource(id = post.imgResId),
                            contentDescription = post.description,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(116.dp)
                                .clip(RoundedCornerShape(22.dp))
                        )
                    }
                }
            }
        }
    }
}

/**
 * Hält Beispieldaten für Profil Posts.
 *
 * @param imgResId Definiert Bild aus Ressourcen.
 * @param description Definiert Beschreibung für Accessibility.
 * @return `ProfilePostItemData`
 */
data class ProfilePostItemData(
    val imgResId: Int,
    val description: String
)

/**
 * Zeigt Vorschau für ProfileScreen in mehreren Modi.
 *
 * @return `Unit`
 */
@ComponentPreviews
@Composable
private fun ProfileScreenPreview() {
    SocialMediaTheme {
        ProfileScreen()
    }
}
