package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface RbseDao {

    // Subjects
    @Query("SELECT * FROM subjects ORDER BY boardClass ASC, sortOrder ASC")
    fun observeAllSubjects(): Flow<List<SubjectEntity>>

    @Query("SELECT * FROM subjects WHERE boardClass = :boardClass ORDER BY sortOrder ASC")
    fun observeSubjectsByClass(boardClass: Int): Flow<List<SubjectEntity>>

    @Query("SELECT COUNT(*) FROM subjects")
    suspend fun countSubjects(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSubjects(items: List<SubjectEntity>)

    // Papers
    @Query("SELECT * FROM papers ORDER BY boardClass ASC, subjectId ASC, paperType ASC, setNumber ASC, year DESC")
    fun observeAllPapers(): Flow<List<PaperEntity>>

    @Query("SELECT * FROM papers WHERE subjectId = :subjectId ORDER BY paperType ASC, setNumber ASC, year DESC")
    fun observePapersBySubject(subjectId: String): Flow<List<PaperEntity>>

    @Query("SELECT * FROM papers WHERE isOfflineSaved = 1 ORDER BY lastOpenedAt DESC, boardClass ASC, subjectId ASC")
    fun observeOfflinePapers(): Flow<List<PaperEntity>>

    @Query("SELECT * FROM papers WHERE isBookmarked = 1 ORDER BY boardClass ASC, subjectId ASC")
    fun observeBookmarkedPapers(): Flow<List<PaperEntity>>

    @Query("SELECT * FROM papers WHERE lastOpenedAt > 0 ORDER BY lastOpenedAt DESC LIMIT 5")
    fun observeRecentPapers(): Flow<List<PaperEntity>>

    @Query("SELECT COUNT(*) FROM papers")
    suspend fun countPapers(): Int

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertPapers(items: List<PaperEntity>)

    @Query("UPDATE papers SET isBookmarked = :bookmarked WHERE id = :paperId")
    suspend fun setPaperBookmarked(paperId: String, bookmarked: Boolean)

    @Query("UPDATE papers SET isOfflineSaved = :saved WHERE id = :paperId")
    suspend fun setPaperOfflineSaved(paperId: String, saved: Boolean)

    @Query("UPDATE papers SET isOfflineSaved = :saved WHERE subjectId = :subjectId")
    suspend fun setSubjectPapersOffline(subjectId: String, saved: Boolean)

    @Query("UPDATE papers SET isCompleted = :completed WHERE id = :paperId")
    suspend fun setPaperCompleted(paperId: String, completed: Boolean)

    @Query("UPDATE papers SET lastOpenedAt = :timestamp WHERE id = :paperId")
    suspend fun markPaperOpened(paperId: String, timestamp: Long)

    // Study Notes
    @Query("SELECT * FROM study_notes ORDER BY boardClass ASC, subjectId ASC, weightageMarks DESC")
    fun observeAllNotes(): Flow<List<StudyNoteEntity>>

    @Query("SELECT * FROM study_notes WHERE subjectId = :subjectId ORDER BY weightageMarks DESC")
    fun observeNotesBySubject(subjectId: String): Flow<List<StudyNoteEntity>>

    @Query("SELECT * FROM study_notes WHERE isOfflineSaved = 1 ORDER BY boardClass ASC, subjectId ASC")
    fun observeOfflineNotes(): Flow<List<StudyNoteEntity>>

    @Query("SELECT * FROM study_notes WHERE isBookmarked = 1 ORDER BY boardClass ASC, subjectId ASC")
    fun observeBookmarkedNotes(): Flow<List<StudyNoteEntity>>

    @Query("SELECT COUNT(*) FROM study_notes")
    suspend fun countNotes(): Int

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertNotes(items: List<StudyNoteEntity>)

    @Query("UPDATE study_notes SET isBookmarked = :bookmarked WHERE id = :noteId")
    suspend fun setNoteBookmarked(noteId: String, bookmarked: Boolean)

    @Query("UPDATE study_notes SET isOfflineSaved = :saved WHERE id = :noteId")
    suspend fun setNoteOfflineSaved(noteId: String, saved: Boolean)

    @Query("UPDATE study_notes SET isOfflineSaved = :saved WHERE subjectId = :subjectId")
    suspend fun setSubjectNotesOffline(subjectId: String, saved: Boolean)

    // Exam Alerts & Tips
    @Query("SELECT * FROM exam_alerts ORDER BY isUrgent DESC, id ASC")
    fun observeAllAlerts(): Flow<List<ExamAlertEntity>>

    @Query("SELECT COUNT(*) FROM exam_alerts")
    suspend fun countAlerts(): Int

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAlerts(items: List<ExamAlertEntity>)

    @Query("UPDATE exam_alerts SET isRead = 1 WHERE id = :alertId")
    suspend fun markAlertRead(alertId: String)

    @Query("UPDATE exam_alerts SET isRead = 1")
    suspend fun markAllAlertsRead()

    @Query("UPDATE exam_alerts SET isBookmarked = :bookmarked WHERE id = :alertId")
    suspend fun setAlertBookmarked(alertId: String, bookmarked: Boolean)
}
