package com.example.data.content

import com.example.data.local.BlueprintSection
import com.example.data.local.SubjectEntity

object SubjectsCatalog {

    const val BLUEPRINT_SEP = ";;"
    const val FIELD_SEP = "::"

    fun encodeBlueprint(sections: List<BlueprintSection>): String =
        sections.joinToString(BLUEPRINT_SEP) { "${it.name}$FIELD_SEP${it.detail}$FIELD_SEP${it.marks}" }

    fun decodeBlueprint(encoded: String): List<BlueprintSection> {
        if (encoded.isBlank()) return emptyList()
        return encoded.split(BLUEPRINT_SEP).mapNotNull { chunk ->
            val parts = chunk.split(FIELD_SEP)
            if (parts.size == 3) {
                BlueprintSection(
                    name = parts[0],
                    detail = parts[1],
                    marks = parts[2].toIntOrNull() ?: 0
                )
            } else null
        }
    }

    val allSubjects: List<SubjectEntity> = listOf(
        // ==================== CLASS 10 (ALL CORE PAPERS) ====================
        SubjectEntity(
            id = "c10_hindi",
            boardClass = 10,
            name = "Hindi Compulsory",
            hindiName = "हिन्दी अनिवार्य",
            code = "01",
            theoryMarks = 80,
            practicalMarks = 0,
            internalMarks = 20,
            durationMinutes = 195,
            textbooks = "क्षितिज भाग-2 • कृतिका भाग-2 • व्याकरण",
            syllabusSummary = "RBSE 2027 blueprint covering unseen prose/poetry, formal writing (nibandh, patra, vigyapan), applied Hindi grammar, Kshitij-2 & Kritika-2 textbooks.",
            blueprintEncoded = encodeBlueprint(
                listOf(
                    BlueprintSection("अपठित बोध", "गद्यांश एवं काव्यांश पर आधारित प्रश्न", 12),
                    BlueprintSection("रचना लेखन", "निबंध, पत्र, विज्ञापन / सूचना लेखन", 14),
                    BlueprintSection("व्यावहारिक व्याकरण", "संज्ञा, सर्वनाम, संधि, समास, उपसर्ग, मुहावरे", 16),
                    BlueprintSection("क्षितिज भाग-2", "गद्य एवं पद्य व्याख्या व प्रश्नोत्तर", 28),
                    BlueprintSection("कृतिका भाग-2", "पूरक पुस्तक के पाठ आधारित प्रश्न", 10)
                )
            ),
            accentHex = 0xFFB44C27,
            iconKey = "hindi",
            sortOrder = 1
        ),
        SubjectEntity(
            id = "c10_english",
            boardClass = 10,
            name = "English Compulsory",
            hindiName = "अंग्रेज़ी अनिवार्य",
            code = "02",
            theoryMarks = 80,
            practicalMarks = 0,
            internalMarks = 20,
            durationMinutes = 195,
            textbooks = "First Flight • Footprints Without Feet",
            syllabusSummary = "Reading comprehension, letters/emails/stories, integrated grammar (tenses, modals, voice, narration), First Flight prose/poetry & Footprints supplementary reader.",
            blueprintEncoded = encodeBlueprint(
                listOf(
                    BlueprintSection("Reading Section", "Two unseen factual & literary passages", 15),
                    BlueprintSection("Writing Section", "Letter/Email, Short Story & Paragraph", 13),
                    BlueprintSection("Grammar", "Tenses, Reported Speech, Voice, Clauses, Modals", 15),
                    BlueprintSection("First Flight", "Prose extract, poetry stanzas & textbook Q&A", 27),
                    BlueprintSection("Footprints Without Feet", "Long & short supplementary questions", 10)
                )
            ),
            accentHex = 0xFF1B4F72,
            iconKey = "english",
            sortOrder = 2
        ),
        SubjectEntity(
            id = "c10_maths",
            boardClass = 10,
            name = "Mathematics",
            hindiName = "गणित",
            code = "09",
            theoryMarks = 80,
            practicalMarks = 0,
            internalMarks = 20,
            durationMinutes = 195,
            textbooks = "NCERT / RBSE Mathematics Class 10",
            syllabusSummary = "Number systems, polynomials, quadratics, AP, triangles, circles, coordinate geometry, trigonometry, mensuration, statistics & probability (RBSE 2027).",
            blueprintEncoded = encodeBlueprint(
                listOf(
                    BlueprintSection("Algebra", "Real Numbers, Polynomials, Linear/Quad Eq., AP", 18),
                    BlueprintSection("Geometry", "Triangles (BPT, Similarity) & Circles", 15),
                    BlueprintSection("Trigonometry", "Identities & Heights and Distances", 12),
                    BlueprintSection("Mensuration", "Areas related to Circles & Surface Areas/Volumes", 10),
                    BlueprintSection("Coordinate Geometry", "Distance & Section Formula", 6),
                    BlueprintSection("Statistics & Probability", "Mean/Median/Mode & Classical Probability", 19)
                )
            ),
            accentHex = 0xFF246A56,
            iconKey = "maths",
            sortOrder = 3
        ),
        SubjectEntity(
            id = "c10_science",
            boardClass = 10,
            name = "Science",
            hindiName = "विज्ञान",
            code = "07",
            theoryMarks = 80,
            practicalMarks = 0,
            internalMarks = 20,
            durationMinutes = 195,
            textbooks = "NCERT / RBSE Science Class 10",
            syllabusSummary = "Chemistry (Reactions, Acids-Bases, Metals, Carbon), Biology (Life Processes, Control, Reproduction, Heredity), Physics (Light, Eye, Electricity, Magnetism) & Environment.",
            blueprintEncoded = encodeBlueprint(
                listOf(
                    BlueprintSection("Chemical Substances", "Reactions, Acids/Bases, Metals, Carbon (Ch 1–4)", 25),
                    BlueprintSection("World of Living", "Life Processes, Nervous System, Reproduction, Heredity", 25),
                    BlueprintSection("Physics & Light", "Reflection/Refraction, Eye, Electricity, Magnetism", 25),
                    BlueprintSection("Our Environment", "Ecosystem, Food Chains, Ozone Layer", 5)
                )
            ),
            accentHex = 0xFF4A3D8F,
            iconKey = "science",
            sortOrder = 4
        ),
        SubjectEntity(
            id = "c10_social",
            boardClass = 10,
            name = "Social Science",
            hindiName = "सामाजिक विज्ञान",
            code = "08",
            theoryMarks = 80,
            practicalMarks = 0,
            internalMarks = 20,
            durationMinutes = 195,
            textbooks = "History • Geography • Civics • Economics",
            syllabusSummary = "Equal 20-mark weightage across Contemporary World-II, Contemporary India-II, Democratic Politics-II, and Economic Development, including India map work.",
            blueprintEncoded = encodeBlueprint(
                listOf(
                    BlueprintSection("History (इतिहास)", "Nationalism in Europe/India, Global World, Print", 20),
                    BlueprintSection("Geography (भूगोल)", "Resources, Forests, Water, Agriculture, Minerals", 20),
                    BlueprintSection("Civics (राजनीति)", "Power Sharing, Federalism, Parties, Democracy", 20),
                    BlueprintSection("Economics (अर्थशास्त्र)", "Development, Sectors, Money, Globalisation", 20)
                )
            ),
            accentHex = 0xFF8F5D14,
            iconKey = "social",
            sortOrder = 5
        ),
        SubjectEntity(
            id = "c10_sanskrit",
            boardClass = 10,
            name = "Sanskrit",
            hindiName = "संस्कृत (तृतीय भाषा)",
            code = "71",
            theoryMarks = 80,
            practicalMarks = 0,
            internalMarks = 20,
            durationMinutes = 195,
            textbooks = "शेमुषी भाग-2 • संस्कृत व्याकरणम्",
            syllabusSummary = "Unseen comprehension, Sanskrit letter/picture/dialogue writing, applied grammar (Sandhi, Samas, Pratyay, Avyaya, Karak), and Shemushi Part-2 translation & shlokas.",
            blueprintEncoded = encodeBlueprint(
                listOf(
                    BlueprintSection("अपठित बोधनम्", "गद्यांश आधारित एकपदेन व पूर्णवाक्येन प्रश्न", 10),
                    BlueprintSection("रचनात्मक कार्यम्", "पत्रलेखन, चित्रवर्णन, संवाद व वाक्य निर्माण", 15),
                    BlueprintSection("अनुप्रयुक्त व्याकरणम्", "संधि, समास, प्रत्यय, उपसर्ग, अव्यय, वाच्य", 25),
                    BlueprintSection("पठित बोधनम्", "शेमुषी भाग-2 अनुवाद, भावार्थ एवं प्रश्नोत्तर", 30)
                )
            ),
            accentHex = 0xFF7D2E46,
            iconKey = "sanskrit",
            sortOrder = 6
        ),

        // ==================== CLASS 12 (EXACT REQUESTED SUBJECTS) ====================
        SubjectEntity(
            id = "c12_hindi",
            boardClass = 12,
            name = "Hindi Compulsory",
            hindiName = "हिन्दी अनिवार्य",
            code = "101",
            theoryMarks = 80,
            practicalMarks = 0,
            internalMarks = 20,
            durationMinutes = 195,
            textbooks = "आरोह भाग-2 • वितान भाग-2 • अभिव्यक्ति और माध्यम",
            syllabusSummary = "RBSE 2027 Senior Secondary Hindi Compulsory: unseen prose/poetry, practical grammar (bhasha, shabd shakti, alankar), administrative letters/essays, Aroh-2 & Vitan-2.",
            blueprintEncoded = encodeBlueprint(
                listOf(
                    BlueprintSection("अपठित बोध", "अपठित गद्यांश एवं काव्यांश प्रश्नोत्तर", 12),
                    BlueprintSection("रचनात्मक व कार्यालयी लेखन", "निबंध, अर्धशासकीय पत्र, निविदा, विज्ञप्ति", 14),
                    BlueprintSection("व्यावहारिक व्याकरण", "भाषा/लिपि, शब्द शक्ति, अलंकार, पारिभाषिक शब्दावली", 8),
                    BlueprintSection("अभिव्यक्ति और माध्यम", "जनसंचार, पत्रकारिता व लेखन कला", 8),
                    BlueprintSection("आरोह व वितान भाग-2", "गद्य-पद्य व्याख्या एवं दीर्घ प्रश्न", 38)
                )
            ),
            accentHex = 0xFFB44C27,
            iconKey = "hindi",
            sortOrder = 1
        ),
        SubjectEntity(
            id = "c12_english",
            boardClass = 12,
            name = "English Compulsory",
            hindiName = "अंग्रेज़ी अनिवार्य",
            code = "102",
            theoryMarks = 80,
            practicalMarks = 0,
            internalMarks = 20,
            durationMinutes = 195,
            textbooks = "Flamingo • Vistas • Composition & Grammar",
            syllabusSummary = "RBSE 2027 blueprint with 22 marks reading comprehension, 18 marks writing & grammar (notice/ad/invitation, reports, letters, clauses/synthesis), Flamingo & Vistas.",
            blueprintEncoded = encodeBlueprint(
                listOf(
                    BlueprintSection("Reading Comprehension", "Unseen factual & analytical passages", 22),
                    BlueprintSection("Writing Skills", "Notice/Ad/Invitation, Report/Paragraph, Formal Letter", 10),
                    BlueprintSection("Grammar", "Clauses, Synthesis, Phrasal Verbs, Conjunctions", 8),
                    BlueprintSection("Flamingo (Prose & Poetry)", "Extract, Explanation & Long/Short Answers", 29),
                    BlueprintSection("Vistas (Supplementary)", "Character & theme-based questions + MCQs", 11)
                )
            ),
            accentHex = 0xFF1B4F72,
            iconKey = "english",
            sortOrder = 2
        ),
        SubjectEntity(
            id = "c12_geo",
            boardClass = 12,
            name = "Geography",
            hindiName = "भूगोल",
            code = "21",
            theoryMarks = 56,
            practicalMarks = 30,
            internalMarks = 14,
            durationMinutes = 195,
            textbooks = "Fundamentals of Human Geography • India: People & Economy",
            syllabusSummary = "Theory 56 + Practical 30 + Internal 14 = 100 Marks. Equal 28-mark split between Human Geography and India People & Economy, including World & India map work.",
            blueprintEncoded = encodeBlueprint(
                listOf(
                    BlueprintSection("Human Geography (मानव भूगोल)", "Population, HDI, Primary–Quaternary, Transport, Trade", 28),
                    BlueprintSection("India: People & Economy", "Resources, Agriculture, Water, Minerals, Planning", 24),
                    BlueprintSection("Map Work (मानचित्र कार्य)", "World outline map (2M) & India outline map (2M)", 4),
                    BlueprintSection("Practical Exam (प्रायोगिक)", "Data processing, thematic maps, record & viva", 30)
                )
            ),
            accentHex = 0xFF1C6B68,
            iconKey = "geography",
            sortOrder = 3
        ),
        SubjectEntity(
            id = "c12_his",
            boardClass = 12,
            name = "History",
            hindiName = "इतिहास",
            code = "27",
            theoryMarks = 80,
            practicalMarks = 0,
            internalMarks = 20,
            durationMinutes = 195,
            textbooks = "Themes in Indian History Parts I, II & III",
            syllabusSummary = "Ancient (Harappa, Maurya, Mahabharata, Buddhism), Medieval (Travellers, Bhakti-Sufi, Vijayanagara, Mughals), Modern (Colonialism, 1857, Gandhi, Constitution) & India Map.",
            blueprintEncoded = encodeBlueprint(
                listOf(
                    BlueprintSection("Part I: Ancient India", "Harappan Civilisation to Thinkers & Beliefs", 25),
                    BlueprintSection("Part II: Medieval India", "Travellers, Bhakti-Sufi, Vijayanagara, Agrarian", 25),
                    BlueprintSection("Part III: Modern India", "Colonialism, 1857 Revolt, Gandhi, Constitution", 25),
                    BlueprintSection("Historical Map Work", "Key Indian archaeological & 1857 sites", 5)
                )
            ),
            accentHex = 0xFF7A4519,
            iconKey = "history",
            sortOrder = 4
        ),
        SubjectEntity(
            id = "c12_hindi_lit",
            boardClass = 12,
            name = "Hindi Literature",
            hindiName = "हिन्दी साहित्य",
            code = "22",
            theoryMarks = 80,
            practicalMarks = 0,
            internalMarks = 20,
            durationMinutes = 195,
            textbooks = "अंतरा भाग-2 • अंतराल भाग-2 • काव्यशास्त्र",
            syllabusSummary = "Critical appreciation of Hindi poetry/prose (Antra-2 & Antral-2), Kavya-shastra (Chhand, Alankar, Kavya-Gun, Dosh), and History of Modern Hindi Literature.",
            blueprintEncoded = encodeBlueprint(
                listOf(
                    BlueprintSection("अपठित बोध", "साहित्यिक गद्यांश एवं काव्यांश बोध", 12),
                    BlueprintSection("काव्यांग परिचय (काव्यशास्त्र)", "छंद, अलंकार, काव्य गुण व काव्य दोष", 12),
                    BlueprintSection("हिंदी साहित्य का इतिहास", "आधुनिक काल, भारतेन्दु/द्विवेदी/छायावाद/प्रगतिवाद", 12),
                    BlueprintSection("अंतरा भाग-2", "कविता एवं गद्य सप्रसंग व्याख्या व प्रश्न", 34),
                    BlueprintSection("अंतराल भाग-2", "पूरक साहित्यिक कृतियों पर आधारित प्रश्न", 10)
                )
            ),
            accentHex = 0xFF8E2B4B,
            iconKey = "hindi_lit",
            sortOrder = 5
        )
    )
}
