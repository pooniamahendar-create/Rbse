package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.RbseRepository
import com.example.data.local.ExamAlertEntity
import com.example.data.local.PaperDetailContent
import com.example.data.local.PaperEntity
import com.example.data.local.StudyNoteEntity
import com.example.data.local.SubjectEntity
import com.example.data.local.UserPreferences
import com.example.ui.theme.ThemeMode
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class RootTab(val label: String) {
    HOME("Home"),
    PAPERS("Papers"),
    ALERTS("Alerts"),
    OFFLINE("Offline")
}

sealed class AppScreen {
    data class Root(val tab: RootTab = RootTab.HOME) : AppScreen()
    data class SubjectDetail(val subjectId: String, val initialTab: Int = 0) : AppScreen()
    data class PaperReader(val paperId: String) : AppScreen()
    data class NoteReader(val noteId: String) : AppScreen()
    data object Bookmarks : AppScreen()
}

data class SharePayload(
    val title: String,
    val subjectLine: String,
    val bodyWithKey: String,
    val bodyWithoutKey: String? = null,
    val supportsAnswerKeyToggle: Boolean = false
)

data class MainUiState(
    val isLoading: Boolean = true,
    val selectedClass: Int = 10,
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val allSubjects: List<SubjectEntity> = emptyList(),
    val allPapers: List<PaperEntity> = emptyList(),
    val allNotes: List<StudyNoteEntity> = emptyList(),
    val allAlerts: List<ExamAlertEntity> = emptyList(),
    val recentPapers: List<PaperEntity> = emptyList(),
    val offlinePapers: List<PaperEntity> = emptyList(),
    val offlineNotes: List<StudyNoteEntity> = emptyList(),
    val bookmarkedPapers: List<PaperEntity> = emptyList(),
    val bookmarkedNotes: List<StudyNoteEntity> = emptyList(),
    val activeTab: RootTab = RootTab.HOME,
    val backStack: List<AppScreen> = listOf(AppScreen.Root(RootTab.HOME)),
    val searchQuery: String = "",
    val papersFilterType: String = "ALL", // ALL, MODEL, PYQ
    val alertsFilterCategory: String = "ALL", // ALL, NOTIFICATION, EXAM_TIP, STRATEGY
    val activeSharePayload: SharePayload? = null,
    val activeAlertDetail: ExamAlertEntity? = null,
    val showSettingsSheet: Boolean = false
) {
    val currentScreen: AppScreen get() = backStack.lastOrNull() ?: AppScreen.Root(activeTab)
    val classSubjects: List<SubjectEntity> get() = allSubjects.filter { it.boardClass == selectedClass }
    val classPapers: List<PaperEntity> get() = allPapers.filter { it.boardClass == selectedClass }
    val classNotes: List<StudyNoteEntity> get() = allNotes.filter { it.boardClass == selectedClass }
    val unreadAlertsCount: Int get() = allAlerts.count { !it.isRead }
    val totalOfflineSizeMb: Float
        get() {
            val kb = offlinePapers.sumOf { it.sizeKb } + offlineNotes.sumOf { it.sizeKb }
            return kb / 1024f
        }
    val completedCountForClass: Int get() = classPapers.count { it.isCompleted }
    val totalPapersForClass: Int get() = classPapers.size
    val totalBookmarksCount: Int get() = bookmarkedPapers.size + bookmarkedNotes.size + allAlerts.count { it.isBookmarked }
}

private data class DataBundle(
    val subjects: List<SubjectEntity>,
    val papers: List<PaperEntity>,
    val notes: List<StudyNoteEntity>,
    val alerts: List<ExamAlertEntity>
)

private data class SavedBundle(
    val offlinePapers: List<PaperEntity>,
    val offlineNotes: List<StudyNoteEntity>,
    val bookmarkedPapers: List<PaperEntity>,
    val bookmarkedNotes: List<StudyNoteEntity>,
    val recentPapers: List<PaperEntity>
)

private data class NavState(
    val backStack: List<AppScreen> = listOf(AppScreen.Root(RootTab.HOME)),
    val activeTab: RootTab = RootTab.HOME,
    val searchQuery: String = "",
    val papersFilterType: String = "ALL",
    val alertsFilterCategory: String = "ALL",
    val activeSharePayload: SharePayload? = null,
    val activeAlertDetail: ExamAlertEntity? = null,
    val showSettingsSheet: Boolean = false
)

class MainViewModel(
    private val repository: RbseRepository,
    private val preferences: UserPreferences
) : ViewModel() {

    private val navState = MutableStateFlow(NavState())

    private val dataFlow = combine(
        repository.allSubjects,
        repository.allPapers,
        repository.allNotes,
        repository.allAlerts
    ) { subjects, papers, notes, alerts -> DataBundle(subjects, papers, notes, alerts) }

    private val savedFlow = combine(
        repository.offlinePapers,
        repository.offlineNotes,
        repository.bookmarkedPapers,
        repository.bookmarkedNotes,
        repository.recentPapers
    ) { op, on, bp, bn, rec -> SavedBundle(op, on, bp, bn, rec) }

    val uiState: StateFlow<MainUiState> = combine(
        dataFlow,
        savedFlow,
        preferences.selectedClassFlow,
        preferences.themeModeFlow,
        navState
    ) { data, saved, selectedClass, themeMode, nav ->
        MainUiState(
            isLoading = data.subjects.isEmpty(),
            selectedClass = selectedClass,
            themeMode = themeMode,
            allSubjects = data.subjects,
            allPapers = data.papers,
            allNotes = data.notes,
            allAlerts = data.alerts,
            recentPapers = saved.recentPapers,
            offlinePapers = saved.offlinePapers,
            offlineNotes = saved.offlineNotes,
            bookmarkedPapers = saved.bookmarkedPapers,
            bookmarkedNotes = saved.bookmarkedNotes,
            activeTab = nav.activeTab,
            backStack = nav.backStack,
            searchQuery = nav.searchQuery,
            papersFilterType = nav.papersFilterType,
            alertsFilterCategory = nav.alertsFilterCategory,
            activeSharePayload = nav.activeSharePayload,
            activeAlertDetail = nav.activeAlertDetail,
            showSettingsSheet = nav.showSettingsSheet
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = MainUiState()
    )

    init {
        viewModelScope.launch {
            repository.ensureSeeded()
        }
    }

    fun selectClass(boardClass: Int) {
        viewModelScope.launch { preferences.setSelectedClass(boardClass) }
    }

    fun setThemeMode(mode: ThemeMode) {
        viewModelScope.launch { preferences.setThemeMode(mode) }
    }

    fun selectTab(tab: RootTab) {
        navState.update { it.copy(activeTab = tab, backStack = listOf(AppScreen.Root(tab))) }
    }

    fun openSubject(subjectId: String, initialTab: Int = 0) {
        navState.update {
            it.copy(backStack = it.backStack + AppScreen.SubjectDetail(subjectId, initialTab))
        }
    }

    fun openPaper(paperId: String) {
        viewModelScope.launch { repository.markPaperOpened(paperId) }
        navState.update {
            it.copy(backStack = it.backStack + AppScreen.PaperReader(paperId))
        }
    }

    fun openNote(noteId: String) {
        navState.update {
            it.copy(backStack = it.backStack + AppScreen.NoteReader(noteId))
        }
    }

    fun openBookmarks() {
        navState.update {
            it.copy(backStack = it.backStack + AppScreen.Bookmarks)
        }
    }

    fun popBack(): Boolean {
        val current = navState.value.backStack
        if (current.size > 1) {
            navState.update { it.copy(backStack = it.backStack.dropLast(1)) }
            return true
        }
        return false
    }

    fun updateSearchQuery(query: String) {
        navState.update { it.copy(searchQuery = query) }
    }

    fun updatePapersFilter(filter: String) {
        navState.update { it.copy(papersFilterType = filter) }
    }

    fun updateAlertsFilter(filter: String) {
        navState.update { it.copy(alertsFilterCategory = filter) }
    }

    fun getPaperDetail(paper: PaperEntity): PaperDetailContent =
        repository.getPaperDetail(paper)

    fun togglePaperBookmark(paper: PaperEntity) {
        viewModelScope.launch { repository.togglePaperBookmark(paper) }
    }

    fun togglePaperOffline(paper: PaperEntity) {
        viewModelScope.launch { repository.togglePaperOffline(paper) }
    }

    fun saveAllSubjectOffline(subjectId: String, save: Boolean) {
        viewModelScope.launch { repository.saveAllForSubjectOffline(subjectId, save) }
    }

    fun togglePaperCompleted(paper: PaperEntity) {
        viewModelScope.launch { repository.togglePaperCompleted(paper) }
    }

    fun toggleNoteBookmark(note: StudyNoteEntity) {
        viewModelScope.launch { repository.toggleNoteBookmark(note) }
    }

    fun toggleNoteOffline(note: StudyNoteEntity) {
        viewModelScope.launch { repository.toggleNoteOffline(note) }
    }

    fun openAlertDetail(alert: ExamAlertEntity) {
        viewModelScope.launch { repository.markAlertRead(alert.id) }
        navState.update { it.copy(activeAlertDetail = alert) }
    }

    fun dismissAlertDetail() {
        navState.update { it.copy(activeAlertDetail = null) }
    }

    fun markAllAlertsRead() {
        viewModelScope.launch { repository.markAllAlertsRead() }
    }

    fun toggleAlertBookmark(alert: ExamAlertEntity) {
        viewModelScope.launch {
            repository.toggleAlertBookmark(alert)
            navState.update { state ->
                val updated = if (state.activeAlertDetail?.id == alert.id) {
                    state.activeAlertDetail.copy(isBookmarked = !alert.isBookmarked)
                } else state.activeAlertDetail
                state.copy(activeAlertDetail = updated)
            }
        }
    }

    fun showShareSheet(payload: SharePayload) {
        navState.update { it.copy(activeSharePayload = payload) }
    }

    fun dismissShareSheet() {
        navState.update { it.copy(activeSharePayload = null) }
    }

    fun setSettingsSheetVisible(visible: Boolean) {
        navState.update { it.copy(showSettingsSheet = visible) }
    }

    class Factory(
        private val repository: RbseRepository,
        private val preferences: UserPreferences
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return MainViewModel(repository, preferences) as T
        }
    }
}
