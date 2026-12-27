package com.example.data.content

import com.example.data.local.ExamAlertEntity

object AlertsAndTipsCatalog {

    val allAlerts: List<ExamAlertEntity> = listOf(
        ExamAlertEntity(
            id = "alert_01",
            category = "NOTIFICATION",
            targetClass = 0,
            title = "RBSE 2027 Syllabus & Blueprint Confirmation",
            summary = "BSER Ajmer 2026–27 examination pattern continues with 80 Marks Theory + 20 Internal (Class 12 Geography: 56 Theory + 30 Practical + 14 Internal).",
            fullContent = "As per the Board of Secondary Education, Rajasthan (BSER Ajmer) guidelines for academic session 2026–27:\n\n• Class 10 (All 6 Core Subjects): 80 Marks Board Theory Paper (3 Hours 15 Minutes) + 20 Marks Internal Sessional.\n• Class 12 Hindi Compulsory, English Compulsory, History & Hindi Literature: 80 Marks Theory + 20 Internal.\n• Class 12 Geography: 56 Marks Theory + 30 Marks Practical Exam + 14 Marks Internal.\n• Question papers follow a 4-section blueprint: Section A (Objective/MCQs & Very Short), Section B (Short Answer), Section C (Long Answer), and Section D (Essay/Letter/Map/Graphical).",
            dateLabel = "Pinned • 2027 Session",
            isUrgent = true,
            isRead = false
        ),
        ExamAlertEntity(
            id = "alert_02",
            category = "NOTIFICATION",
            targetClass = 12,
            title = "Class 12 Geography Practical Exam Advisory",
            summary = "Practical files, thematic map sheets, statistical graphs, and viva voce account for 30 full marks — keep records verified early.",
            fullContent = "Students appearing for Class 12 Geography (Subject Code 21) in RBSE 2027 should finalize their practical record books well before February:\n\n1. Include clean choropleth, dot, and proportional circle maps.\n2. Revise mean, median, mode, and graphical representation (line/bar/pie).\n3. Practice neat legend keys, north arrow, scale bar, and title framing on every sheet.\n4. Carry your verified record file and geometry instruments to the external examiner viva.",
            dateLabel = "Dec 2026 • Important",
            isUrgent = true,
            isRead = false
        ),
        ExamAlertEntity(
            id = "alert_03",
            category = "NOTIFICATION",
            targetClass = 0,
            title = "Minimum Passing Criteria & Grace Marks Rule",
            summary = "Students must secure at least 33% aggregate (Theory + Sessional combined) per subject to pass RBSE board examinations.",
            fullContent = "To qualify in RBSE Class 10 and Class 12 board exams:\n\n• You need at least 33 marks out of 100 in each compulsory/elective subject (for practical subjects like Geography, pass both theory and practical separately).\n• Aim for 18–20 in internal sessional assessments through regular attendance, periodic tests, and tidy project submissions.\n• Use the 10 Model Papers per subject inside this app to benchmark your scores above 70/80.",
            dateLabel = "Board Update • 2027",
            isUrgent = false,
            isRead = false
        ),
        ExamAlertEntity(
            id = "tip_01",
            category = "EXAM_TIP",
            targetClass = 0,
            title = "Master the 3 Hours 15 Minutes Time Split",
            summary = "Use the first 15 minutes strictly for reading the paper and marking your strongest internal choices before writing.",
            fullContent = "Smart time allocation stops last-minute panic:\n\n• 00:00 – 00:15 (Reading): Read every question calmly; pick 'OR' options early.\n• 00:15 – 00:45 (Section A): Finish all MCQs & Fill-in-the-blanks cleanly in a neat table.\n• 00:45 – 01:30 (Section B): Write crisp bulleted short answers respecting word limits (40–60 words).\n• 01:30 – 02:20 (Section C): Focus on long answers with underlined headings & diagrams.\n• 02:20 – 03:00 (Section D): Complete essays, letters, map work, or graphs neatly.\n• 03:00 – 03:15 (Revision): Check question numbers, roll number, units, and underline keywords.",
            dateLabel = "Exam Tip • Time",
            isUrgent = false,
            isRead = false
        ),
        ExamAlertEntity(
            id = "tip_02",
            category = "EXAM_TIP",
            targetClass = 10,
            title = "Class 10 Maths & Science Step-Marking Hack",
            summary = "Never leave a numerical blank — RBSE awards partial marks for Given data, Formula, Substitution, and final SI Unit.",
            fullContent = "Even if you miss the final arithmetic step in Maths or Physics numericals:\n\n1. Write 'Given:' with exact SI units.\n2. Box the standard formula (e.g., 1/v − 1/u = 1/f or aₙ = a + (n−1)d).\n3. Substitute values step-by-step on separate lines.\n4. Draw neat pencil diagrams for Ray Optics, Human Heart, Nephron, and Circles/Triangles.",
            dateLabel = "Exam Tip • Class 10",
            isUrgent = false,
            isRead = false
        ),
        ExamAlertEntity(
            id = "tip_03",
            category = "EXAM_TIP",
            targetClass = 12,
            title = "Map Work Checklist for Geography & History",
            summary = "Practice locating Rajasthan & India landmarks weekly with sharp HB pencils to secure 4–5 effortless marks.",
            fullContent = "Examiners reward clarity and clean labelling on outline maps:\n\n• Class 12 Geography (4M): Practice World hubs (Ruhr, Suez Canal, Panama Canal, Sydney, Pampas) and India hubs (Khetri, Digboi, Jamshedpur, Kandla, Kochi, Mumbai High).\n• Class 12 History (5M): Practice Kalibangan, Lothal, Sanchi, Hampi, Agra, Delhi, Jhansi, Champaran, Dandi, and Amritsar.\n• Draw thin horizontal label arrows and NEVER crowd text over state borders.",
            dateLabel = "Exam Tip • Class 12",
            isUrgent = false,
            isRead = false
        ),
        ExamAlertEntity(
            id = "strat_01",
            category = "STRATEGY",
            targetClass = 0,
            title = "Hindi & English Presentation Formula for 90%+",
            summary = "Use boxed formats for Notices/Ads/Vigyapan and write 4-part Saprasang Vyakhya in Hindi literature and compulsory papers.",
            fullContent = "Language papers can push your overall board percentage dramatically higher:\n\n• Draw a crisp pencil border box around every English Notice, Advertisement, Invitation, or Hindi Vigyapan.\n• For Hindi 'सप्रसंग व्याख्या', ALWAYS include four bold headings: संदर्भ, प्रसंग, व्याख्या, और विशेष (भाषा, छंद, अलंकार).\n• Avoid cutting words messily; draw a single neat horizontal strike-through line if you make a mistake.",
            dateLabel = "Strategy • Languages",
            isUrgent = false,
            isRead = false
        ),
        ExamAlertEntity(
            id = "strat_02",
            category = "STRATEGY",
            targetClass = 0,
            title = "30-Day Model Paper Sprint Plan",
            summary = "Attempt 1 full timed Model Paper every 3 days, check against the Answer Key, and bookmark weak topics for Sunday revision.",
            fullContent = "How to turn 10 Model Papers per subject into board mastery:\n\n• Week 1–2: Attempt Sets 1–4 open-book/with Answer Key study mode to recognize repeating RBSE patterns.\n• Week 3: Solve Sets 5–7 under a strict 3h 15m timer without checking keys.\n• Week 4: Tackle Challenging Sets 8–10 and the 2022–2026 PYQs.\n• Use the single-tap WhatsApp share button to quiz your study group on tricky questions!",
            dateLabel = "Strategy • 2027 Plan",
            isUrgent = false,
            isRead = false
        )
    )
}
