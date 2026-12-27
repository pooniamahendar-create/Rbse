package com.example.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CloudDone
import androidx.compose.material.icons.rounded.CloudDownload
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.content.SubjectsCatalog
import com.example.data.local.PaperEntity
import com.example.data.local.StudyNoteEntity
import com.example.data.local.SubjectEntity
import com.example.ui.components.PaperCard
import com.example.ui.components.StudyNoteCard
import com.example.ui.components.SyllabusTagPill
import com.example.ui.components.subjectIcon
import com.example.ui.theme.SuccessEmerald

@Composable
fun SubjectDetailScreen(
    subject: SubjectEntity,
    papers: List<PaperEntity>,
    notes: List<StudyNoteEntity>,
    initialTab: Int,
    onBack: () -> Unit,
    onSaveAllOffline: (Boolean) -> Unit,
    onOpenPaper: (String) -> Unit,
    onOpenNote: (String) -> Unit,
    onTogglePaperBookmark: (PaperEntity) -> Unit,
    onTogglePaperOffline: (PaperEntity) -> Unit,
    onWhatsAppPaper: (PaperEntity) -> Unit,
    onEmailPaper: (PaperEntity) -> Unit,
    onMoreSharePaper: (PaperEntity) -> Unit,
    onToggleNoteBookmark: (StudyNoteEntity) -> Unit,
    onToggleNoteOffline: (StudyNoteEntity) -> Unit,
    onWhatsAppNote: (StudyNoteEntity) -> Unit,
    onEmailNote: (StudyNoteEntity) -> Unit,
    onMoreShareNote: (StudyNoteEntity) -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)

    var selectedTab by rememberSaveable(subject.id) { mutableIntStateOf(initialTab) }
    val modelPapers = remember(papers) { papers.filter { it.paperType == "MODEL" } }
    val pyqs = remember(papers) { papers.filter { it.paperType == "PYQ" } }
    val blueprint = remember(subject.blueprintEncoded) { SubjectsCatalog.decodeBlueprint(subject.blueprintEncoded) }
    val allSavedOffline = remember(papers, notes) {
        papers.isNotEmpty() && papers.all { it.isOfflineSaved } && notes.all { it.isOfflineSaved }
    }
    val accent = Color(subject.accentHex)

    Box(contentAlignment = Alignment.TopCenter, modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 840.dp)
        ) {
            // Top bar
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 6.dp)
            ) {
                IconButton(onClick = onBack, modifier = Modifier.testTag("subject_back_button")) {
                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Navigate back")
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = subject.name,
                        style = MaterialTheme.typography.titleLarge,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "Class ${subject.boardClass} • ${subject.hindiName} • Code ${subject.code}",
                        style = MaterialTheme.typography.bodySmall,
                        color = accent,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                SyllabusTagPill(
                    text = subject.marksBadge,
                    containerColor = accent.copy(alpha = 0.14f),
                    contentColor = accent,
                    modifier = Modifier.padding(end = 8.dp)
                )
            }

            // Subject Overview & Save All Offline Banner
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = accent.copy(alpha = 0.08f),
                border = BorderStroke(1.dp, accent.copy(alpha = 0.25f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(14.dp)
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(46.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(accent.copy(alpha = 0.16f))
                    ) {
                        Icon(
                            imageVector = subjectIcon(subject.iconKey),
                            contentDescription = null,
                            tint = accent,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = subject.textbooks,
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "${modelPapers.size} Model • ${pyqs.size} PYQs • ${notes.size} Notes",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Button(
                        onClick = { onSaveAllOffline(!allSavedOffline) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (allSavedOffline) SuccessEmerald else accent,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(10.dp),
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                        modifier = Modifier.testTag("save_all_offline_button")
                    ) {
                        Icon(
                            imageVector = if (allSavedOffline) Icons.Rounded.CloudDone else Icons.Rounded.CloudDownload,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(Modifier.width(4.dp))
                        Text(
                            text = if (allSavedOffline) "Saved" else "Save All",
                            style = MaterialTheme.typography.labelSmall
                        )
                    }
                }
            }

            Spacer(Modifier.height(10.dp))

            val tabs = listOf("Model (${modelPapers.size})", "PYQs (${pyqs.size})", "Notes (${notes.size})", "Blueprint")
            PrimaryTabRow(
                selectedTabIndex = selectedTab,
                containerColor = MaterialTheme.colorScheme.background
            ) {
                tabs.forEachIndexed { idx, label ->
                    Tab(
                        selected = selectedTab == idx,
                        onClick = { selectedTab = idx },
                        text = {
                            Text(
                                text = label,
                                style = MaterialTheme.typography.labelLarge,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    )
                }
            }

            LazyColumn(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                when (selectedTab) {
                    0 -> items(modelPapers, key = { it.id }) { paper ->
                        PaperCard(
                            paper = paper,
                            subject = subject,
                            onOpen = { onOpenPaper(paper.id) },
                            onToggleBookmark = { onTogglePaperBookmark(paper) },
                            onToggleOffline = { onTogglePaperOffline(paper) },
                            onWhatsAppShare = { onWhatsAppPaper(paper) },
                            onEmailShare = { onEmailPaper(paper) },
                            onMoreShare = { onMoreSharePaper(paper) }
                        )
                    }

                    1 -> items(pyqs, key = { it.id }) { paper ->
                        PaperCard(
                            paper = paper,
                            subject = subject,
                            onOpen = { onOpenPaper(paper.id) },
                            onToggleBookmark = { onTogglePaperBookmark(paper) },
                            onToggleOffline = { onTogglePaperOffline(paper) },
                            onWhatsAppShare = { onWhatsAppPaper(paper) },
                            onEmailShare = { onEmailPaper(paper) },
                            onMoreShare = { onMoreSharePaper(paper) }
                        )
                    }

                    2 -> items(notes, key = { it.id }) { note ->
                        StudyNoteCard(
                            note = note,
                            subject = subject,
                            onOpen = { onOpenNote(note.id) },
                            onToggleBookmark = { onToggleNoteBookmark(note) },
                            onToggleOffline = { onToggleNoteOffline(note) },
                            onWhatsAppShare = { onWhatsAppNote(note) },
                            onEmailShare = { onEmailNote(note) },
                            onMoreShare = { onMoreShareNote(note) }
                        )
                    }

                    3 -> {
                        item {
                            Card(
                                shape = RoundedCornerShape(18.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f))
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    SyllabusTagPill(
                                        text = "RBSE 2027 OFFICIAL BLUEPRINT",
                                        containerColor = accent.copy(alpha = 0.14f),
                                        contentColor = accent
                                    )
                                    Spacer(Modifier.height(10.dp))
                                    Text(
                                        text = subject.syllabusSummary,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Spacer(Modifier.height(14.dp))
                                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f))
                                    Spacer(Modifier.height(10.dp))
                                    blueprint.forEachIndexed { idx, row ->
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(vertical = 8.dp)
                                        ) {
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text(
                                                    text = row.name,
                                                    style = MaterialTheme.typography.titleSmall,
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                                Text(
                                                    text = row.detail,
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            }
                                            Spacer(Modifier.width(10.dp))
                                            Surface(
                                                shape = RoundedCornerShape(8.dp),
                                                color = accent.copy(alpha = 0.14f)
                                            ) {
                                                Text(
                                                    text = "${row.marks}M",
                                                    style = MaterialTheme.typography.labelMedium,
                                                    fontWeight = FontWeight.Bold,
                                                    color = accent,
                                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                                )
                                            }
                                        }
                                        if (idx < blueprint.lastIndex) {
                                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.25f))
                                        }
                                    }
                                    Spacer(Modifier.height(8.dp))
                                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f))
                                    Spacer(Modifier.height(10.dp))
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            text = "Total Assessment (${subject.marksBadge})",
                                            style = MaterialTheme.typography.titleSmall,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            modifier = Modifier.weight(1f)
                                        )
                                        Text(
                                            text = "${subject.totalMarks} Marks",
                                            style = MaterialTheme.typography.titleMedium,
                                            color = accent
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
                item { Spacer(Modifier.height(16.dp)) }
            }
        }
    }
}
