package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Campaign
import androidx.compose.material.icons.outlined.CloudDownload
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.LibraryBooks
import androidx.compose.material.icons.rounded.Campaign
import androidx.compose.material.icons.rounded.CloudDone
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.LibraryBooks
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.RbseRepository
import com.example.data.local.AppDatabase
import com.example.data.local.ExamAlertEntity
import com.example.data.local.PaperEntity
import com.example.data.local.StudyNoteEntity
import com.example.data.local.SubjectEntity
import com.example.data.local.UserPreferences
import com.example.ui.AppScreen
import com.example.ui.MainUiState
import com.example.ui.MainViewModel
import com.example.ui.RootTab
import com.example.ui.SharePayload
import com.example.ui.components.AlertDetailBottomSheet
import com.example.ui.components.DirectShareBottomSheet
import com.example.ui.components.SettingsBottomSheet
import com.example.ui.screens.AlertsAndTipsScreen
import com.example.ui.screens.BookmarksScreen
import com.example.ui.screens.HomeDashboardScreen
import com.example.ui.screens.NoteReaderScreen
import com.example.ui.screens.OfflineVaultScreen
import com.example.ui.screens.PaperReaderScreen
import com.example.ui.screens.PapersLibraryScreen
import com.example.ui.screens.SubjectDetailScreen
import com.example.ui.theme.RbseScholarTheme
import com.example.util.ShareHelper
import com.example.util.ShareOutcome
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val db = AppDatabase.getInstance(applicationContext)
        val repository = RbseRepository(db.rbseDao())
        val preferences = UserPreferences(applicationContext)

        setContent {
            val vm: MainViewModel = viewModel(factory = MainViewModel.Factory(repository, preferences))
            val uiState by vm.uiState.collectAsStateWithLifecycle()

            RbseScholarTheme(themeMode = uiState.themeMode) {
                RbseScholarApp(uiState = uiState, viewModel = vm)
            }
        }
    }
}

private data class NavTabItem(
    val tab: RootTab,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

private val rootNavItems = listOf(
    NavTabItem(RootTab.HOME, "Home", Icons.Rounded.Home, Icons.Outlined.Home),
    NavTabItem(RootTab.PAPERS, "Papers", Icons.Rounded.LibraryBooks, Icons.Outlined.LibraryBooks),
    NavTabItem(RootTab.ALERTS, "Alerts", Icons.Rounded.Campaign, Icons.Outlined.Campaign),
    NavTabItem(RootTab.OFFLINE, "Offline", Icons.Rounded.CloudDone, Icons.Outlined.CloudDownload)
)

@Composable
private fun RbseScholarApp(
    uiState: MainUiState,
    viewModel: MainViewModel
) {
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    fun notify(msg: String) {
        scope.launch {
            snackbarHostState.currentSnackbarData?.dismiss()
            snackbarHostState.showSnackbar(msg)
        }
    }

    // Single-tap direct share helpers
    fun quickWhatsAppPaper(paper: PaperEntity, subject: SubjectEntity?, includeKey: Boolean = true) {
        val detail = viewModel.getPaperDetail(paper)
        val text = ShareHelper.formatPaperText(subject, paper, detail, includeKey)
        val title = "RBSE Class ${paper.boardClass} ${subject?.name ?: ""} - ${paper.title}"
        val outcome = ShareHelper.shareToWhatsApp(context, title, text)
        if (outcome == ShareOutcome.FALLBACK_CHOOSER) {
            notify("WhatsApp not found — opening share menu")
        }
    }

    fun quickEmailPaper(paper: PaperEntity, subject: SubjectEntity?, includeKey: Boolean = true) {
        val detail = viewModel.getPaperDetail(paper)
        val text = ShareHelper.formatPaperText(subject, paper, detail, includeKey)
        val title = "RBSE Class ${paper.boardClass} ${subject?.name ?: ""} - ${paper.title}"
        val outcome = ShareHelper.shareViaEmail(context, title, text)
        if (outcome == ShareOutcome.FALLBACK_CHOOSER) {
            notify("No email app found — opening share menu")
        }
    }

    fun openShareSheetPaper(paper: PaperEntity, subject: SubjectEntity?) {
        val detail = viewModel.getPaperDetail(paper)
        val title = "RBSE Class ${paper.boardClass} ${subject?.name ?: ""} • ${paper.title}"
        viewModel.showShareSheet(
            SharePayload(
                title = title,
                subjectLine = title,
                bodyWithKey = ShareHelper.formatPaperText(subject, paper, detail, true),
                bodyWithoutKey = ShareHelper.formatPaperText(subject, paper, detail, false),
                supportsAnswerKeyToggle = true
            )
        )
    }

    fun quickWhatsAppNote(note: StudyNoteEntity, subject: SubjectEntity?) {
        val text = ShareHelper.formatNoteText(subject, note)
        val title = "RBSE Class ${note.boardClass} Note: ${note.title}"
        if (ShareHelper.shareToWhatsApp(context, title, text) == ShareOutcome.FALLBACK_CHOOSER) {
            notify("WhatsApp not found — opening share menu")
        }
    }

    fun quickEmailNote(note: StudyNoteEntity, subject: SubjectEntity?) {
        val text = ShareHelper.formatNoteText(subject, note)
        val title = "RBSE Class ${note.boardClass} Note: ${note.title}"
        if (ShareHelper.shareViaEmail(context, title, text) == ShareOutcome.FALLBACK_CHOOSER) {
            notify("No email app found — opening share menu")
        }
    }

    fun openShareSheetNote(note: StudyNoteEntity, subject: SubjectEntity?) {
        val title = "RBSE Class ${note.boardClass} ${subject?.name ?: ""} • ${note.title}"
        viewModel.showShareSheet(
            SharePayload(
                title = title,
                subjectLine = title,
                bodyWithKey = ShareHelper.formatNoteText(subject, note),
                supportsAnswerKeyToggle = false
            )
        )
    }

    fun quickWhatsAppAlert(alert: ExamAlertEntity) {
        val text = ShareHelper.formatAlertText(alert)
        if (ShareHelper.shareToWhatsApp(context, alert.title, text) == ShareOutcome.FALLBACK_CHOOSER) {
            notify("WhatsApp not found — opening share menu")
        }
    }

    fun quickEmailAlert(alert: ExamAlertEntity) {
        val text = ShareHelper.formatAlertText(alert)
        if (ShareHelper.shareViaEmail(context, alert.title, text) == ShareOutcome.FALLBACK_CHOOSER) {
            notify("No email app found — opening share menu")
        }
    }

    val isRootScreen = uiState.currentScreen is AppScreen.Root

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 600.dp

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            containerColor = MaterialTheme.colorScheme.background,
            snackbarHost = { SnackbarHost(snackbarHostState) },
            bottomBar = {
                if (isRootScreen && !useRail) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                        tonalElevation = 2.dp
                    ) {
                        rootNavItems.forEach { item ->
                            val selected = uiState.activeTab == item.tab
                            NavigationBarItem(
                                selected = selected,
                                onClick = { viewModel.selectTab(item.tab) },
                                icon = {
                                    if (item.tab == RootTab.ALERTS && uiState.unreadAlertsCount > 0) {
                                        BadgedBox(badge = { Badge { Text("${uiState.unreadAlertsCount}") } }) {
                                            Icon(
                                                imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                                contentDescription = item.label
                                            )
                                        }
                                    } else {
                                        Icon(
                                            imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                            contentDescription = item.label
                                        )
                                    }
                                },
                                label = { Text(item.label) },
                                modifier = Modifier.testTag("nav_${item.tab.name.lowercase()}")
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (isRootScreen && useRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                        modifier = Modifier
                            .statusBarsPadding()
                            .navigationBarsPadding()
                    ) {
                        rootNavItems.forEach { item ->
                            val selected = uiState.activeTab == item.tab
                            NavigationRailItem(
                                selected = selected,
                                onClick = { viewModel.selectTab(item.tab) },
                                icon = {
                                    if (item.tab == RootTab.ALERTS && uiState.unreadAlertsCount > 0) {
                                        BadgedBox(badge = { Badge { Text("${uiState.unreadAlertsCount}") } }) {
                                            Icon(
                                                imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                                contentDescription = item.label
                                            )
                                        }
                                    } else {
                                        Icon(
                                            imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                            contentDescription = item.label
                                        )
                                    }
                                },
                                label = { Text(item.label) }
                            )
                        }
                    }
                }

                Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                    if (uiState.isLoading) {
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                            CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                        }
                    } else {
                        AnimatedContent(
                            targetState = uiState.currentScreen,
                            transitionSpec = {
                                fadeIn(animationSpec = tween(180)) togetherWith fadeOut(animationSpec = tween(140))
                            },
                            label = "screen_transition"
                        ) { screen ->
                            when (screen) {
                                is AppScreen.Root -> when (screen.tab) {
                                    RootTab.HOME -> HomeDashboardScreen(
                                        uiState = uiState,
                                        onSelectClass = viewModel::selectClass,
                                        onOpenSubject = { viewModel.openSubject(it) },
                                        onOpenPaper = viewModel::openPaper,
                                        onOpenBookmarks = viewModel::openBookmarks,
                                        onOpenAlertsTab = { viewModel.selectTab(RootTab.ALERTS) },
                                        onOpenOfflineTab = { viewModel.selectTab(RootTab.OFFLINE) },
                                        onOpenSettings = { viewModel.setSettingsSheetVisible(true) },
                                        onOpenAlertDetail = viewModel::openAlertDetail,
                                        onQuickWhatsAppAlert = ::quickWhatsAppAlert,
                                        onQuickEmailAlert = ::quickEmailAlert
                                    )

                                    RootTab.PAPERS -> PapersLibraryScreen(
                                        uiState = uiState,
                                        onSelectClass = viewModel::selectClass,
                                        onUpdateSearch = viewModel::updateSearchQuery,
                                        onUpdateFilter = viewModel::updatePapersFilter,
                                        onOpenPaper = viewModel::openPaper,
                                        onOpenNote = viewModel::openNote,
                                        onTogglePaperBookmark = viewModel::togglePaperBookmark,
                                        onTogglePaperOffline = {
                                            viewModel.togglePaperOffline(it)
                                            notify(if (!it.isOfflineSaved) "Saved for offline reading" else "Removed from offline vault")
                                        },
                                        onWhatsAppPaper = { p, s -> quickWhatsAppPaper(p, s, true) },
                                        onEmailPaper = { p, s -> quickEmailPaper(p, s, true) },
                                        onMoreSharePaper = ::openShareSheetPaper,
                                        onToggleNoteBookmark = viewModel::toggleNoteBookmark,
                                        onToggleNoteOffline = {
                                            viewModel.toggleNoteOffline(it)
                                            notify(if (!it.isOfflineSaved) "Note saved offline" else "Removed from offline vault")
                                        },
                                        onWhatsAppNote = ::quickWhatsAppNote,
                                        onEmailNote = ::quickEmailNote,
                                        onMoreShareNote = ::openShareSheetNote
                                    )

                                    RootTab.ALERTS -> AlertsAndTipsScreen(
                                        uiState = uiState,
                                        onUpdateFilter = viewModel::updateAlertsFilter,
                                        onOpenAlert = viewModel::openAlertDetail,
                                        onMarkAllRead = {
                                            viewModel.markAllAlertsRead()
                                            notify("All updates marked as read")
                                        },
                                        onToggleBookmark = viewModel::toggleAlertBookmark,
                                        onWhatsAppShare = ::quickWhatsAppAlert,
                                        onEmailShare = ::quickEmailAlert
                                    )

                                    RootTab.OFFLINE -> OfflineVaultScreen(
                                        uiState = uiState,
                                        onOpenPaper = viewModel::openPaper,
                                        onOpenNote = viewModel::openNote,
                                        onTogglePaperBookmark = viewModel::togglePaperBookmark,
                                        onTogglePaperOffline = {
                                            viewModel.togglePaperOffline(it)
                                            notify("Removed from offline vault")
                                        },
                                        onWhatsAppPaper = { p, s -> quickWhatsAppPaper(p, s, true) },
                                        onEmailPaper = { p, s -> quickEmailPaper(p, s, true) },
                                        onMoreSharePaper = ::openShareSheetPaper,
                                        onToggleNoteBookmark = viewModel::toggleNoteBookmark,
                                        onToggleNoteOffline = {
                                            viewModel.toggleNoteOffline(it)
                                            notify("Removed from offline vault")
                                        },
                                        onWhatsAppNote = ::quickWhatsAppNote,
                                        onEmailNote = ::quickEmailNote,
                                        onMoreShareNote = ::openShareSheetNote
                                    )
                                }

                                is AppScreen.SubjectDetail -> {
                                    val subject = uiState.allSubjects.find { it.id == screen.subjectId }
                                    if (subject != null) {
                                        SubjectDetailScreen(
                                            subject = subject,
                                            papers = uiState.allPapers.filter { it.subjectId == subject.id },
                                            notes = uiState.allNotes.filter { it.subjectId == subject.id },
                                            initialTab = screen.initialTab,
                                            onBack = { viewModel.popBack() },
                                            onSaveAllOffline = { save ->
                                                viewModel.saveAllSubjectOffline(subject.id, save)
                                                notify(if (save) "All ${subject.name} resources saved offline" else "Cleared offline copies")
                                            },
                                            onOpenPaper = viewModel::openPaper,
                                            onOpenNote = viewModel::openNote,
                                            onTogglePaperBookmark = viewModel::togglePaperBookmark,
                                            onTogglePaperOffline = {
                                                viewModel.togglePaperOffline(it)
                                                notify(if (!it.isOfflineSaved) "Saved for offline reading" else "Removed from offline vault")
                                            },
                                            onWhatsAppPaper = { p -> quickWhatsAppPaper(p, subject, true) },
                                            onEmailPaper = { p -> quickEmailPaper(p, subject, true) },
                                            onMoreSharePaper = { p -> openShareSheetPaper(p, subject) },
                                            onToggleNoteBookmark = viewModel::toggleNoteBookmark,
                                            onToggleNoteOffline = {
                                                viewModel.toggleNoteOffline(it)
                                                notify(if (!it.isOfflineSaved) "Note saved offline" else "Removed from offline vault")
                                            },
                                            onWhatsAppNote = { n -> quickWhatsAppNote(n, subject) },
                                            onEmailNote = { n -> quickEmailNote(n, subject) },
                                            onMoreShareNote = { n -> openShareSheetNote(n, subject) }
                                        )
                                    }
                                }

                                is AppScreen.PaperReader -> {
                                    val paper = uiState.allPapers.find { it.id == screen.paperId }
                                    if (paper != null) {
                                        val subject = uiState.allSubjects.find { it.id == paper.subjectId }
                                        val detail = remember(paper.id) { viewModel.getPaperDetail(paper) }
                                        PaperReaderScreen(
                                            paper = paper,
                                            subject = subject,
                                            detail = detail,
                                            onBack = { viewModel.popBack() },
                                            onToggleBookmark = { viewModel.togglePaperBookmark(paper) },
                                            onToggleOffline = {
                                                viewModel.togglePaperOffline(paper)
                                                notify(if (!paper.isOfflineSaved) "Saved for offline reading" else "Removed from offline vault")
                                            },
                                            onToggleCompleted = {
                                                viewModel.togglePaperCompleted(paper)
                                                notify(if (!paper.isCompleted) "Marked as practiced" else "Unmarked")
                                            },
                                            onWhatsAppShare = { includeKey -> quickWhatsAppPaper(paper, subject, includeKey) },
                                            onEmailShare = { includeKey -> quickEmailPaper(paper, subject, includeKey) },
                                            onMoreShare = { openShareSheetPaper(paper, subject) }
                                        )
                                    }
                                }

                                is AppScreen.NoteReader -> {
                                    val note = uiState.allNotes.find { it.id == screen.noteId }
                                    if (note != null) {
                                        val subject = uiState.allSubjects.find { it.id == note.subjectId }
                                        NoteReaderScreen(
                                            note = note,
                                            subject = subject,
                                            onBack = { viewModel.popBack() },
                                            onToggleBookmark = { viewModel.toggleNoteBookmark(note) },
                                            onToggleOffline = {
                                                viewModel.toggleNoteOffline(note)
                                                notify(if (!note.isOfflineSaved) "Note saved offline" else "Removed from offline vault")
                                            },
                                            onWhatsAppShare = { quickWhatsAppNote(note, subject) },
                                            onEmailShare = { quickEmailNote(note, subject) },
                                            onMoreShare = { openShareSheetNote(note, subject) }
                                        )
                                    }
                                }

                                AppScreen.Bookmarks -> BookmarksScreen(
                                    uiState = uiState,
                                    onBack = { viewModel.popBack() },
                                    onOpenPaper = viewModel::openPaper,
                                    onOpenNote = viewModel::openNote,
                                    onTogglePaperBookmark = viewModel::togglePaperBookmark,
                                    onTogglePaperOffline = viewModel::togglePaperOffline,
                                    onWhatsAppPaper = { p, s -> quickWhatsAppPaper(p, s, true) },
                                    onEmailPaper = { p, s -> quickEmailPaper(p, s, true) },
                                    onMoreSharePaper = ::openShareSheetPaper,
                                    onToggleNoteBookmark = viewModel::toggleNoteBookmark,
                                    onToggleNoteOffline = viewModel::toggleNoteOffline,
                                    onWhatsAppNote = ::quickWhatsAppNote,
                                    onEmailNote = ::quickEmailNote,
                                    onMoreShareNote = ::openShareSheetNote
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    // Bottom Sheets
    uiState.activeSharePayload?.let { payload ->
        DirectShareBottomSheet(
            payload = payload,
            onDismiss = viewModel::dismissShareSheet,
            onFeedback = ::notify
        )
    }

    uiState.activeAlertDetail?.let { alert ->
        AlertDetailBottomSheet(
            alert = alert,
            onToggleBookmark = { viewModel.toggleAlertBookmark(alert) },
            onWhatsAppShare = { quickWhatsAppAlert(alert) },
            onEmailShare = { quickEmailAlert(alert) },
            onDismiss = viewModel::dismissAlertDetail
        )
    }

    if (uiState.showSettingsSheet) {
        SettingsBottomSheet(
            currentThemeMode = uiState.themeMode,
            onSelectTheme = viewModel::setThemeMode,
            onOpenBookmarks = viewModel::openBookmarks,
            onDismiss = { viewModel.setSettingsSheetVisible(false) }
        )
    }
}
