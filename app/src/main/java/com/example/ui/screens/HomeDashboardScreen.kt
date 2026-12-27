package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Campaign
import androidx.compose.material.icons.rounded.CloudDone
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.OfflinePin
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.local.ExamAlertEntity
import com.example.data.local.PaperEntity
import com.example.data.local.SubjectEntity
import com.example.ui.MainUiState
import com.example.ui.components.ClassSegmentedToggle
import com.example.ui.components.SectionHeaderRow
import com.example.ui.components.SyllabusTagPill
import com.example.ui.components.subjectIcon
import com.example.ui.theme.ThemeMode
import com.example.ui.theme.WhatsAppGreen

@Composable
fun HomeDashboardScreen(
    uiState: MainUiState,
    onSelectClass: (Int) -> Unit,
    onOpenSubject: (String) -> Unit,
    onOpenPaper: (String) -> Unit,
    onOpenBookmarks: () -> Unit,
    onOpenAlertsTab: () -> Unit,
    onOpenOfflineTab: () -> Unit,
    onOpenSettings: () -> Unit,
    onOpenAlertDetail: (ExamAlertEntity) -> Unit,
    onQuickWhatsAppAlert: (ExamAlertEntity) -> Unit,
    onQuickEmailAlert: (ExamAlertEntity) -> Unit,
    modifier: Modifier = Modifier
) {
    val subjects = uiState.classSubjects
    val pinnedAlert = uiState.allAlerts.firstOrNull { it.isUrgent && (it.targetClass == 0 || it.targetClass == uiState.selectedClass) }
        ?: uiState.allAlerts.firstOrNull()
    val modelCount = uiState.classPapers.count { it.paperType == "MODEL" }
    val pyqCount = uiState.classPapers.count { it.paperType == "PYQ" }
    val isDark = uiState.themeMode == ThemeMode.DARK

    Box(
        contentAlignment = Alignment.TopCenter,
        modifier = modifier.fillMaxSize()
    ) {
        LazyColumn(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 840.dp)
                .testTag("home_dashboard_list")
        ) {
            // Top Brand Header
            item {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "RBSE Scholar",
                            style = MaterialTheme.typography.displayMedium,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = "Rajasthan Board • Syllabus 2027",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(
                        onClick = onOpenBookmarks,
                        modifier = Modifier.testTag("home_bookmarks_button")
                    ) {
                        Icon(
                            imageVector = if (uiState.totalBookmarksCount > 0) Icons.Rounded.Bookmark
                            else Icons.Outlined.BookmarkBorder,
                            contentDescription = "Saved bookmarks",
                            tint = if (uiState.totalBookmarksCount > 0) MaterialTheme.colorScheme.secondary
                            else MaterialTheme.colorScheme.onSurface
                        )
                    }
                    IconButton(
                        onClick = onOpenSettings,
                        modifier = Modifier.testTag("home_theme_button")
                    ) {
                        Icon(
                            imageVector = if (isDark) Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
                            contentDescription = "Appearance settings",
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            // Editorial Hero Banner with generated Rajasthani architectural illustration
            item {
                HeroBannerCard(
                    selectedClass = uiState.selectedClass,
                    completed = uiState.completedCountForClass,
                    total = uiState.totalPapersForClass,
                    onStartClick = {
                        val firstPaper = uiState.recentPapers.firstOrNull { it.boardClass == uiState.selectedClass }
                            ?: uiState.classPapers.firstOrNull()
                        firstPaper?.let { onOpenPaper(it.id) }
                    }
                )
            }

            // Class 10 / Class 12 Segmented Toggle
            item {
                ClassSegmentedToggle(
                    selectedClass = uiState.selectedClass,
                    onSelectClass = onSelectClass,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            // Snapshot Metrics Row
            item {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    MetricStatCard(
                        value = "$modelCount",
                        label = "Model Papers",
                        icon = Icons.Rounded.MenuBook,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.weight(1f)
                    )
                    MetricStatCard(
                        value = "$pyqCount",
                        label = "PYQ Sets",
                        icon = Icons.Rounded.OfflinePin,
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.weight(1f)
                    )
                    MetricStatCard(
                        value = "${uiState.offlinePapers.size + uiState.offlineNotes.size}",
                        label = "Offline Ready",
                        icon = Icons.Rounded.CloudDone,
                        tint = MaterialTheme.colorScheme.tertiary,
                        onClick = onOpenOfflineTab,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Recent Continue Studying Shortcut
            val recent = uiState.recentPapers.firstOrNull()
            if (recent != null) {
                item {
                    val subject = uiState.allSubjects.find { it.id == recent.subjectId }
                    ContinueStudyingCard(
                        paper = recent,
                        subject = subject,
                        onClick = { onOpenPaper(recent.id) }
                    )
                }
            }

            // Subjects Header
            item {
                SectionHeaderRow(
                    title = if (uiState.selectedClass == 10) "Class 10 Subjects" else "Class 12 Core Subjects",
                    subtitle = if (uiState.selectedClass == 10) "All 6 board papers • 10+ model sets each"
                    else "Hindi Comp, English Comp, Geography, History & Hindi Lit"
                )
            }

            // Subject Cards (paired cleanly in 2-column rows on all widths)
            val rows = subjects.chunked(2)
            items(rows) { rowItems ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    rowItems.forEach { subject ->
                        val subjPapers = uiState.allPapers.filter { it.subjectId == subject.id }
                        val doneCount = subjPapers.count { it.isCompleted }
                        val savedCount = subjPapers.count { it.isOfflineSaved }
                        SubjectDashboardCard(
                            subject = subject,
                            modelPapersCount = subjPapers.count { it.paperType == "MODEL" },
                            pyqCount = subjPapers.count { it.paperType == "PYQ" },
                            completedCount = doneCount,
                            totalPapers = subjPapers.size,
                            offlineCount = savedCount,
                            onClick = { onOpenSubject(subject.id) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                    if (rowItems.size == 1) {
                        Spacer(Modifier.weight(1f))
                    }
                }
            }

            // Pinned RBSE 2027 Notification & Quick Share
            if (pinnedAlert != null) {
                item {
                    Spacer(Modifier.height(4.dp))
                    SectionHeaderRow(
                        title = "Board Alerts & Exam Tips",
                        subtitle = "${uiState.unreadAlertsCount} unread updates for 2027 exams",
                        actionText = "View All",
                        onActionClick = onOpenAlertsTab
                    )
                    Spacer(Modifier.height(8.dp))
                    PinnedAlertPreviewCard(
                        alert = pinnedAlert,
                        onOpen = { onOpenAlertDetail(pinnedAlert) },
                        onWhatsAppShare = { onQuickWhatsAppAlert(pinnedAlert) },
                        onEmailShare = { onQuickEmailAlert(pinnedAlert) }
                    )
                }
            }

            item { Spacer(Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun HeroBannerCard(
    selectedClass: Int,
    completed: Int,
    total: Int,
    onStartClick: () -> Unit
) {
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_dashboard_hero_1798369374540)
    } else null

    Card(
        shape = RoundedCornerShape(22.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(16f / 8.8f)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            AsyncImage(
                model = R.drawable.img_dashboard_hero_1798369374540,
                contentDescription = "Rajasthani scholarly architecture hero banner",
                placeholder = previewPainter,
                error = previewPainter,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            // Soft directional scrim ensuring high contrast text overlay on left side
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.horizontalGradient(
                            colorStops = arrayOf(
                                0.0f to Color(0xF01B3252),
                                0.56f to Color(0xCC1B3252),
                                1.0f to Color(0x181B3252)
                            )
                        )
                    )
            )
            Column(
                verticalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(18.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    SyllabusTagPill(
                        text = "SYLLABUS 2027",
                        containerColor = Color(0xFFE5B567),
                        contentColor = Color(0xFF1B2430)
                    )
                    Text(
                        text = "BSER Ajmer",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFFF8F4EC).copy(alpha = 0.85f)
                    )
                }

                Column(modifier = Modifier.fillMaxWidth(0.72f)) {
                    Text(
                        text = "Class $selectedClass Exam Prep",
                        style = MaterialTheme.typography.headlineMedium,
                        color = Color(0xFFF8F4EC)
                    )
                    Spacer(Modifier.height(3.dp))
                    Text(
                        text = "10 solved model papers per subject, PYQs & offline notes.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFF8F4EC).copy(alpha = 0.88f),
                        maxLines = 2
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        color = Color(0xFFB44C27),
                        contentColor = Color.White,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .testTag("hero_practice_button")
                            .clickable(onClick = onStartClick)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.PlayArrow,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text(
                                text = "Practice Now",
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                    }
                    Spacer(Modifier.width(12.dp))
                    Text(
                        text = "$completed/$total done",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color(0xFFFCE4B4)
                    )
                }
            }
        }
    }
}

@Composable
private fun MetricStatCard(
    value: String,
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    tint: Color,
    onClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f)),
        modifier = modifier
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = tint,
                modifier = Modifier.size(18.dp)
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun ContinueStudyingCard(
    paper: PaperEntity,
    subject: SubjectEntity?,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(38.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary)
            ) {
                Icon(
                    imageVector = Icons.Rounded.PlayArrow,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "CONTINUE STUDYING",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "${subject?.name ?: "RBSE"} • ${paper.title}",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                contentDescription = "Open paper",
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
private fun SubjectDashboardCard(
    subject: SubjectEntity,
    modelPapersCount: Int,
    pyqCount: Int,
    completedCount: Int,
    totalPapers: Int,
    offlineCount: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val accent = Color(subject.accentHex)
    val progress = if (totalPapers > 0) completedCount.toFloat() / totalPapers else 0f

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = modifier
            .testTag("subject_card_${subject.id}")
            .clickable(onClick = onClick)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(accent.copy(alpha = 0.14f))
                ) {
                    Icon(
                        imageVector = subjectIcon(subject.iconKey),
                        contentDescription = subject.name,
                        tint = accent,
                        modifier = Modifier.size(22.dp)
                    )
                }
                Spacer(Modifier.weight(1f))
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerHigh
                ) {
                    Text(
                        text = subject.marksBadge,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }

            Spacer(Modifier.height(10.dp))
            Text(
                text = subject.name,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = subject.hindiName,
                style = MaterialTheme.typography.bodySmall,
                color = accent,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(Modifier.height(8.dp))
            Text(
                text = "$modelPapersCount Model • $pyqCount PYQ • $offlineCount Offline",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = { progress },
                color = accent,
                trackColor = accent.copy(alpha = 0.15f),
                strokeCap = StrokeCap.Round,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(5.dp)
            )
        }
    }
}

@Composable
private fun PinnedAlertPreviewCard(
    alert: ExamAlertEntity,
    onOpen: () -> Unit,
    onWhatsAppShare: () -> Unit,
    onEmailShare: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f)),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.3f)),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onOpen)
    ) {
        Column(modifier = Modifier.padding(start = 16.dp, end = 8.dp, top = 14.dp, bottom = 6.dp)) {
            Row(verticalAlignment = Alignment.Top) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.secondary)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Campaign,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSecondary,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Spacer(Modifier.width(12.dp))
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 8.dp)
                ) {
                    SyllabusTagPill(
                        text = alert.dateLabel,
                        containerColor = MaterialTheme.colorScheme.secondary.copy(alpha = 0.15f),
                        contentColor = MaterialTheme.colorScheme.secondary
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = alert.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = alert.summary,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.End,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Share:",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                IconButton(onClick = onWhatsAppShare) {
                    Icon(
                        painter = painterResource(R.drawable.ic_whatsapp),
                        contentDescription = "Share alert on WhatsApp",
                        tint = WhatsAppGreen,
                        modifier = Modifier.size(19.dp)
                    )
                }
                IconButton(onClick = onEmailShare) {
                    Icon(
                        imageVector = Icons.Outlined.Email,
                        contentDescription = "Share alert via Email",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(19.dp)
                    )
                }
            }
        }
    }
}
