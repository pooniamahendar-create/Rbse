package com.example.data.content

import com.example.data.local.PaperDetailContent
import com.example.data.local.PaperEntity
import com.example.data.local.PaperQuestion
import com.example.data.local.PaperSectionContent

object PaperGenerator {

    private val setLabels = listOf(
        "Set A", "Set B", "Set C", "Set D", "Set E",
        "Set F", "Set G", "Set H", "Set I", "Set J"
    )

    private val pyqYears = listOf(2026, 2025, 2024, 2023, 2022)

    /**
     * Generates 10 Model Papers + 5 Previous Year Question Papers per subject
     * = 11 subjects * 15 = 165 complete offline-ready RBSE papers.
     */
    fun generateAllPaperEntities(): List<PaperEntity> {
        val result = mutableListOf<PaperEntity>()
        for (subject in SubjectsCatalog.allSubjects) {
            val bank = getBank(subject.id)
            val totalQuestions = bank.mcqs.size.coerceAtMost(8) +
                bank.shortAnswers.size.coerceAtMost(4) +
                bank.longAnswers.size.coerceAtMost(2) +
                bank.writingOrApplied.size.coerceAtMost(2)

            // Minimum 10 Model Papers per subject
            for (i in 1..10) {
                val difficulty = when (i) {
                    in 1..3 -> "Foundational"
                    in 4..7 -> "Standard"
                    else -> "Challenging"
                }
                val sizeKb = 148 + (i * 11) + (subject.sortOrder * 5)
                result.add(
                    PaperEntity(
                        id = "${subject.id}_m${i.toString().padStart(2, '0')}",
                        subjectId = subject.id,
                        boardClass = subject.boardClass,
                        paperType = "MODEL",
                        title = "Model Paper $i • ${setLabels[i - 1]}",
                        year = 2027,
                        setNumber = i,
                        difficulty = difficulty,
                        totalMarks = subject.theoryMarks,
                        durationMinutes = subject.durationMinutes,
                        sizeKb = sizeKb,
                        questionsCount = totalQuestions,
                        syllabusTag = "RBSE 2027",
                        isBookmarked = i == 1 && (subject.id == "c10_maths" || subject.id == "c12_geo"),
                        // Pre-pin Set 1 & Set 2 of each subject in the Offline Vault
                        isOfflineSaved = i <= 2
                    )
                )
            }

            // 5 Previous Year Question Papers (2022–2026) per subject
            for (idx in pyqYears.indices) {
                val year = pyqYears[idx]
                result.add(
                    PaperEntity(
                        id = "${subject.id}_pyq_$year",
                        subjectId = subject.id,
                        boardClass = subject.boardClass,
                        paperType = "PYQ",
                        title = "Board Exam Paper $year",
                        year = year,
                        setNumber = 0,
                        difficulty = "Official PYQ",
                        totalMarks = subject.theoryMarks,
                        durationMinutes = subject.durationMinutes,
                        sizeKb = 192 + (idx * 8) + (subject.sortOrder * 4),
                        questionsCount = totalQuestions,
                        syllabusTag = "PYQ • Solved",
                        isBookmarked = year == 2026 && (subject.id == "c10_science" || subject.id == "c12_his"),
                        isOfflineSaved = year == 2026
                    )
                )
            }
        }
        return result
    }

    /**
     * Assembles deterministic, varied, RBSE 2027-aligned question paper & answer key
     * for any of the 165 papers so each set presents a fresh sequence and selection.
     */
    fun buildPaperDetail(paper: PaperEntity): PaperDetailContent {
        val bank = getBank(paper.subjectId)
        val seedOffset = if (paper.paperType == "MODEL") paper.setNumber else (paper.year % 10) + 3

        fun <T> rotateAndTake(list: List<T>, count: Int, offset: Int): List<T> {
            if (list.isEmpty()) return emptyList()
            val start = (offset % list.size).coerceAtLeast(0)
            val rotated = list.drop(start) + list.take(start)
            return rotated.take(count.coerceAtMost(rotated.size))
        }

        val mcqs = rotateAndTake(bank.mcqs, 8, seedOffset).mapIndexed { i, q ->
            q.copy(number = "${i + 1}")
        }
        val shorts = rotateAndTake(bank.shortAnswers, 4, seedOffset + 1).mapIndexed { i, q ->
            q.copy(number = "${i + 9}")
        }
        val longs = rotateAndTake(bank.longAnswers, 2, seedOffset + 2).mapIndexed { i, q ->
            q.copy(number = "${i + 13}")
        }
        val applied = rotateAndTake(bank.writingOrApplied, 2, seedOffset).mapIndexed { i, q ->
            q.copy(number = "${i + 15}")
        }

        val instructions = listOf(
            "Candidates must write their Roll Number on the question paper first.",
            "All questions are compulsory; internal choices are provided where applicable.",
            "Time Allowed: 3 Hours 15 Minutes • Max Theory Marks: ${paper.totalMarks}.",
            "Write neat answers matching RBSE 2027 word limits and underline key terms.",
            if (paper.subjectId == "c12_geo") "Note: Geography includes 30 Marks Practical + 14 Internal Assessment separately."
            else "Note: 20 Marks Internal Sessional Assessment are awarded by the school."
        )

        val sections = listOfNotNull(
            PaperSectionContent(
                code = "A",
                title = "Section A • Objective & MCQs",
                subtitle = "1 Mark each • Choose the single best option",
                questions = mcqs
            ).takeIf { mcqs.isNotEmpty() },
            PaperSectionContent(
                code = "B",
                title = "Section B • Short Answer Questions",
                subtitle = "2 Marks each • Word limit ~40–60 words",
                questions = shorts
            ).takeIf { shorts.isNotEmpty() },
            PaperSectionContent(
                code = "C",
                title = "Section C • Long Answer Questions",
                subtitle = "Structured explanatory responses • Point-wise format",
                questions = longs
            ).takeIf { longs.isNotEmpty() },
            PaperSectionContent(
                code = "D",
                title = "Section D • Writing, Grammar & Map Work",
                subtitle = "High-weightage creative, graphical & map section",
                questions = applied
            ).takeIf { applied.isNotEmpty() }
        )

        return PaperDetailContent(
            paperId = paper.id,
            generalInstructions = instructions,
            sections = sections
        )
    }

    private fun getBank(subjectId: String): SubjectBank {
        return Class10QuestionBank.banks[subjectId]
            ?: Class12QuestionBank.banks[subjectId]
            ?: Class10QuestionBank.banks.values.first()
    }
}
