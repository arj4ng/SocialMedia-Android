package de.syntax_institut.socialmedia.ui.screens

// app/src/main/java/de/syntax_institut/socialmedia/ui/screens/DmScreen.kt
// DmScreen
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
// TODO: ║        DmScreen.kt         ║
// TODO: ╚════════════════════════════╝

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import de.syntax_institut.socialmedia.R
import de.syntax_institut.socialmedia.ui.components.ComponentPreviews
import de.syntax_institut.socialmedia.ui.components.MessagePreviewCard
import de.syntax_institut.socialmedia.ui.components.SearchBar
import de.syntax_institut.socialmedia.ui.theme.SocialMediaTheme

// TODO: ┏━ TASK #1.5 | #587
// TODO: ┗━ DM Screen

/**
 * Zeigt DM Screen mit Suchleiste und Chat Vorschauen.
 *
 * @param modifier Steuert Layout und Styling von außen.
 * @return `Unit`
 */
@Composable
fun DmScreen(
    modifier: Modifier = Modifier
) {
    val messages = listOf(
        DmPreviewItemData(
            imgResId = R.drawable.arjang_profile,
            userName = "Mila Weber",
            messageText = "Hast du neue Screens für Feed und Profil?",
            timeText = "09:12",
            unreadCount = "2"
        ),
        DmPreviewItemData(
            imgResId = R.drawable.arjang_profile,
            userName = "Noah Klein",
            messageText = "Code sieht clean aus. Schick später Repo Stand.",
            timeText = "08:47",
            unreadCount = "1"
        ),
        DmPreviewItemData(
            imgResId = R.drawable.arjang_profile,
            userName = "Lina Hart",
            messageText = "Perfekt. Ich kümmere mich dann um Farben und Texte.",
            timeText = "Gestern",
            unreadCount = ""
        ),
        DmPreviewItemData(
            imgResId = R.drawable.arjang_profile,
            userName = "Sami Noor",
            messageText = "Lass später kurz Call machen wegen Navigation.",
            timeText = "Gestern",
            unreadCount = "3"
        ),
        DmPreviewItemData(
            imgResId = R.drawable.arjang_profile,
            userName = "Design Team",
            messageText = "Neue Referenzen hochgeladen. Check mal den neuen Header.",
            timeText = "Mo",
            unreadCount = "7"
        )
    )

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column(
                modifier = Modifier.padding(top = 12.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "Nachrichten",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Text(
                    text = "Bleib mit Creator und Freunden im Austausch.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        item {
            SearchBar(
                placeholderText = "Suche nach Chat oder Person",
                filterText = "Ungelesen"
            )
        }

        items(messages) { message ->
            MessagePreviewCard(
                imgResId = message.imgResId,
                userName = message.userName,
                messageText = message.messageText,
                timeText = message.timeText,
                unreadCount = message.unreadCount
            )
        }
    }
}

/**
 * Hält Beispieldaten für Chat Vorschau.
 *
 * @param imgResId Definiert Profilbild aus Ressourcen.
 * @param userName Definiert Namen vom Chat.
 * @param messageText Definiert letzte Nachricht.
 * @param timeText Definiert Zeitstempel.
 * @param unreadCount Definiert Anzahl ungelesener Nachrichten.
 * @return `DmPreviewItemData`
 */
data class DmPreviewItemData(
    val imgResId: Int,
    val userName: String,
    val messageText: String,
    val timeText: String,
    val unreadCount: String
)

/**
 * Zeigt Vorschau für DmScreen in mehreren Modi.
 *
 * @return `Unit`
 */
@ComponentPreviews
@Composable
private fun DmScreenPreview() {
    SocialMediaTheme {
        DmScreen()
    }
}
