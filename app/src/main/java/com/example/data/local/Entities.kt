package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "subjects")
data class SubjectEntity(
    @PrimaryKey val id: String,
    val boardClass: Int,
    val name: String,
    val hindiName: String,
    val code: String,
    val theoryMarks: Int,
    val practicalMarks: Int,
    val internalMarks: Int,
    val durationMinutes: Int,
    val textbooks: String,
    val syllabusSummary: String,
    val blueprintEncoded: String,
    val accentHex: Long,
    val iconKey: String,
    val sortOrder: Int
) {
    val totalMarks: Int get() = theoryMarks + practicalMarks + internalMarks
    val marksBadge: String
        get() = if (practicalMarks > 0) "${theoryMarks}T + ${practicalMarks}P + ${internalMarks}I"
        else "${theoryMarks}T + ${internalMarks}I"
}

@Entity(tableName = "papers")
data class PaperEntity(
    @PrimaryKey val id: String,
    val subjectId: String,
    val boardClass: Int,
    val paperType: String, // "MODEL" or "PYQ"
    val title: String,
    val year: Int,
    val setNumber: Int,
    val difficulty: String,
    val totalMarks: Int,
    val durationMinutes: Int,
    val sizeKb: Int,
    val questionsCount: Int,
    val syllabusTag: String,
    val isBookmarked: Boolean = false,
    val isOfflineSaved: Boolean = false,
    val isCompleted: Boolean = false,
    val lastOpenedAt: Long = 0L
)

@Entity(tableName = "study_notes")
data class StudyNoteEntity(
    @PrimaryKey val id: String,
    val subjectId: String,
    val boardClass: Int,
    val unitLabel: String,
    val title: String,
    val subtitle: String,
    val keyPointsEncoded: String,
    val highlightBoxTitle: String,
    val highlightBoxBody: String,
    val weightageMarks: Int,
    val readMinutes: Int,
    val sizeKb: Int,
    val isBookmarked: Boolean = false,
    val isOfflineSaved: Boolean = false
)

@Entity(tableName = "exam_alerts")
data class ExamAlertEntity(
    @PrimaryKey val id: String,
    val category: String, // "NOTIFICATION", "EXAM_TIP", "STRATEGY"
    val targetClass: Int, // 0 = Both, 10, 12
    val title: String,
    val summary: String,
    val fullContent: String,
    val dateLabel: String,
    val isUrgent: Boolean,
    val isRead: Boolean = false,
    val isBookmarked: Boolean = false
)

data class BlueprintSection(
    val name: String,
    val detail: String,
    val marks: Int
)

data class PaperQuestion(
    val number: String,
    val section: String, // "A", "B", "C", "D"
    val qType: String,   // "MCQ", "Fill Blank", "Very Short", "Short", "Long", "Writing / Map"
    val marks: Int,
    val prompt: String,
    val options: List<String> = emptyList(),
    val answerKey: String,
    val markingHint: String = ""
)

data class PaperDetailContent(
    val paperId: String,
    val generalInstructions: List<String>,
    val sections: List<PaperSectionContent>
)

data class PaperSectionContent(
    val code: String,
    val title: String,
    val subtitle: String,
    val questions: List<PaperQuestion>
)
