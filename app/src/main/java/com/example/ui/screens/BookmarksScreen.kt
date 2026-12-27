package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.data.local.PaperEntity
import com.example.data.local.StudyNoteEntity
import com.example.data.local.SubjectEntity
import com.example.ui.MainUiState
import com.example.ui.components.EmptyStatePanel
import com.example.ui.components.PaperCard
import com.example.ui.components.StudyNoteCard

@Composable
fun BookmarksScreen(
    uiState: MainUiState,
    onBack: () -> Unit,
    onOpenPaper: (String) -> Unit,
    onOpenNote: (String) -> Unit,
    onTogglePaperBookmark: (PaperEntity) -> Unit,
    onTogglePaperOffline: (PaperEntity) -> Unit,
    onWhatsAppPaper: (PaperEntity, SubjectEntity?) -> Unit,
    onEmailPaper: (PaperEntity, SubjectEntity?) -> Unit,
    onMoreSharePaper: (PaperEntity, SubjectEntity?) -> Unit,
    onToggleNoteBookmark: (StudyNoteEntity) -> Unit,
    onToggleNoteOffline: (StudyNoteEntity) -> Unit,
    onWhatsAppNote: (StudyNoteEntity, SubjectEntity?) -> Unit,
    onEmailNote: (StudyNoteEntity, SubjectEntity?) -> Unit,
    onMoreShareNote: (StudyNoteEntity, SubjectEntity?) -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)
    val subjectsById = remember(uiState.allSubjects) { uiState.allSubjects.associateBy { it.id } }

    Box(contentAlignment = Alignment.TopCenter, modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 840.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 4.dp, vertical = 6.dp)
            ) {
                IconButton(onClick = onBack) {
                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Navigate back")
                }
                Column {
                    Text(
                        text = "Saved Bookmarks",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "${uiState.bookmarkedPapers.size} Papers • ${uiState.bookmarkedNotes.size} Notes",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            LazyColumn(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                if (uiState.bookmarkedPapers.isEmpty() && uiState.bookmarkedNotes.isEmpty()) {
                    item {
                        EmptyStatePanel(
                            icon = Icons.Outlined.BookmarkBorder,
                            title = "No bookmarks yet",
                            hint = "Tap the bookmark icon on any paper or chapter note while studying."
                        )
                    }
                } else {
                    items(uiState.bookmarkedPapers, key = { it.id }) { paper ->
                        val subj = subjectsById[paper.subjectId]
                        PaperCard(
                            paper = paper,
                            subject = subj,
                            onOpen = { onOpenPaper(paper.id) },
                            onToggleBookmark = { onTogglePaperBookmark(paper) },
                            onToggleOffline = { onTogglePaperOffline(paper) },
                            onWhatsAppShare = { onWhatsAppPaper(paper, subj) },
                            onEmailShare = { onEmailPaper(paper, subj) },
                            onMoreShare = { onMoreSharePaper(paper, subj) }
                        )
                    }
                    items(uiState.bookmarkedNotes, key = { it.id }) { note ->
                        val subj = subjectsById[note.subjectId]
                        StudyNoteCard(
                            note = note,
                            subject = subj,
                            onOpen = { onOpenNote(note.id) },
                            onToggleBookmark = { onToggleNoteBookmark(note) },
                            onToggleOffline = { onToggleNoteOffline(note) },
                            onWhatsAppShare = { onWhatsAppNote(note, subj) },
                            onEmailShare = { onEmailNote(note, subj) },
                            onMoreShare = { onMoreShareNote(note, subj) }
                        )
                    }
                }
                item { Spacer(Modifier.height(16.dp)) }
            }
        }
    }
}
