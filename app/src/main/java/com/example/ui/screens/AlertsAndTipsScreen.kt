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
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Campaign
import androidx.compose.material.icons.rounded.DoneAll
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.local.ExamAlertEntity
import com.example.ui.MainUiState
import com.example.ui.components.SyllabusTagPill
import com.example.ui.theme.WhatsAppGreen

@Composable
fun AlertsAndTipsScreen(
    uiState: MainUiState,
    onUpdateFilter: (String) -> Unit,
    onOpenAlert: (ExamAlertEntity) -> Unit,
    onMarkAllRead: () -> Unit,
    onToggleBookmark: (ExamAlertEntity) -> Unit,
    onWhatsAppShare: (ExamAlertEntity) -> Unit,
    onEmailShare: (ExamAlertEntity) -> Unit,
    modifier: Modifier = Modifier
) {
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_exam_tips_banner_1798369375559)
    } else null

    val filtered = remember(uiState.allAlerts, uiState.alertsFilterCategory) {
        if (uiState.alertsFilterCategory == "ALL") uiState.allAlerts
        else uiState.allAlerts.filter { it.category == uiState.alertsFilterCategory }
    }

    Box(contentAlignment = Alignment.TopCenter, modifier = modifier.fillMaxSize()) {
        LazyColumn(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 840.dp)
        ) {
            item {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Exam Tips & Alerts",
                            style = MaterialTheme.typography.headlineLarge,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = "RBSE 2027 updates, schedules & scoring hacks",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    if (uiState.unreadAlertsCount > 0) {
                        TextButton(
                            onClick = onMarkAllRead,
                            modifier = Modifier.testTag("mark_all_read_button")
                        ) {
                            Icon(Icons.Rounded.DoneAll, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Mark Read")
                        }
                    }
                }
            }

            // Editorial Study Desk Banner
            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(16f / 7.5f)
                ) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        AsyncImage(
                            model = R.drawable.img_exam_tips_banner_1798369375559,
                            contentDescription = "Focused exam preparation desk illustration",
                            placeholder = previewPainter,
                            error = previewPainter,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.horizontalGradient(
                                        colorStops = arrayOf(
                                            0.0f to Color(0xEC1B3252),
                                            0.62f to Color(0xB81B3252),
                                            1.0f to Color(0x181B3252)
                                        )
                                    )
                                )
                        )
                        Column(
                            verticalArrangement = Arrangement.Center,
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(18.dp)
                        ) {
                            SyllabusTagPill(
                                text = "BOARD STRATEGY 2027",
                                containerColor = Color(0xFFE5B567),
                                contentColor = Color(0xFF1B2430)
                            )
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = "Write sharper.\nScore higher.",
                                style = MaterialTheme.typography.headlineMedium,
                                color = Color(0xFFF8F4EC)
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = "Share any tip to friends in one tap.",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFF8F4EC).copy(alpha = 0.85f)
                            )
                        }
                    }
                }
            }

            // Category Filter Chips
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    val cats = listOf(
                        "ALL" to "All (${uiState.allAlerts.size})",
                        "NOTIFICATION" to "Board Alerts",
                        "EXAM_TIP" to "Exam Tips",
                        "STRATEGY" to "Strategy"
                    )
                    items(cats) { (key, label) ->
                        FilterChip(
                            selected = uiState.alertsFilterCategory == key,
                            onClick = { onUpdateFilter(key) },
                            label = { Text(label) }
                        )
                    }
                }
            }

            items(filtered, key = { it.id }) { alert ->
                ExamAlertCard(
                    alert = alert,
                    onClick = { onOpenAlert(alert) },
                    onToggleBookmark = { onToggleBookmark(alert) },
                    onWhatsAppShare = { onWhatsAppShare(alert) },
                    onEmailShare = { onEmailShare(alert) }
                )
            }

            item { Spacer(Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun ExamAlertCard(
    alert: ExamAlertEntity,
    onClick: () -> Unit,
    onToggleBookmark: () -> Unit,
    onWhatsAppShare: () -> Unit,
    onEmailShare: () -> Unit
) {
    val (catLabel, icon, tint) = when (alert.category) {
        "NOTIFICATION" -> Triple(
            "ALERT",
            Icons.Rounded.Campaign,
            if (alert.isUrgent) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
        )
        "EXAM_TIP" -> Triple("EXAM TIP", Icons.Rounded.Lightbulb, MaterialTheme.colorScheme.tertiary)
        else -> Triple("STRATEGY", Icons.Rounded.Psychology, MaterialTheme.colorScheme.secondary)
    }

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
        border = BorderStroke(
            width = if (!alert.isRead) 1.5.dp else 1.dp,
            color = if (!alert.isRead) tint.copy(alpha = 0.45f)
            else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f)
        ),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("alert_card_${alert.id}")
            .clickable(onClick = onClick)
    ) {
        Column(modifier = Modifier.padding(top = 14.dp, start = 16.dp, end = 12.dp, bottom = 4.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(34.dp)
                        .clip(CircleShape)
                        .background(tint.copy(alpha = 0.14f))
                ) {
                    Icon(icon, contentDescription = null, tint = tint, modifier = Modifier.size(18.dp))
                }
                Spacer(Modifier.width(10.dp))
                SyllabusTagPill(
                    text = catLabel,
                    containerColor = tint.copy(alpha = 0.13f),
                    contentColor = tint
                )
                Spacer(Modifier.width(6.dp))
                if (alert.targetClass != 0) {
                    SyllabusTagPill(
                        text = "Class ${alert.targetClass}",
                        containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Spacer(Modifier.weight(1f))
                if (!alert.isRead) {
                    Box(
                        modifier = Modifier
                            .size(9.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.secondary)
                    )
                }
            }

            Spacer(Modifier.height(10.dp))
            Text(
                text = alert.title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = alert.summary,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(Modifier.height(8.dp))
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.35f))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = alert.dateLabel,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.weight(1f))
                IconButton(onClick = onWhatsAppShare) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(30.dp)
                            .clip(CircleShape)
                            .background(WhatsAppGreen.copy(alpha = 0.14f))
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_whatsapp),
                            contentDescription = "Share tip on WhatsApp",
                            tint = WhatsAppGreen,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
                IconButton(onClick = onEmailShare) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(30.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.12f))
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Email,
                            contentDescription = "Share tip via Email",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(17.dp)
                        )
                    }
                }
                IconButton(onClick = onToggleBookmark) {
                    Icon(
                        imageVector = if (alert.isBookmarked) Icons.Rounded.Bookmark else Icons.Outlined.BookmarkBorder,
                        contentDescription = "Bookmark tip",
                        tint = if (alert.isBookmarked) MaterialTheme.colorScheme.secondary
                        else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(21.dp)
                    )
                }
            }
        }
    }
}
