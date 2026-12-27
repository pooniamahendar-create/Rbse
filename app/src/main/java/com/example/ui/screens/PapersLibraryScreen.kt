package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.SearchOff
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.local.PaperEntity
import com.example.data.local.StudyNoteEntity
import com.example.data.local.SubjectEntity
import com.example.ui.MainUiState
import com.example.ui.components.ClassSegmentedToggle
import com.example.ui.components.EmptyStatePanel
import com.example.ui.components.PaperCard
import com.example.ui.components.StudyNoteCard

@Composable
fun PapersLibraryScreen(
    uiState: MainUiState,
    onSelectClass: (Int) -> Unit,
    onUpdateSearch: (String) -> Unit,
    onUpdateFilter: (String) -> Unit,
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
    var selectedSubjectId by remember(uiState.selectedClass) { mutableStateOf("ALL") }
    val subjectsById = remember(uiState.allSubjects) { uiState.allSubjects.associateBy { it.id } }
    val query = uiState.searchQuery.trim().lowercase()

    val filteredPapers = remember(uiState.classPapers, selectedSubjectId, uiState.papersFilterType, query) {
        uiState.classPapers.filter { p ->
            val matchSubj = selectedSubjectId == "ALL" || p.subjectId == selectedSubjectId
            val matchType = when (uiState.papersFilterType) {
                "MODEL" -> p.paperType == "MODEL"
                "PYQ" -> p.paperType == "PYQ"
                "NOTES" -> false
                else -> true
            }
            val subjName = subjectsById[p.subjectId]?.name?.lowercase() ?: ""
            val matchQuery = query.isEmpty() || p.title.lowercase().contains(query) ||
                subjName.contains(query) || p.difficulty.lowercase().contains(query) ||
                p.year.toString().contains(query)
            matchSubj && matchType && matchQuery
        }
    }

    val filteredNotes = remember(uiState.classNotes, selectedSubjectId, uiState.papersFilterType, query) {
        if (uiState.papersFilterType != "NOTES" && uiState.papersFilterType != "ALL") emptyList()
        else uiState.classNotes.filter { n ->
            val matchSubj = selectedSubjectId == "ALL" || n.subjectId == selectedSubjectId
            val subjName = subjectsById[n.subjectId]?.name?.lowercase() ?: ""
            val matchQuery = query.isEmpty() || n.title.lowercase().contains(query) ||
                n.unitLabel.lowercase().contains(query) || subjName.contains(query)
            matchSubj && matchQuery
        }
    }

    Box(contentAlignment = Alignment.TopCenter, modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 840.dp)
                .padding(top = 14.dp)
        ) {
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                Text(
                    text = "Paper & Notes Library",
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Tap WhatsApp or Email on any item to share directly",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(12.dp))

                ClassSegmentedToggle(
                    selectedClass = uiState.selectedClass,
                    onSelectClass = onSelectClass,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(10.dp))

                OutlinedTextField(
                    value = uiState.searchQuery,
                    onValueChange = onUpdateSearch,
                    placeholder = { Text("Search model papers, 2026 PYQs, notes...") },
                    leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                    trailingIcon = {
                        if (uiState.searchQuery.isNotEmpty()) {
                            IconButton(onClick = { onUpdateSearch("") }) {
                                Icon(Icons.Rounded.Close, contentDescription = "Clear search")
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                        unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("library_search_input")
                )
            }

            Spacer(Modifier.height(8.dp))

            // Type Filter Chips
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val typeFilters = listOf(
                    "ALL" to "All",
                    "MODEL" to "Model Papers",
                    "PYQ" to "PYQs (2022–26)",
                    "NOTES" to "Study Notes"
                )
                items(typeFilters) { (key, label) ->
                    FilterChip(
                        selected = uiState.papersFilterType == key,
                        onClick = { onUpdateFilter(key) },
                        label = { Text(label) },
                        modifier = Modifier.testTag("library_filter_$key")
                    )
                }
            }

            // Subject Filter Chips
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    FilterChip(
                        selected = selectedSubjectId == "ALL",
                        onClick = { selectedSubjectId = "ALL" },
                        label = { Text("All Subjects") }
                    )
                }
                items(uiState.classSubjects, key = { it.id }) { subject ->
                    FilterChip(
                        selected = selectedSubjectId == subject.id,
                        onClick = { selectedSubjectId = subject.id },
                        label = { Text(subject.name.replace(" Compulsory", "")) }
                    )
                }
            }

            Spacer(Modifier.height(4.dp))

            LazyColumn(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                if (filteredPapers.isEmpty() && filteredNotes.isEmpty()) {
                    item {
                        EmptyStatePanel(
                            icon = Icons.Rounded.SearchOff,
                            title = "No matching resources",
                            hint = "Try clearing filters or searching another RBSE subject or year."
                        )
                    }
                } else {
                    items(filteredPapers, key = { it.id }) { paper ->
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
                    if (filteredNotes.isNotEmpty() && uiState.papersFilterType != "NOTES") {
                        item {
                            Text(
                                text = "Study Notes (${filteredNotes.size})",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(top = 6.dp)
                            )
                        }
                    }
                    items(filteredNotes, key = { it.id }) { note ->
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
