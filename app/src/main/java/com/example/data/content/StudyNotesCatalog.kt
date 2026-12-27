package com.example.data.content

import com.example.data.local.StudyNoteEntity

object StudyNotesCatalog {

    const val POINT_SEP = "||"

    fun encodePoints(points: List<String>): String = points.joinToString(POINT_SEP)
    fun decodePoints(encoded: String): List<String> =
        if (encoded.isBlank()) emptyList() else encoded.split(POINT_SEP)

    val allNotes: List<StudyNoteEntity> = listOf(
        // Class 10 Hindi
        StudyNoteEntity(
            id = "note_c10_hin_1", subjectId = "c10_hindi", boardClass = 10,
            unitLabel = "क्षितिज भाग-2 • काव्य खंड", title = "सूरदास के पद व तुलसीदास संवाद",
            subtitle = "महत्वपूर्ण भावार्थ, अलंकार और परीक्षा में आने वाले प्रश्न",
            keyPointsEncoded = encodePoints(listOf(
                "सूरदास के पदों में उद्धव के निर्गुण योग की तुलना में गोपियों का सगुण कृष्ण-प्रेम प्रबल दिखाया गया है।",
                "‘हारिल की लकरी’ एवं ‘गुड़ चाँटी ज्यों पागी’ जैसे रूपक व उपमा अलंकार अत्यंत महत्वपूर्ण हैं।",
                "तुलसीदास के राम-लक्ष्मण-परशुराम संवाद की भाषा अवधी और छंद दोहा-चौपाई है।",
                "सप्रसंग व्याख्या में संदर्भ, प्रसंग, सरलार्थ और विशेष (भाषा/अलंकार) चार खंड अवश्य लिखें।"
            )),
            highlightBoxTitle = "याद रखने योग्य पंक्ति",
            highlightBoxBody = "हमारे हरि हारिल की लकरी। मन क्रम बचन नंद-नंदन उर, यह दृढ़ करि पकरी॥",
            weightageMarks = 14, readMinutes = 6, sizeKb = 115, isOfflineSaved = true
        ),
        StudyNoteEntity(
            id = "note_c10_hin_2", subjectId = "c10_hindi", boardClass = 10,
            unitLabel = "व्यावहारिक व्याकरण", title = "संधि, समास एवं वाच्य त्वरित सूत्र",
            subtitle = "16 अंकों की संपूर्ण व्याकरण रिवीजन तालिका",
            keyPointsEncoded = encodePoints(listOf(
                "संधि के 3 भेद: स्वर (दीर्घ, गुण, वृद्धि, यण्, अयादि), व्यंजन और विसर्ग संधि।",
                "समास ट्रिक: अव्ययीभाव (पहला पद उपसर्ग/अव्यय), तत्पुरुष (कारक चिह्न लोप), कर्मधारय (विशेषण-विशेष्य), द्विगु (संख्यावाचक), द्वंद्व (और/या), बहुव्रीहि (तीसरा अर्थ)।",
                "वाच्य के 3 प्रकार: कर्तृवाच्य (कर्ता प्रधान), कर्मवाच्य (कर्म प्रधान + से/के द्वारा), भाववाच्य (अकर्मक क्रिया + निषेध भाव)।"
            )),
            highlightBoxTitle = "समास पहचान उदाहरण",
            highlightBoxBody = "यथाशक्ति = अव्ययीभाव • चौराहा = द्विगु • नीलकमल = कर्मधारय • दशानन = बहुव्रीहि",
            weightageMarks = 16, readMinutes = 5, sizeKb = 98, isOfflineSaved = true
        ),
        StudyNoteEntity(
            id = "note_c10_hin_3", subjectId = "c10_hindi", boardClass = 10,
            unitLabel = "रचना लेखन • 14 अंक", title = "प्रार्थना-पत्र, निबंध एवं विज्ञापन प्रारूप",
            subtitle = "पूरे अंक प्राप्त करने का RBSE 2027 ढाँचा",
            keyPointsEncoded = encodePoints(listOf(
                "औपचारिक पत्र में बाईं ओर संबद्ध पता, स्पष्ट विषय (1 पंक्ति) और विनम्र समापन रखें।",
                "निबंध को 4-5 उपशीर्षकों में बाँटें: प्रस्तावना, महत्व/कारण, प्रभाव/उपाय, राजस्थान संदर्भ व उपसंहार।",
                "विज्ञापन हमेशा एक आयताकार बॉक्स में 30-50 शब्दों में स्पष्ट शीर्षक और संपर्क सूत्र सहित बनाएँ।"
            )),
            highlightBoxTitle = "अंक विभाजन सूत्र",
            highlightBoxBody = "निबंध (6M): प्रस्तावना 1 • विस्तार 3 • भाषा 1 • उपसंहार 1",
            weightageMarks = 14, readMinutes = 4, sizeKb = 84
        ),

        // Class 10 English
        StudyNoteEntity(
            id = "note_c10_eng_1", subjectId = "c10_english", boardClass = 10,
            unitLabel = "Grammar • 15 Marks", title = "Tenses, Modals, Voice & Reported Speech",
            subtitle = "Complete exam-ready grammar rules with examples",
            keyPointsEncoded = encodePoints(listOf(
                "Signal words for Past Perfect: 'before', 'after' with two past actions (had + V3 for earlier action).",
                "Since = point of time (2020, Monday); For = period of time (two hours, five years).",
                "Reported Speech shifts: present → past, 'today' → 'that day', 'now' → 'then', 'tomorrow' → 'the next day'.",
                "Subject-Verb Concord: 'Either/Neither...nor' takes the verb matching the nearer subject."
            )),
            highlightBoxTitle = "Quick Passive Voice Matrix",
            highlightBoxBody = "V1/V5 → is/am/are + V3 | V2 → was/were + V3 | Modal + V1 → Modal + be + V3",
            weightageMarks = 15, readMinutes = 7, sizeKb = 108, isOfflineSaved = true
        ),
        StudyNoteEntity(
            id = "note_c10_eng_2", subjectId = "c10_english", boardClass = 10,
            unitLabel = "First Flight • 27 Marks", title = "Prose Themes & Key Poets Reference",
            subtitle = "Instant character sketches & poetic devices",
            keyPointsEncoded = encodePoints(listOf(
                "A Letter to God (G.L. Fuentes): Lencho's unwavering faith vs human generosity of the postmaster.",
                "Nelson Mandela: Twin obligations — family & nation; courage is triumph over fear.",
                "Dust of Snow & Fire and Ice (Robert Frost): Symbolic nature shifting mood; desire vs hatred.",
                "Madam Rides the Bus: Valli's innocence, careful saving (60 paise), and maturity facing death."
            )),
            highlightBoxTitle = "High-Frequency Literary Devices",
            highlightBoxBody = "Alliteration • Metaphor (clouds as new coins) • Personification • Imagery • Irony",
            weightageMarks = 27, readMinutes = 6, sizeKb = 122
        ),

        // Class 10 Mathematics
        StudyNoteEntity(
            id = "note_c10_mat_1", subjectId = "c10_maths", boardClass = 10,
            unitLabel = "Trigonometry • 12 Marks", title = "Trigonometric Ratios, Table & Identities",
            subtitle = "All standard angles and proof identities in one sheet",
            keyPointsEncoded = encodePoints(listOf(
                "Core Pythagorean identities: sin²θ + cos²θ = 1 | 1 + tan²θ = sec²θ | 1 + cot²θ = cosec²θ.",
                "Standard values: sin 30° = 1/2, sin 45° = 1/√2, sin 60° = √3/2, tan 45° = 1.",
                "Always convert LHS into sin θ and cos θ when stuck on identity proofs.",
                "Draw labelled right-triangle diagram for Heights & Distances (angle of elevation = angle of depression)."
            )),
            highlightBoxTitle = "Mnemonic Trick",
            highlightBoxBody = "Pandit Badri Prasad / Har Har Bole → sin = P/H, cos = B/H, tan = P/B",
            weightageMarks = 12, readMinutes = 5, sizeKb = 95, isOfflineSaved = true
        ),
        StudyNoteEntity(
            id = "note_c10_mat_2", subjectId = "c10_maths", boardClass = 10,
            unitLabel = "Statistics & Algebra • 37 Marks", title = "Master Formula Sheet (AP, Quad, Stats)",
            subtitle = "Must-memorize formulas for Section B, C & D",
            keyPointsEncoded = encodePoints(listOf(
                "AP: aₙ = a + (n−1)d  |  Sₙ = (n/2)[2a + (n−1)d] = (n/2)(a + l).",
                "Quadratic Formula: x = (−b ± √(b²−4ac)) / 2a. Discriminant D > 0 (real distinct), D = 0 (equal), D < 0 (no real roots).",
                "Distance Formula: √[(x₂−x₁)² + (y₂−y₁)²]. Midpoint: ((x₁+x₂)/2, (y₁+y₂)/2).",
                "Median = l + [(n/2 − cf)/f] × h  |  Mode = l + [(f₁ − f₀)/(2f₁ − f₀ − f₂)] × h."
            )),
            highlightBoxTitle = "Golden Relation",
            highlightBoxBody = "3 × Median = Mode + 2 × Mean  (Direct 1-mark MCQ guaranteed nearly every year!)",
            weightageMarks = 37, readMinutes = 6, sizeKb = 132, isOfflineSaved = true
        ),

        // Class 10 Science
        StudyNoteEntity(
            id = "note_c10_sci_1", subjectId = "c10_science", boardClass = 10,
            unitLabel = "Chemistry • 25 Marks", title = "Chemical Reactions, Salts & Carbon Compounds",
            subtitle = "Balanced equations, pH scale & functional groups",
            keyPointsEncoded = encodePoints(listOf(
                "Important salts: Baking Soda (NaHCO₃), Washing Soda (Na₂CO₃·10H₂O), Plaster of Paris (CaSO₄·½H₂O), Bleaching Powder (CaOCl₂).",
                "Carbon versatility arises from Catenation (self-linking) and Tetravalency (valency = 4).",
                "Reactivity Series: K > Na > Ca > Mg > Al > Zn > Fe > Pb > H > Cu > Hg > Ag > Au.",
                "Acidic pH < 7, Neutral pH = 7, Basic pH > 7. Tooth decay starts when mouth pH < 5.5."
            )),
            highlightBoxTitle = "Key Equation",
            highlightBoxBody = "CH₃COOH + C₂H₅OH ⇌ CH₃COOC₂H₅ (Ester) + H₂O (in presence of conc. H₂SO₄)",
            weightageMarks = 25, readMinutes = 7, sizeKb = 140, isOfflineSaved = true
        ),
        StudyNoteEntity(
            id = "note_c10_sci_2", subjectId = "c10_science", boardClass = 10,
            unitLabel = "Physics • 25 Marks", title = "Optics, Human Eye & Electricity Formulas",
            subtitle = "Sign conventions, lens/mirror laws & Joule heating",
            keyPointsEncoded = encodePoints(listOf(
                "Mirror formula: 1/v + 1/u = 1/f  |  Lens formula: 1/v − 1/u = 1/f. Power P = 1/f (in metres), unit Dioptre (D).",
                "Ohm's Law: V = IR  |  Series: Rs = R₁+R₂+R₃  |  Parallel: 1/Rp = 1/R₁+1/R₂+1/R₃.",
                "Joule's Heating: H = I²Rt  |  Electric Power: P = VI = I²R = V²/R. 1 kWh = 3.6 × 10⁶ J.",
                "Myopia → Concave lens; Hypermetropia → Convex lens; Presbyopia → Bifocal lens."
            )),
            highlightBoxTitle = "Sign Convention Tip",
            highlightBoxBody = "Object distance (u) is ALWAYS negative. Concave f = (−), Convex f = (+).",
            weightageMarks = 25, readMinutes = 6, sizeKb = 128
        ),

        // Class 10 Social Science
        StudyNoteEntity(
            id = "note_c10_soc_1", subjectId = "c10_social", boardClass = 10,
            unitLabel = "History & Map • 20 Marks", title = "Nationalism in India — Complete Timeline",
            subtitle = "Key dates, movements & India map locations",
            keyPointsEncoded = encodePoints(listOf(
                "1915: Gandhi returns from South Africa → 1917 Champaran → 1918 Kheda & Ahmedabad Mill Strike.",
                "1919: Rowlatt Act & Jallianwala Bagh Massacre (13 April, Amritsar).",
                "1920–22: Non-Cooperation & Khilafat Movement (called off after Chauri Chaura incident).",
                "1930: Dandi March (12 March) launching Civil Disobedience; 1932: Poona Pact."
            )),
            highlightBoxTitle = "Must-Practice Rajasthan Map Sites",
            highlightBoxBody = "Rawatbhata (Nuclear) • Khetri (Copper) • Jaipur (Tech Park) • Indira Gandhi Canal",
            weightageMarks = 20, readMinutes = 5, sizeKb = 112, isOfflineSaved = true
        ),

        // Class 10 Sanskrit
        StudyNoteEntity(
            id = "note_c10_san_1", subjectId = "c10_sanskrit", boardClass = 10,
            unitLabel = "व्याकरणम् • 25 Marks", title = "संधि, प्रत्यय व अव्यय संक्षिप्त सारणी",
            subtitle = "त्वरित सूत्र एवं शेमुषी भाग-2 श्लोक टिप्स",
            keyPointsEncoded = encodePoints(listOf(
                "प्रत्यय सूत्र: क्त्वा ('कर', जैसे गत्वा), तुमुन् ('के लिए', पठितुम्), ल्यप् (उपसर्ग + धातु + य, विहाय)।",
                "उपपद विभक्ति: 'परितः/समया/निकषा' के साथ द्वितीया; 'सह/साकम्' के साथ तृतीया; 'नमः' के साथ चतुर्थी।",
                "मुख्य अव्यय: अद्य (आज), श्वः (आने वाला कल), ह्यः (बीता कल), शनैः (धीरे), सर्वत्र (सब जगह)।"
            )),
            highlightBoxTitle = "प्रसिद्ध श्लोक सूत्र",
            highlightBoxBody = "सत्यमेव जयते नानृतम्।  •  उद्यमेन हि सिध्यन्ति कार्याणि न मनोरथैः॥",
            weightageMarks = 25, readMinutes = 5, sizeKb = 94
        ),

        // Class 12 Hindi Compulsory
        StudyNoteEntity(
            id = "note_c12_hin_1", subjectId = "c12_hindi", boardClass = 12,
            unitLabel = "व्यावहारिक व्याकरण • 8 अंक", title = "शब्द शक्ति, अलंकार व पारिभाषिक शब्दावली",
            subtitle = "कक्षा 12 हिन्दी अनिवार्य त्वरित नोट्स",
            keyPointsEncoded = encodePoints(listOf(
                "शब्द शक्ति के 3 भेद: अभिधा (मुख्यार्थ), लक्षणा (लक्ष्यार्थ/रूढ़ि-प्रयोजनवती), व्यंजना (व्यंग्यार्थ)।",
                "प्रमुख पारिभाषिक शब्द: Gazette (राजपत्र), Notification (अधिसूचना), Tender (निविदा), Circular (परिपत्र), Memorandum (ज्ञापन)।",
                "कार्यालयी लेखन: अर्धशासकीय पत्र में व्यक्तिगत व मैत्रीपूर्ण स्वर, जबकि विज्ञप्ति में सार्वजनिक सूचना रहती है।"
            )),
            highlightBoxTitle = "उल्टा पिरामिड शैली (समाचार लेखन)",
            highlightBoxBody = "1. इंट्रो (क्या/कहाँ/कब/कौन) → 2. बॉडी (कैसे/क्यों) → 3. समापन (पृष्ठभूमि)",
            weightageMarks = 16, readMinutes = 6, sizeKb = 110, isOfflineSaved = true
        ),

        // Class 12 English Compulsory
        StudyNoteEntity(
            id = "note_c12_eng_1", subjectId = "c12_english", boardClass = 12,
            unitLabel = "Writing Skills • 10 Marks", title = "Notice, Invitation, Report & Job Application",
            subtitle = "Boxed RBSE formats scoring full marks",
            keyPointsEncoded = encodePoints(listOf(
                "Notice: Always draw a clean rectangle box, word limit 50 words, write 'NOTICE' in caps + Date + Title.",
                "Formal Invitation: Written in third person ('Mr. & Mrs. Sharma request the pleasure...'), no signature needed.",
                "Job Application: Pair a concise cover letter with a neatly aligned Bio-Data table (Name, DOB, Qualification, Experience, References).",
                "Flamingo & Vistas: Quote 1 crisp line or character trait directly in long answers to stand out."
            )),
            highlightBoxTitle = "Synthesis & Clauses Tip",
            highlightBoxBody = "People = who/whom/whose | Things = which/that | Place = where | Time = when",
            weightageMarks = 18, readMinutes = 6, sizeKb = 104, isOfflineSaved = true
        ),

        // Class 12 Geography
        StudyNoteEntity(
            id = "note_c12_geo_1", subjectId = "c12_geo", boardClass = 12,
            unitLabel = "Human Geography • 28 Marks", title = "Approaches, HDI & Primary–Quaternary Sectors",
            subtitle = "Theory 56 + Practical 30 + Internal 14 syllabus guide",
            keyPointsEncoded = encodePoints(listOf(
                "Three approaches: Environmental Determinism (nature dominates), Possibilism (human freedom), Neo-determinism (Griffith Taylor — Stop & Go).",
                "HDI (Human Development Index): Health (life expectancy), Education (schooling), Access to resources (income). Scale: 0 to 1.",
                "Economic activities: Primary (red-collar), Secondary (blue-collar), Tertiary (services), Quaternary (knowledge/IT), Quinary (gold-collar)."
            )),
            highlightBoxTitle = "World & India Map Hotlist (4 Marks)",
            highlightBoxBody = "World: Ruhr, Suez Canal, Panama Canal, Pampas, Sydney | India: Khetri, Digboi, Jamshedpur, Kandla, Kochi",
            weightageMarks = 28, readMinutes = 7, sizeKb = 136, isOfflineSaved = true
        ),
        StudyNoteEntity(
            id = "note_c12_geo_2", subjectId = "c12_geo", boardClass = 12,
            unitLabel = "India: People & Economy • 24 Marks", title = "Indira Gandhi Canal, Water & Minerals",
            subtitle = "High-yield Rajasthan & India economic geography",
            keyPointsEncoded = encodePoints(listOf(
                "Indira Gandhi Canal (Harike Barrage): Stage I (Ganganagar, Hanumangarh) & Stage II (Bikaner, Jaisalmer, Barmer).",
                "Positive impacts: Desert greening, Rabi crop rise. Challenges: Soil salinity, waterlogging.",
                "Important Rajasthan minerals: Copper (Khetri), Zinc-Lead (Zawar), Gypsum, Marble (Makrana), Lignite (Palana)."
            )),
            highlightBoxTitle = "Practical Exam Reminder (30 Marks)",
            highlightBoxBody = "Keep data tables, line/bar/pie graphs, choropleth/dot maps & GIS basics neatly indexed in your file.",
            weightageMarks = 24, readMinutes = 5, sizeKb = 118
        ),

        // Class 12 History
        StudyNoteEntity(
            id = "note_c12_his_1", subjectId = "c12_his", boardClass = 12,
            unitLabel = "Parts I–III • 75 Marks", title = "Master Chronology: Harappa to Constitution",
            subtitle = "Essential timelines, sources & map sites for RBSE 2027",
            keyPointsEncoded = encodePoints(listOf(
                "2600–1900 BCE: Mature Harappan Civilisation (Kalibangan in Rajasthan = ploughed field & fire altars).",
                "321–185 BCE: Mauryan Empire; James Prinsep deciphered Ashokan Brahmi script in 1838.",
                "1336 CE: Vijayanagara founded by Harihara & Bukka; Ain-i-Akbari compiled by Abul Fazl (1598).",
                "1857: Revolt of 1857 | 1917–42: Gandhian Era | 13 Dec 1946: Objectives Resolution | 26 Nov 1949: Constitution adopted."
            )),
            highlightBoxTitle = "India History Map (5 Marks)",
            highlightBoxBody = "Kalibangan • Sanchi • Hampi • Jhansi • Champaran • Dandi • Amritsar • Delhi",
            weightageMarks = 75, readMinutes = 8, sizeKb = 152, isOfflineSaved = true
        ),

        // Class 12 Hindi Literature
        StudyNoteEntity(
            id = "note_c12_lit_1", subjectId = "c12_hindi_lit", boardClass = 12,
            unitLabel = "काव्यशास्त्र व इतिहास • 24 अंक", title = "छंद, काव्य-गुण, अलंकार व आधुनिक काल विभाजन",
            subtitle = "कक्षा 12 हिन्दी साहित्य स्कोरिंग गाइड",
            keyPointsEncoded = encodePoints(listOf(
                "मात्रिक छंद: चौपाई (16 मात्रा), दोहा (13-11), सोरठा (11-13), गीतिका (26), हरिगीतिका (28)।",
                "काव्य-गुण: माधुर्य (श्रृंगार/करुण), ओज (वीर/रौद्र), प्रसाद (सभी रसों में सरल बोध)।",
                "आधुनिक काल क्रम: भारतेन्दु युग (1850–1900) → द्विवेदी युग (1900–1918) → छायावाद (1918–1936) → प्रगतिवाद → प्रयोगवाद → नई कविता।"
            )),
            highlightBoxTitle = "छायावाद के चार स्तंभ",
            highlightBoxBody = "जयशंकर प्रसाद • सूर्यकांत त्रिपाठी ‘निराला’ • सुमित्रानंदन पंत • महादेवी वर्मा",
            weightageMarks = 24, readMinutes = 6, sizeKb = 124, isOfflineSaved = true
        )
    )
}
