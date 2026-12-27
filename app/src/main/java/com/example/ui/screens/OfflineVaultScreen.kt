package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CloudDone
import androidx.compose.material.icons.rounded.CloudOff
import androidx.compose.material.icons.rounded.Storage
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.data.local.PaperEntity
import com.example.data.local.StudyNoteEntity
import com.example.data.local.SubjectEntity
import com.example.ui.MainUiState
import com.example.ui.components.EmptyStatePanel
import com.example.ui.components.PaperCard
import com.example.ui.components.StudyNoteCard
import com.example.ui.theme.SuccessEmerald
import java.util.Locale

@Composable
fun OfflineVaultScreen(
    uiState: MainUiState,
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
    val subjectsById = remember(uiState.allSubjects) { uiState.allSubjects.associateBy { it.id } }
    var filterTab by remember { mutableIntStateOf(0) } // 0 = All, 1 = Papers, 2 = Notes

    val shownPapers = if (filterTab == 2) emptyList() else uiState.offlinePapers
    val shownNotes = if (filterTab == 1) emptyList() else uiState.offlineNotes
    val sizeLabel = String.format(Locale.US, "%.1f MB", uiState.totalOfflineSizeMb)

    Box(contentAlignment = Alignment.TopCenter, modifier = modifier.fillMaxSize()) {
        LazyColumn(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 840.dp)
        ) {
            item {
                Text(
                    text = "Offline Vault",
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Read & share anytime without internet connection",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)
                    ),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.2f))
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(50.dp)
                                .clip(CircleShape)
                                .background(SuccessEmerald.copy(alpha = 0.16f))
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.CloudDone,
                                contentDescription = null,
                                tint = SuccessEmerald,
                                modifier = Modifier.size(26.dp)
                            )
                        }
                        Spacer(Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "${uiState.offlinePapers.size} Papers • ${uiState.offlineNotes.size} Notes",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Stored locally inside Room database",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Icon(
                                imageVector = Icons.Rounded.Storage,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(Modifier.height(2.dp))
                            Text(
                                text = sizeLabel,
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }

            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = filterTab == 0,
                        onClick = { filterTab = 0 },
                        label = { Text("All (${uiState.offlinePapers.size + uiState.offlineNotes.size})") }
                    )
                    FilterChip(
                        selected = filterTab == 1,
                        onClick = { filterTab = 1 },
                        label = { Text("Papers (${uiState.offlinePapers.size})") }
                    )
                    FilterChip(
                        selected = filterTab == 2,
                        onClick = { filterTab = 2 },
                        label = { Text("Notes (${uiState.offlineNotes.size})") }
                    )
                }
            }

            if (shownPapers.isEmpty() && shownNotes.isEmpty()) {
                item {
                    EmptyStatePanel(
                        icon = Icons.Rounded.CloudOff,
                        title = "Your offline vault is empty",
                        hint = "Tap the download icon on any model paper, PYQ, or study note to keep it pinned here."
                    )
                }
            } else {
                items(shownPapers, key = { it.id }) { paper ->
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
                items(shownNotes, key = { it.id }) { note ->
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
