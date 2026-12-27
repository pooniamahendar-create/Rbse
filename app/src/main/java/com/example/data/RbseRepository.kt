package com.example.data

import com.example.data.content.AlertsAndTipsCatalog
import com.example.data.content.PaperGenerator
import com.example.data.content.StudyNotesCatalog
import com.example.data.content.SubjectsCatalog
import com.example.data.local.ExamAlertEntity
import com.example.data.local.PaperDetailContent
import com.example.data.local.PaperEntity
import com.example.data.local.RbseDao
import com.example.data.local.StudyNoteEntity
import com.example.data.local.SubjectEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class RbseRepository(private val dao: RbseDao) {

    val allSubjects: Flow<List<SubjectEntity>> = dao.observeAllSubjects()
    val allPapers: Flow<List<PaperEntity>> = dao.observeAllPapers()
    val allNotes: Flow<List<StudyNoteEntity>> = dao.observeAllNotes()
    val allAlerts: Flow<List<ExamAlertEntity>> = dao.observeAllAlerts()

    val offlinePapers: Flow<List<PaperEntity>> = dao.observeOfflinePapers()
    val offlineNotes: Flow<List<StudyNoteEntity>> = dao.observeOfflineNotes()
    val bookmarkedPapers: Flow<List<PaperEntity>> = dao.observeBookmarkedPapers()
    val bookmarkedNotes: Flow<List<StudyNoteEntity>> = dao.observeBookmarkedNotes()
    val recentPapers: Flow<List<PaperEntity>> = dao.observeRecentPapers()

    suspend fun ensureSeeded() = withContext(Dispatchers.IO) {
        if (dao.countSubjects() == 0) {
            dao.insertSubjects(SubjectsCatalog.allSubjects)
        }
        if (dao.countPapers() == 0) {
            dao.insertPapers(PaperGenerator.generateAllPaperEntities())
        }
        if (dao.countNotes() == 0) {
            dao.insertNotes(StudyNotesCatalog.allNotes)
        }
        if (dao.countAlerts() == 0) {
            dao.insertAlerts(AlertsAndTipsCatalog.allAlerts)
        }
    }

    fun getPaperDetail(paper: PaperEntity): PaperDetailContent =
        PaperGenerator.buildPaperDetail(paper)

    suspend fun togglePaperBookmark(paper: PaperEntity) =
        dao.setPaperBookmarked(paper.id, !paper.isBookmarked)

    suspend fun togglePaperOffline(paper: PaperEntity) =
        dao.setPaperOfflineSaved(paper.id, !paper.isOfflineSaved)

    suspend fun saveAllForSubjectOffline(subjectId: String, save: Boolean) {
        dao.setSubjectPapersOffline(subjectId, save)
        dao.setSubjectNotesOffline(subjectId, save)
    }

    suspend fun togglePaperCompleted(paper: PaperEntity) =
        dao.setPaperCompleted(paper.id, !paper.isCompleted)

    suspend fun markPaperOpened(paperId: String) =
        dao.markPaperOpened(paperId, System.currentTimeMillis())

    suspend fun toggleNoteBookmark(note: StudyNoteEntity) =
        dao.setNoteBookmarked(note.id, !note.isBookmarked)

    suspend fun toggleNoteOffline(note: StudyNoteEntity) =
        dao.setNoteOfflineSaved(note.id, !note.isOfflineSaved)

    suspend fun markAlertRead(alertId: String) =
        dao.markAlertRead(alertId)

    suspend fun markAllAlertsRead() =
        dao.markAllAlertsRead()

    suspend fun toggleAlertBookmark(alert: ExamAlertEntity) =
        dao.setAlertBookmarked(alert.id, !alert.isBookmarked)
}
