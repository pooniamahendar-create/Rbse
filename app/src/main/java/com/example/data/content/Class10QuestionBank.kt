package com.example.data.content

import com.example.data.local.PaperQuestion

data class SubjectBank(
    val mcqs: List<PaperQuestion>,
    val shortAnswers: List<PaperQuestion>,
    val longAnswers: List<PaperQuestion>,
    val writingOrApplied: List<PaperQuestion>
)

object Class10QuestionBank {

    val banks: Map<String, SubjectBank> = mapOf(
        "c10_hindi" to SubjectBank(
            mcqs = listOf(
                PaperQuestion("1", "A", "MCQ", 1, "सूरदास के अनुसार गोपियों ने अपने मन की स्थिति की तुलना किस पक्षी से की है?", listOf("क) कोयल", "ख) हारिल", "ग) मयूर", "घ) चकोर"), "ख) हारिल — क्योंकि हारिल पक्षी अपने पंजों में लकड़ी थामे रहता है, वैसे ही गोपियों ने श्रीकृष्ण को मन से पकड़ा है।", "1 अंक सही विकल्प हेतु"),
                PaperQuestion("2", "A", "MCQ", 1, "'नेताजी का चश्मा' पाठ में हालदार साहब को कौन-सी बात बार-बार कौतुक में डालती थी?", listOf("क) मूर्ति की ऊँचाई", "ख) बदलता हुआ चश्मा", "ग) कस्बे का बाज़ार", "घ) चौराहे का नाम"), "ख) बदलता हुआ चश्मा — संगमरमर की मूर्ति पर हर बार अलग असली चश्मा देख हालदार साहब चकित हो जाते थे।"),
                PaperQuestion("3", "A", "MCQ", 1, "'राम-लक्ष्मण-परशुराम संवाद' किस प्रसिद्ध ग्रंथ से लिया गया है?", listOf("क) विनय पत्रिका", "ख) रामचरितमानस", "ग) कवितावली", "घ) गीतावली"), "ख) रामचरितमानस (बालकांड) — रचयिता गोस्वामी तुलसीदास।"),
                PaperQuestion("4", "A", "MCQ", 1, "जिस वाक्य में एक कर्ता और एक क्रिया हो, उसे क्या कहते हैं?", listOf("क) मिश्र वाक्य", "ख) संयुक्त वाक्य", "ग) सरल वाक्य", "घ) प्रश्नवाचक वाक्य"), "ग) सरल वाक्य (साधारण वाक्य)।"),
                PaperQuestion("5", "A", "MCQ", 1, "‘पीताम्बर’ शब्द में कौन-सा समास है जब इसका अर्थ ‘पीला है वस्त्र जिसका अर्थात् श्रीकृष्ण’ हो?", listOf("क) द्वंद्व", "ख) बहुव्रीहि", "ग) द्विगु", "घ) अव्ययीभाव"), "ख) बहुव्रीहि समास — जहाँ दोनों पद मिलकर किसी तीसरे विशेष अर्थ की ओर संकेत करें।"),
                PaperQuestion("6", "A", "MCQ", 1, "‘माता का अँचल’ पाठ के लेखक कौन हैं?", listOf("क) शिवपूजन सहाय", "ख) कमलेश्वर", "ग) मधु कांकरिया", "घ) यशपाल"), "क) शिवपूजन सहाय।"),
                PaperQuestion("7", "A", "MCQ", 1, "‘अट नहीं रही है’ कविता में किस ऋतु की मादकता का वर्णन किया गया है?", listOf("क) वर्षा", "ख) फागुन (वसंत)", "ग) शरद", "घ) ग्रीष्म"), "ख) फागुन — निराला जी ने फागुन मास की प्राकृतिक शोभा का चित्रण किया है।"),
                PaperQuestion("8", "A", "MCQ", 1, "‘बालगोबिन भगत’ की प्रभातियाँ किस माह से आरंभ होती थीं?", listOf("क) चैत्र", "ख) कार्तिक", "ग) सावन", "घ) माघ"), "ख) कार्तिक मास से फाल्गुन तक।"),
                PaperQuestion("9", "A", "MCQ", 1, "‘लखनवी अंदाज़’ पाठ में नवाब साहब ने खीरे के साथ क्या किया?", listOf("क) पूरा खा लिया", "ख) लेखक को दे दिया", "ग) सूँघकर खिड़की से बाहर फेंक दिया", "घ) रख लिया"), "ग) सूँघकर खिड़की से बाहर फेंक दिया — यह उनकी सामंती दिखावे की प्रवृत्ति को दर्शाता है।"),
                PaperQuestion("10", "A", "MCQ", 1, "‘आँख का तारा होना’ मुहावरे का सही अर्थ क्या है?", listOf("क) बहुत क्रोधित होना", "ख) अत्यंत प्यारा होना", "ग) दूर भाग जाना", "घ) धोखा देना"), "ख) अत्यंत प्यारा होना।"),
                PaperQuestion("11", "A", "MCQ", 1, "‘साना-साना हाथ जोड़ि’ यात्रा वृतांत में किस राज्य की सुंदरता का वर्णन है?", listOf("क) हिमाचल", "ख) उत्तराखंड", "ग) सिक्किम", "घ) असम"), "ग) सिक्किम (गंगटोक, यूमथांग व कटाओ)।"),
                PaperQuestion("12", "A", "MCQ", 1, "उपसर्ग शब्द के किस भाग में जुड़ते हैं?", listOf("क) प्रारंभ में", "ख) अंत में", "ग) मध्य में", "घ) कहीं भी"), "क) प्रारंभ में (जैसे: प्र + हार = प्रहार)।")
            ),
            shortAnswers = listOf(
                PaperQuestion("1", "B", "Short", 2, "कैप्टन चश्मेवाले को देशभक्त क्यों कहा गया है? अपने शब्दों में स्पष्ट कीजिए।", answerKey = "कैप्टन यद्यपि स्वतंत्रता सेनानी नहीं था, फिर भी उसमें देशभक्तों के प्रति अपार सम्मान था। वह बिना चश्मे की नेताजी की मूर्ति को अपमानजनक मानकर अपने सीमित संसाधनों से उस पर चश्मा लगा देता था।", markingHint = "देशप्रेम + त्याग भाव = 2 अंक"),
                PaperQuestion("2", "B", "Short", 2, "परशुराम के क्रोध करने पर लक्ष्मण ने धनुष टूट जाने के कौन-कौन से तर्क दिए?", answerKey = "लक्ष्मण ने कहा कि बचपन में उन्होंने कई छोटी-छोटी धनुहियाँ तोड़ीं तब क्रोध नहीं हुआ। यह धनुष तो पुराना व जीर्ण था, जो श्रीराम के मात्र छूने से ही टूट गया।", markingHint = "कम से कम 2 तर्क स्पष्ट लिखें"),
                PaperQuestion("3", "B", "Short", 2, "संधि की परिभाषा देते हुए स्वर संधि के किन्हीं दो भेदों के नाम उदाहरण सहित लिखिए।", answerKey = "दो निकटवर्ती वर्णों के मेल से उत्पन्न विकार को संधि कहते हैं। (1) दीर्घ संधि: विद्या + आलय = विद्यालय। (2) गुण संधि: देव + इंद्र = देवेंद्र।"),
                PaperQuestion("4", "B", "Short", 2, "गोपियों ने उद्धव से योग की शिक्षा कैसे लोगों को देने की बात कही है?", answerKey = "गोपियों ने कहा कि योग की शिक्षा ऐसे लोगों को देनी चाहिए जिनका मन चंचल हो (चकरी के समान घूमता हो)। हमारा मन तो एकनिष्ठ होकर श्रीकृष्ण में लीन है।"),
                PaperQuestion("5", "B", "Short", 2, "लेखक को ‘नौबतखाने में इबादत’ पाठ में बिस्मिल्लाह खाँ की किन बातों ने प्रभावित किया?", answerKey = "खाँ साहब की सादगी, सच्ची कला-साधना, गंगा-जमुनी तहजीब, काशी विश्वनाथ के प्रति श्रद्धा और 80 वर्ष की आयु में भी ‘सच्चे सुर’ के लिए की जाने वाली प्रार्थना।"),
                PaperQuestion("6", "B", "Short", 2, "‘छाया मत छूना’ / ‘उत्साह’ कविता में कवि बादल से किस बात का आह्वान करते हैं?", answerKey = "‘उत्साह’ कविता में कवि निराला बादल से गरजकर नवचेतना, उत्साह और पौरुष का संचार करने तथा पीड़ित जन की आकांक्षाओं को पूर्ण करने का आह्वान करते हैं।")
            ),
            longAnswers = listOf(
                PaperQuestion("1", "C", "Long", 4, "‘बालगोबिन भगत’ की किन विशेषताओं के कारण उन्हें गृहस्थ होते हुए भी संन्यासी कहा गया है? विस्तार से लिखिए।", answerKey = "1. कबीर को साहब मानना और उन्हीं के आदेशों पर चलना।\n2. किसी भी वस्तु को बिना पूछे न छूना व झूठ से परहेज़।\n3. अपनी खेती की उपज पहले कबीर मठ में अर्पित करना।\n4. पुत्र की मृत्यु पर शोक के बजाय आत्मा-परमात्मा मिलन के गीत गाना और पतोहू का पुनर्विवाह करवाना।", markingHint = "4 बिंदु स्पष्ट उदाहरण सहित = 4 अंक"),
                PaperQuestion("2", "C", "Long", 4, "‘साना-साना हाथ जोड़ि’ पाठ के आधार पर बताइए कि पहाड़ी महिलाओं का जीवन कितना संघर्षपूर्ण होता है?", answerKey = "पहाड़ी स्त्रियाँ पीठ पर बंधी डोको (टोकरी) में बच्चों को लेकर पत्थर तोड़ती हैं, दुर्गम मार्गों पर लकड़ी-चारा लाती हैं और कठिन ठंड में परिवार का भरण-पोषण करती हैं। लेखिका को ये दृश्य देखकर समाज के ऋण का बोध हुआ।"),
                PaperQuestion("3", "C", "Long", 4, "‘एक कहानी यह भी’ में लेखिका मन्नू भंडारी के पिता के अंतर्विरोधों का वर्णन कीजिए।", answerKey = "पिता एक ओर स्त्रियों की शिक्षा और राजनीतिक चेतना के समर्थक थे, तो दूसरी ओर वे मन्नू के बाहर निकलकर आंदोलन करने से नाराज़ होते थे। वे यश की कामना तो रखते थे परंतु सामाजिक रूढ़ियों के दबाव में भी रहते थे।")
            ),
            writingOrApplied = listOf(
                PaperQuestion("1", "D", "Writing / Map", 6, "निम्नलिखित में से किसी एक विषय पर लगभग 300 शब्दों में सारगर्भित निबंध लिखिए: (अ) राजस्थान की लोक संस्कृति और पर्यटन (ब) डिजिटल शिक्षा: अवसर और चुनौतियाँ (स) पर्यावरण संरक्षण में विद्यार्थियों की भूमिका।", answerKey = "मूल्यांकन बिंदु: प्रस्तावना (1 अंक), विषय-वस्तु व तार्किक विस्तार (3 अंक), भाषा-शैली व शुद्धता (1 अंक), उपसंहार (1 अंक)।"),
                PaperQuestion("2", "D", "Writing / Map", 4, "स्वयं को राजकीय उच्च माध्यमिक विद्यालय, जयपुर का विद्यार्थी मानकर प्रधानाचार्य को विद्यालय में पुस्तकालय व्यवस्था सुधारने हेतु प्रार्थना-पत्र लिखिए अथवा क्षेत्र के जिलाधिकारी को अनियमित जलापूर्ति के विषय में शिकायत पत्र लिखिए।", answerKey = "संबोधन व पता (1 अंक), मुख्य विषय-वस्तु संक्षिप्त व औपचारिक (2 अंक), समापन व हस्ताक्षर (1 अंक)।")
            )
        ),

        "c10_english" to SubjectBank(
            mcqs = listOf(
                PaperQuestion("1", "A", "MCQ", 1, "In 'A Letter to God', what did Lencho compare the big raindrops to?", listOf("a) Silver coins", "b) Ten-cent pieces", "c) Diamonds", "d) Pearls"), "b) Ten-cent pieces (new coins); smaller ones to five-cent pieces."),
                PaperQuestion("2", "A", "MCQ", 1, "According to Nelson Mandela, what are a man's 'twin obligations'?", listOf("a) Wealth and fame", "b) Family and community/country", "c) Power and education", "d) Work and rest"), "b) Obligations to his family and to his people/country."),
                PaperQuestion("3", "A", "MCQ", 1, "Choose the correct tense: 'The train ______ before we reached the station.'", listOf("a) leaves", "b) left", "c) had left", "d) will leave"), "c) had left — Past Perfect is used for the earlier of two past actions."),
                PaperQuestion("4", "A", "MCQ", 1, "Change into passive voice: 'She writes a neat letter.'", listOf("a) A neat letter is written by her.", "b) A neat letter was written by her.", "c) A neat letter has been written by her.", "d) A neat letter is writing by her."), "a) A neat letter is written by her."),
                PaperQuestion("5", "A", "MCQ", 1, "What was the name of the young seagull's problem in 'His First Flight'?", listOf("a) Hunger", "b) Fear of flying", "c) Hurt wing", "d) Heavy rain"), "b) Fear of flying — he believed his wings would never support him."),
                PaperQuestion("6", "A", "MCQ", 1, "Who was the author of 'The Diary of a Young Girl'?", listOf("a) Anne Frank", "b) Wanda Petronski", "c) Emily Dickinson", "d) Carolyn Wells"), "a) Anne Frank (named her diary 'Kitty')."),
                PaperQuestion("7", "A", "MCQ", 1, "Select the correct modal: 'Students ______ respect their teachers.'", listOf("a) might", "b) should", "c) could", "d) would"), "b) should — expresses moral duty/advice."),
                PaperQuestion("8", "A", "MCQ", 1, "Who was Tricki in 'A Triumph of Surgery'?", listOf("a) A parrot", "b) A pampered dog", "c) A stray cat", "d) A horse"), "b) A pampered dog belonging to Mrs. Pumphrey."),
                PaperQuestion("9", "A", "MCQ", 1, "What was Hari Singh's real motive when he befriended Anil?", listOf("a) To learn cooking", "b) To rob him", "c) To study science", "d) To travel"), "b) To rob him — Anil's trust later transformed him."),
                PaperQuestion("10", "A", "MCQ", 1, "Convert into Indirect Speech: He said, 'I am reading now.'", listOf("a) He said that he was reading then.", "b) He said that he is reading now.", "c) He told that he reads then.", "d) He said he read then."), "a) He said that he was reading then."),
                PaperQuestion("11", "A", "MCQ", 1, "In 'Dust of Snow', which tree shook snow onto the poet?", listOf("a) Oak", "b) Banyan", "c) Hemlock", "d) Pine"), "c) Hemlock tree — shook down by a crow."),
                PaperQuestion("12", "A", "MCQ", 1, "Subject-verb concord: 'Either Ravi or his friends ______ coming today.'", listOf("a) is", "b) are", "c) was", "d) has"), "b) are — with 'either...or', the verb agrees with the nearer subject 'friends'.")
            ),
            shortAnswers = listOf(
                PaperQuestion("1", "B", "Short", 2, "How did the postmaster help Lencho without shaking his faith in God?", answerKey = "The postmaster collected money from his employees, friends, and contributed part of his own salary. He sent 70 pesos in an envelope signed simply 'God'."),
                PaperQuestion("2", "B", "Short", 2, "Why did Anne Frank decide to keep a diary?", answerKey = "Anne felt she had no true confidant despite having loving parents and friends. She believed 'paper has more patience than people'."),
                PaperQuestion("3", "B", "Short", 2, "What transformation does Bholi undergo at the end of the story?", answerKey = "Encouraged by her schoolteacher, timid Bholi gains self-respect and courage. She boldly refuses to marry the greedy Bishamber and resolves to serve her parents and teach."),
                PaperQuestion("4", "B", "Short", 2, "Explain the central message of the poem 'Fire and Ice' by Robert Frost.", answerKey = "Frost compares human desire (fire) and hatred/indifference (ice), warning that either extreme passion or cold apathy is powerful enough to destroy the world."),
                PaperQuestion("5", "B", "Short", 2, "Why was Matilda Loisel unhappy even after borrowing the necklace?", answerKey = "After losing the necklace at the ball, Matilda and her husband borrowed heavily to replace it and lived ten years of harsh poverty before learning it was imitation."),
                PaperQuestion("6", "B", "Short", 2, "Fill in the correct form of verbs: (a) Water ______ (boil) at 100°C. (b) She ______ (live) in Ajmer since 2020.", answerKey = "(a) boils (universal scientific truth). (b) has been living (action started in past continuing to present with 'since').")
            ),
            longAnswers = listOf(
                PaperQuestion("1", "C", "Long", 4, "Describe Valli's bus journey and what lesson she learns about life and death.", answerKey = "Eight-year-old Valli carefully saved 60 paise to ride the town bus independently. Excited by the sights, she noticed a young cow running playfully ahead. On the return trip, seeing the same cow lying dead by the road deeply sobered her and revealed the fragile reality of life."),
                PaperQuestion("2", "C", "Long", 4, "How did Richard Ebright's mother play a vital role in making him a great scientist?", answerKey = "His mother bought him telescopes, microscopes, cameras, and 'The Travels of Monarch X'. She took him on trips, encouraged his curiosity, and constantly gave him learning tasks after his father passed away."),
                PaperQuestion("3", "C", "Long", 4, "Compare the life of the tiger in the cage with the tiger in the wild in 'A Tiger in the Zoo'.", answerKey = "In the zoo, the tiger stalks silently behind concrete bars ignoring visitors and staring helplessly at stars. In the wild, he glides freely through long grass, hides near water holes, and terrorises the village with his mighty roar.")
            ),
            writingOrApplied = listOf(
                PaperQuestion("1", "D", "Writing / Map", 5, "You are Aarav/Ananya living in Jodhpur. Write a formal letter to the Editor of a local newspaper drawing attention to the poor condition of streetlights in your colony. OR Write an email to your Principal requesting an extra coaching class in Mathematics.", answerKey = "Format (Sender address, date, receiver, subject, salutation) = 1.5M, Content & accuracy = 2.5M, Tone & closing = 1M."),
                PaperQuestion("2", "D", "Writing / Map", 4, "Write a short story in about 80 words using the outline: A hungry fox... sees a crow... piece of cheese... praises voice... cheese falls... runs away. Give a suitable title and moral.", answerKey = "Title: The Clever Fox & The Foolish Crow. Moral: Beware of false flatterers. Coherent past-tense narrative = 4M.")
            )
        ),

        "c10_maths" to SubjectBank(
            mcqs = listOf(
                PaperQuestion("1", "A", "MCQ", 1, "HCF of 12, 15 and 21 using prime factorisation is:", listOf("a) 2", "b) 3", "c) 5", "d) 420"), "b) 3 — 12=2²×3, 15=3×5, 21=3×7. Common lowest power prime = 3."),
                PaperQuestion("2", "A", "MCQ", 1, "If α and β are zeroes of x² - 5x + 6, then α + β equals:", listOf("a) 6", "b) -5", "c) 5", "d) -6"), "c) 5 — Sum of zeroes = -b/a = -(-5)/1 = 5."),
                PaperQuestion("3", "A", "MCQ", 1, "The discriminant of quadratic equation 2x² - 4x + 3 = 0 is:", listOf("a) -8", "b) 8", "c) 16", "d) 0"), "a) -8 — D = b² - 4ac = (-4)² - 4(2)(3) = 16 - 24 = -8 (no real roots)."),
                PaperQuestion("4", "A", "MCQ", 1, "The 10th term of the AP: 2, 7, 12, ... is:", listOf("a) 42", "b) 45", "c) 47", "d) 52"), "c) 47 — a₁₀ = a + 9d = 2 + 9(5) = 47."),
                PaperQuestion("5", "A", "MCQ", 1, "The distance of point P(3, 4) from the origin O(0, 0) is:", listOf("a) 3 units", "b) 4 units", "c) 5 units", "d) 7 units"), "c) 5 units — √(3² + 4²) = √25 = 5."),
                PaperQuestion("6", "A", "MCQ", 1, "Value of 2 tan 30° / (1 + tan² 30°) is equal to:", listOf("a) sin 60°", "b) cos 60°", "c) tan 60°", "d) sin 30°"), "a) sin 60° — (2/√3) / (4/3) = √3/2 = sin 60°."),
                PaperQuestion("7", "A", "MCQ", 1, "How many tangents can a circle have in total?", listOf("a) 1", "b) 2", "c) 4", "d) Infinitely many"), "d) Infinitely many (at most 2 parallel tangents at a time)."),
                PaperQuestion("8", "A", "MCQ", 1, "Area of a sector of circle with radius r and angle θ (in degrees) is:", listOf("a) (θ/360) × 2πr", "b) (θ/360) × πr²", "c) (θ/180) × πr²", "d) πr²h"), "b) (θ/360) × πr²."),
                PaperQuestion("9", "A", "MCQ", 1, "Which of the following cannot be the probability of an event?", listOf("a) 2/3", "b) 0.7", "c) 15%", "d) -1.5"), "d) -1.5 — Probability always satisfies 0 ≤ P(E) ≤ 1."),
                PaperQuestion("10", "A", "MCQ", 1, "Empirical relation between Mean, Median and Mode is:", listOf("a) Mode = 3 Median - 2 Mean", "b) Mode = 2 Median - 3 Mean", "c) Mean = 3 Median - Mode", "d) Median = Mode + Mean"), "a) Mode = 3 Median - 2 Mean."),
                PaperQuestion("11", "A", "MCQ", 1, "If sin A = 3/5, then cos A is:", listOf("a) 3/4", "b) 4/5", "c) 5/4", "d) 4/3"), "b) 4/5 — cos A = √(1 - sin²A) = √(1 - 9/25) = √(16/25) = 4/5."),
                PaperQuestion("12", "A", "MCQ", 1, "Volume of a cone of radius r and height h is:", listOf("a) πr²h", "b) (1/3)πr²h", "c) (2/3)πr³", "d) (4/3)πr³"), "b) (1/3)πr²h.")
            ),
            shortAnswers = listOf(
                PaperQuestion("1", "B", "Short", 2, "Prove that √5 is an irrational number.", answerKey = "Assume √5 = a/b (coprime integers, b≠0). Squaring: 5b² = a² ⇒ 5 divides a ⇒ a = 5c. Then 5b² = 25c² ⇒ b² = 5c² ⇒ 5 divides b. Contradiction to coprime assumption. Hence √5 is irrational.", markingHint = "Step-marking: Assumption 0.5M, Divisibility 1M, Contradiction 0.5M"),
                PaperQuestion("2", "B", "Short", 2, "Find the zeroes of quadratic polynomial x² + 7x + 10 and verify the relation with coefficients.", answerKey = "x² + 5x + 2x + 10 = (x+5)(x+2) = 0 ⇒ zeroes are -5, -2. Sum = -7 = -b/a; Product = 10 = c/a."),
                PaperQuestion("3", "B", "Short", 2, "Find the coordinates of the point which divides the join of (-1, 7) and (4, -3) in ratio 2:3.", answerKey = "x = (2×4 + 3×(-1))/(2+3) = 5/5 = 1; y = (2×(-3) + 3×7)/5 = 15/5 = 3. Point = (1, 3)."),
                PaperQuestion("4", "B", "Short", 2, "A die is thrown once. Find the probability of getting: (i) a prime number (ii) an odd number.", answerKey = "Sample space = {1,2,3,4,5,6}. (i) Primes {2,3,5} ⇒ 3/6 = 1/2. (ii) Odd {1,3,5} ⇒ 3/6 = 1/2."),
                PaperQuestion("5", "B", "Short", 2, "Prove that the lengths of tangents drawn from an external point to a circle are equal.", answerKey = "Join OP, OA, OB. In ΔOAP & ΔOBP: ∠OAP = ∠OBP = 90° (radius ⊥ tangent), OA = OB (radii), OP common. By RHS congruence, ΔOAP ≅ ΔOBP ⇒ AP = BP."),
                PaperQuestion("6", "B", "Short", 2, "Evaluate: (sin 30° + tan 45° - cosec 60°) / (sec 30° + cos 60° + cot 45°).", answerKey = "Numerator: (1/2 + 1 - 2/√3) = (3√3 - 4)/(2√3). Denominator: (2/√3 + 1/2 + 1) = (3√3 + 4)/(2√3). Rationalising gives (43 - 24√3)/11.")
            ),
            longAnswers = listOf(
                PaperQuestion("1", "C", "Long", 4, "State and prove the Basic Proportionality Theorem (Thales Theorem).", answerKey = "If a line is drawn parallel to one side of a triangle intersecting the other two sides in distinct points, the other two sides are divided in the same ratio. Proof via area ratios: ar(ADE)/ar(BDE) = AD/DB and ar(ADE)/ar(CED) = AE/EC; since ΔBDE and ΔCED lie on same base DE between parallels DE∥BC, their areas are equal ⇒ AD/DB = AE/EC."),
                PaperQuestion("2", "C", "Long", 4, "From a point on the ground, the angles of elevation of the bottom and top of a transmission tower fixed at the top of a 20 m high building are 45° and 60° respectively. Find the height of the tower.", answerKey = "Building h = 20m. tan 45° = 20/x ⇒ x = 20m. tan 60° = (20+H)/20 ⇒ 20√3 = 20 + H ⇒ H = 20(√3 - 1) ≈ 14.64 m."),
                PaperQuestion("3", "C", "Long", 4, "A solid toy is in the form of a hemisphere surmounted by a right circular cone. Height of cone is 2 cm and base diameter is 4 cm. Find the volume of the toy (π = 3.14).", answerKey = "Radius r = 2 cm, h = 2 cm. V = (1/3)πr²h + (2/3)πr³ = (1/3)(3.14)(4)(2) + (2/3)(3.14)(8) = (3.14)(8) = 25.12 cm³.")
            ),
            writingOrApplied = listOf(
                PaperQuestion("1", "D", "Writing / Map", 4, "The following distribution shows marks of 40 students: 0–10(3), 10–20(5), 20–30(9), 30–40(12), 40–50(7), 50–60(4). Find the Median and Mode.", answerKey = "N/2 = 20 ⇒ Median class 30–40 (cf=17, f=12, h=10). Median = 30 + ((20-17)/12)×10 = 32.5. Modal class 30–40 (f₁=12, f₀=9, f₂=7). Mode = 30 + ((12-9)/(24-9-7))×10 = 30 + 3.75 = 33.75."),
                PaperQuestion("2", "D", "Writing / Map", 4, "Solve graphically the pair of linear equations: x + y = 7 and x - y = 1. Also shade the triangle formed with the x-axis.", answerKey = "Line 1 points: (0,7), (7,0), (4,3). Line 2 points: (1,0), (0,-1), (4,3). Unique intersection solution: x = 4, y = 3. Triangle vertices: (1,0), (7,0), (4,3); Area = ½ × 6 × 3 = 9 sq. units.")
            )
        ),

        "c10_science" to SubjectBank(
            mcqs = listOf(
                PaperQuestion("1", "A", "MCQ", 1, "Which reaction is represented by: CaO(s) + H₂O(l) → Ca(OH)₂(aq) + Heat?", listOf("a) Decomposition", "b) Exothermic Combination", "c) Displacement", "d) Neutralisation"), "b) Exothermic Combination reaction."),
                PaperQuestion("2", "A", "MCQ", 1, "pH of a neutral aqueous solution at 25°C is:", listOf("a) 0", "b) 5", "c) 7", "d) 14"), "c) 7 (Acidic < 7, Basic > 7)."),
                PaperQuestion("3", "A", "MCQ", 1, "Which non-metal is liquid at room temperature?", listOf("a) Mercury", "b) Bromine", "c) Iodine", "d) Carbon"), "b) Bromine (Mercury is a liquid metal)."),
                PaperQuestion("4", "A", "MCQ", 1, "Functional group present in ethanoic acid (CH₃COOH) is:", listOf("a) Alcohol (-OH)", "b) Aldehyde (-CHO)", "c) Ketone (>C=O)", "d) Carboxylic acid (-COOH)"), "d) Carboxylic acid (-COOH)."),
                PaperQuestion("5", "A", "MCQ", 1, "The breakdown of pyruvate to give CO₂, water and energy takes place in:", listOf("a) Cytoplasm", "b) Mitochondria", "c) Chloroplast", "d) Nucleus"), "b) Mitochondria (aerobic respiration)."),
                PaperQuestion("6", "A", "MCQ", 1, "The gap between two consecutive neurons is called:", listOf("a) Dendrite", "b) Synapse", "c) Axon", "d) Impulse"), "b) Synapse."),
                PaperQuestion("7", "A", "MCQ", 1, "SI unit of electrical resistance is:", listOf("a) Ampere", "b) Volt", "c) Ohm (Ω)", "d) Watt"), "c) Ohm (Ω) = Volt / Ampere."),
                PaperQuestion("8", "A", "MCQ", 1, "Which mirror is commonly used as a rear-view mirror in vehicles?", listOf("a) Plane mirror", "b) Concave mirror", "c) Convex mirror", "d) Cylindrical mirror"), "c) Convex mirror — gives erect, diminished image with a wider field of view."),
                PaperQuestion("9", "A", "MCQ", 1, "Myopia (short-sightedness) is corrected using a:", listOf("a) Convex lens", "b) Concave lens", "c) Bifocal lens", "d) Glass slab"), "b) Concave (diverging) lens of suitable negative power."),
                PaperQuestion("10", "A", "MCQ", 1, "Which gas is primarily responsible for depletion of the ozone layer?", listOf("a) Oxygen", "b) Nitrogen", "c) CFCs", "d) Argon"), "c) Chlorofluorocarbons (CFCs)."),
                PaperQuestion("11", "A", "MCQ", 1, "In Mendel's monohybrid cross, the F₂ phenotypic ratio is:", listOf("a) 1:2:1", "b) 3:1", "c) 9:3:3:1", "d) 2:1"), "b) 3:1 (Tall : Dwarf). Genotypic ratio is 1:2:1."),
                PaperQuestion("12", "A", "MCQ", 1, "According to Ohm's Law, at constant temperature V is directly proportional to:", listOf("a) I", "b) 1/I", "c) I²", "d) √I"), "a) I (V = I × R).")
            ),
            shortAnswers = listOf(
                PaperQuestion("1", "B", "Short", 2, "What is a balanced chemical equation? Balance: Fe + H₂O → Fe₃O₄ + H₂", answerKey = "An equation with equal atoms of each element on both sides (Law of Conservation of Mass). Balanced: 3Fe(s) + 4H₂O(g) → Fe₃O₄(s) + 4H₂(g)."),
                PaperQuestion("2", "B", "Short", 2, "Write the chemical formula and two uses of Bleaching Powder.", answerKey = "Formula: CaOCl₂ (Calcium oxychloride). Uses: (1) Disinfecting drinking water, (2) Bleaching cotton/linen in textile industry."),
                PaperQuestion("3", "B", "Short", 2, "State the role of hydrochloric acid and mucus in the human stomach.", answerKey = "HCl creates an acidic medium activating pepsin for protein digestion and kills harmful microbes. Mucus protects the inner lining of the stomach from acid corrosion."),
                PaperQuestion("4", "B", "Short", 2, "Draw/explain the difference between homologous and analogous characteristics or dominant vs recessive traits.", answerKey = "Dominant trait expresses itself even in heterozygous (Tt) condition; recessive trait expresses only when both alleles are homozygous recessive (tt)."),
                PaperQuestion("5", "B", "Short", 2, "An object is placed at 20 cm from a convex lens of focal length 10 cm. Find image distance and nature.", answerKey = "u = -20cm, f = +10cm. 1/v - 1/u = 1/f ⇒ 1/v = 1/10 - 1/20 = 1/20 ⇒ v = +20cm. Nature: Real, inverted, same size (at 2F₂)."),
                PaperQuestion("6", "B", "Short", 2, "State Fleming's Left-Hand Rule for force on a current-carrying conductor.", answerKey = "Stretch thumb, forefinger, and middle finger mutually perpendicular: Forefinger = Magnetic Field (B), Middle finger = Current (I), Thumb = Force / Motion (F).")
            ),
            longAnswers = listOf(
                PaperQuestion("1", "C", "Long", 4, "Explain the cleansing action of soaps with the help of micelle formation.", answerKey = "Soap molecules have a hydrophilic ionic head (water-loving) and a hydrophobic hydrocarbon tail (oil-loving). In water, tails trap oily dirt inside while heads face outward forming a spherical micelle. On rinsing, micelles detach dirt easily as an emulsion."),
                PaperQuestion("2", "C", "Long", 4, "Explain double circulation of blood in human beings and why it is necessary.", answerKey = "Blood passes through the heart twice during one complete cycle: (1) Pulmonary circulation (heart → lungs → heart) for oxygenation. (2) Systemic circulation (heart → body → heart). Separates oxygenated & deoxygenated blood ensuring high energy supply needed by warm-blooded mammals."),
                PaperQuestion("3", "C", "Long", 4, "Derive the formula for equivalent resistance of three resistors R₁, R₂, R₃ connected in parallel.", answerKey = "In parallel, potential difference V is identical across each resistor while total current I = I₁ + I₂ + I₃. By Ohm's law: V/Rp = V/R₁ + V/R₂ + V/R₃ ⇒ 1/Rp = 1/R₁ + 1/R₂ + 1/R₃.")
            ),
            writingOrApplied = listOf(
                PaperQuestion("1", "D", "Writing / Map", 4, "Diagram & Labelling Task: Describe the human excretory system naming four parts and explain how a nephron filters urine.", answerKey = "Key parts: Pair of kidneys, ureters, urinary bladder, urethra. Nephron steps: Glomerular filtration (Bowman's capsule), selective tubular reabsorption (glucose, salts, water), and tubular secretion."),
                PaperQuestion("2", "D", "Writing / Map", 4, "Draw a neat ray diagram for image formation by a concave mirror when an object is placed between Pole (P) and Focus (F). State position, size, and nature.", answerKey = "Image forms behind the mirror, Virtual, Erect, and Magnified. This property makes concave mirrors ideal as shaving/dentist mirrors.")
            )
        ),

        "c10_social" to SubjectBank(
            mcqs = listOf(
                PaperQuestion("1", "A", "MCQ", 1, "Who said, 'When France sneezes, the rest of Europe catches cold'?", listOf("a) Napoleon", "b) Mazzini", "c) Metternich", "d) Bismarck"), "c) Duke Metternich (Austrian Chancellor)."),
                PaperQuestion("2", "A", "MCQ", 1, "In which year did Mahatma Gandhi launch the Dandi Salt March?", listOf("a) 1920", "b) 1930", "c) 1942", "d) 1919"), "b) 1930 (12 March 1930 — Civil Disobedience Movement)."),
                PaperQuestion("3", "A", "MCQ", 1, "Which soil is ideal for growing cotton (also called Regur soil)?", listOf("a) Alluvial soil", "b) Black soil", "c) Laterite soil", "d) Arid soil"), "b) Black soil (Deccan trap region)."),
                PaperQuestion("4", "A", "MCQ", 1, "Which is the largest public sector mineral/energy example of water storage in Rajasthan/India?", listOf("a) Bhakra Nangal", "b) Hirakud", "c) Tehri", "d) Sardar Sarovar"), "a) Bhakra Nangal (on Satluj) — Note: Rajasthan canal (Indira Gandhi Nahar) brings water to Thar desert."),
                PaperQuestion("5", "A", "MCQ", 1, "Power sharing among Legislature, Executive and Judiciary is called:", listOf("a) Vertical division", "b) Horizontal distribution", "c) Federalism", "d) Coalition"), "b) Horizontal distribution (system of checks and balances)."),
                PaperQuestion("6", "A", "MCQ", 1, "Which sector contributes the largest share to India's GDP currently?", listOf("a) Primary", "b) Secondary", "c) Tertiary (Service)", "d) Unorganised only"), "c) Tertiary (Service) sector."),
                PaperQuestion("7", "A", "MCQ", 1, "Who invented the printing press in Europe around 1448?", listOf("a) Marco Polo", "b) Johann Gutenberg", "c) Martin Luther", "d) James Watt"), "b) Johann Gutenberg."),
                PaperQuestion("8", "A", "MCQ", 1, "Which Indian institution issues currency notes on behalf of the Central Government?", listOf("a) SBI", "b) RBI", "c) SEBI", "d) NABARD"), "b) Reserve Bank of India (RBI)."),
                PaperQuestion("9", "A", "MCQ", 1, "What is the main indicator used by UNDP to compare countries in HDI?", listOf("a) Only income", "b) Income, education & life expectancy", "c) Population size", "d) Military power"), "b) Per capita income, education (schooling years) & health (life expectancy)."),
                PaperQuestion("10", "A", "MCQ", 1, "Which of the following is a Rabi crop?", listOf("a) Rice", "b) Maize", "c) Wheat", "d) Cotton"), "c) Wheat (sown in winter, harvested in spring)."),
                PaperQuestion("11", "A", "MCQ", 1, "Which constitutional amendment strengthened Panchayati Raj in India in 1992?", listOf("a) 42nd", "b) 73rd", "c) 86th", "d) 91st"), "b) 73rd Constitutional Amendment Act, 1992."),
                PaperQuestion("12", "A", "MCQ", 1, "Removing barriers or restrictions set by the government on foreign trade is called:", listOf("a) Privatisation", "b) Liberalisation", "c) Nationalisation", "d) Urbanisation"), "b) Liberalisation.")
            ),
            shortAnswers = listOf(
                PaperQuestion("1", "B", "Short", 2, "What was the main objective of the Poona Pact (1932)?", answerKey = "Signed between Mahatma Gandhi and Dr. B.R. Ambedkar, it gave reserved seats to Depressed Classes (Scheduled Castes) within general electorates instead of separate electorates."),
                PaperQuestion("2", "B", "Short", 2, "Define Sustainable Development and state why resource planning is vital in India.", answerKey = "Development that meets present needs without compromising future generations or harming the environment. Planning balances regional disparities (e.g., mineral-rich Jharkhand vs arid Rajasthan)."),
                PaperQuestion("3", "B", "Short", 2, "Differentiate between Formal and Informal sources of credit in India.", answerKey = "Formal: Banks & cooperatives supervised by RBI with low, fixed interest. Informal: Moneylenders, traders with high interest and no regulatory supervision."),
                PaperQuestion("4", "B", "Short", 2, "Mention any two major challenges faced by political parties in a democracy.", answerKey = "Lack of internal democracy, dynastic succession, growing role of money and muscle power, and lack of meaningful policy choices."),
                PaperQuestion("5", "B", "Short", 2, "What is rainwater harvesting? Mention one traditional method used in Rajasthan.", answerKey = "Capturing and storing rainwater locally for recharge and use. Traditional Rajasthan methods: Tanka (underground tank), Khadin (Jaisalmer), Johad (Alwar)."),
                PaperQuestion("6", "B", "Short", 2, "Explain the concept of Disguised Unemployment with a rural example.", answerKey = "When more workers are employed than actually needed, so marginal productivity of extra workers is zero (e.g., 7 family members working on a small farm needing only 4).")
            ),
            longAnswers = listOf(
                PaperQuestion("1", "C", "Long", 4, "Describe the process of Unification of Germany under Otto von Bismarck.", answerKey = "After failure of the 1848 Frankfurt Parliament, Prussia took leadership. Chief Minister Bismarck used 'Blood and Iron' policy, fighting three wars over 7 years against Denmark, Austria, and France. In Jan 1871, King William I of Prussia was proclaimed German Emperor at Versailles."),
                PaperQuestion("2", "C", "Long", 4, "Explain how federalism is practised in India through linguistic states, language policy, and Centre-State relations.", answerKey = "States reorganised on linguistic lines (strengthened unity); no single national language imposed (22 Scheduled languages); Coalition governments after 1990 promoted cooperative federalism and respect for state autonomy."),
                PaperQuestion("3", "C", "Long", 4, "What role do Self-Help Groups (SHGs) play in empowering rural poor and women?", answerKey = "SHGs pool small savings of 15–20 members, give collateral-free affordable loans, build bank credit eligibility, reduce dependence on moneylenders, and provide a platform for women to discuss health, education & domestic issues.")
            ),
            writingOrApplied = listOf(
                PaperQuestion("1", "D", "Writing / Map", 4, "Map Work (Outline Map of India): Mark and identify (a) Champaran (b) Dandi (c) Jallianwala Bagh / Amritsar (d) Rawatbhata or Sardar Sarovar Dam.", answerKey = "(a) Champaran — Bihar (1917 Indigo satyagraha). (b) Dandi — Coastal Gujarat (1930 Salt March). (c) Amritsar — Punjab (1919). (d) Rawatbhata Nuclear Plant — Chittorgarh, Rajasthan; Sardar Sarovar — Narmada river, Gujarat."),
                PaperQuestion("2", "D", "Writing / Map", 4, "India Geography Map Task: Locate (a) Jaipur (Software Tech Park) (b) Mumbai High (Offshore oil) (c) Kalpakkam (Nuclear power) (d) Neyveli (Lignite coal).", answerKey = "Jaipur (Rajasthan), Mumbai High (Arabian Sea off Maharashtra coast), Kalpakkam (Tamil Nadu coast), Neyveli (Tamil Nadu).")
            )
        ),

        "c10_sanskrit" to SubjectBank(
            mcqs = listOf(
                PaperQuestion("1", "A", "MCQ", 1, "‘शुचिपर्यावरणम्’ पाठ के रचयिता कौन हैं?", listOf("क) हरिदत्त शर्मा", "ख) कालिदास", "ग) भास", "घ) बाणभट्ट"), "क) प्रो. हरिदत्त शर्मा ('लसलत्तिका' संग्रह से)।"),
                PaperQuestion("2", "A", "MCQ", 1, "‘विद्यालयः’ पदस्य संधि-विच्छेदः अस्ति:", listOf("क) विद्य + आलयः", "ख) विद्या + आलयः", "ग) विद्या + लयः", "घ) विद् + आलयः"), "ख) विद्या + आलयः (दीर्घ स्वर संधि)।"),
                PaperQuestion("3", "A", "MCQ", 1, "‘गत्वा’ पद में कौन-सा प्रत्यय प्रयुक्त हुआ है?", listOf("क) तुमुन्", "ख) ल्यप्", "ग) क्त्वा", "घ) शतृ"), "ग) क्त्वा प्रत्यय (गम् + क्त्वा = गत्वा — जाकर)।"),
                PaperQuestion("4", "A", "MCQ", 1, "‘आलस्यं हि मनुष्याणां शरीरस्थो महान् ______।’ रिक्त स्थान की पूर्ति करें:", listOf("क) मित्रः", "ख) रिपुः", "ग) बन्धुः", "घ) सुखम्"), "ख) रिपुः (आलस्य ही मनुष्य का सबसे बड़ा शत्रु है)।"),
                PaperQuestion("5", "A", "MCQ", 1, "‘यथाशक्ति’ पद में कौन-सा समास है?", listOf("क) अव्ययीभाव", "ख) तत्पुरुष", "ग) द्वंद्व", "घ) द्विगु"), "क) अव्ययीभाव समास (शक्तिम् अनतिक्रम्य)।"),
                PaperQuestion("6", "A", "MCQ", 1, "‘पठितुम्’ का अर्थ क्या है?", listOf("क) पढ़कर", "ख) पढ़ने के लिए", "ग) पढ़ता हुआ", "घ) पढ़ा"), "ख) पढ़ने के लिए (पठ् + तुमुन्)।"),
                PaperQuestion("7", "A", "MCQ", 1, "‘बुद्धिर्बलवती सदा’ पाठ में बुद्धिमती कहाँ जा रही थी?", listOf("क) नगरम्", "ख) पितुर्गृहम्", "ग) विद्यालयम्", "घ) नदीम्"), "ख) पितुर्गृहम् (अपने दोनों पुत्रों के साथ)।"),
                PaperQuestion("8", "A", "MCQ", 1, "‘श्वः’ अव्यय का हिन्दी अर्थ है:", listOf("क) बीता हुआ कल", "ख) आने वाला कल", "ग) आज", "घ) यहाँ"), "ख) आने वाला कल ('ह्यः' = बीता हुआ कल)।"),
                PaperQuestion("9", "A", "MCQ", 1, "‘अहम् पुस्तकम पठामि।’ में कर्ता पद कौन-सा है?", listOf("क) पुस्तकम्", "ख) पठामि", "ग) अहम्", "घ) कोऽपि न"), "ग) अहम् (उत्तम पुरुष एकवचन)।"),
                PaperQuestion("10", "A", "MCQ", 1, "‘सूर्य + उदयः’ की सही संधि है:", listOf("क) सुर्योदयः", "ख) सूर्योदयः", "ग) सूर्यादयः", "घ) सूर्यौदयः"), "ख) सूर्योदयः (गुण संधि: अ + उ = ओ)।"),
                PaperQuestion("11", "A", "MCQ", 1, "‘प्रस्तरतले’ शब्द में कौन-सी विभक्ति है?", listOf("क) प्रथमा", "ख) द्वितीया", "ग) तृतीया", "घ) सप्तमी"), "घ) सप्तमी विभक्ति एकवचन (पत्थर के नीचे/तल पर)।"),
                PaperQuestion("12", "A", "MCQ", 1, "‘विद् + शतृ’ पुलिंग एकवचन रूप होगा:", listOf("क) पठन्", "ख) विदन्", "ग) वदन्", "घ) लिखन्"), "ख) विदन्।")
            ),
            shortAnswers = listOf(
                PaperQuestion("1", "B", "Short", 2, "अधोलिखित संस्कृत पदों का सन्धि-विच्छेद कीजिए: (क) प्रत्येकम् (ख) सदैव", answerKey = "(क) प्रति + एकम् (यण् संधि)। (ख) सदा + एव (वृद्धि संधि)।"),
                PaperQuestion("2", "B", "Short", 2, "प्रकृति के पास जाने की कवि ने क्यों सलाह दी है? (शुचिपर्यावरणम्)", answerKey = "महानगरों के वायु, ध्वनि व जल प्रदूषण से जीवन कठिन हो गया है। शुद्ध वायु, कलकल झरनों और हरे-भरे वनों में ही शांति व स्वास्थ्य मिलता है।"),
                PaperQuestion("3", "B", "Short", 2, "समास विग्रह कीजिए: (क) पीताम्बरः (ख) मातापितरौ", answerKey = "(क) पीतम् अम्बरम् यस्य सः (बहुव्रीहि)। (ख) माता च पिता च (द्वंद्व)।"),
                PaperQuestion("4", "B", "Short", 2, "मञ्जूषा की सहायता से अव्यय पद चुनकर वाक्य पूर्ण करें: अद्य, सर्वत्र, शनैः — (क) कच्छपः ______ चलति। (ख) ईश्वरः ______ अस्ति।", answerKey = "(क) शनैः (कछुआ धीरे चलता है)। (ख) सर्वत्र (ईश्वर सर्वत्र है)।"),
                PaperQuestion("5", "B", "Short", 2, "संस्कृत अनुवाद कीजिए: (क) राम पुस्तक पढ़ता है। (ख) विद्यालय के चारों ओर वृक्ष हैं।", answerKey = "(क) रामः पुस्तकं पठति। (ख) विद्यालयं परितः वृक्षाः सन्ति। ('परितः' के योग में द्वितीया विभक्ति)।"),
                PaperQuestion("6", "B", "Short", 2, "वाच्य परिवर्तन कीजिए: (क) बालकः पाठं पठति।", answerKey = "कर्मवाच्य: बालकेन पाठः पठ्यते।")
            ),
            longAnswers = listOf(
                PaperQuestion("1", "C", "Long", 4, "अधोलिखित श्लोक का सप्रसंग हिन्दी भावार्थ लिखिए: 'उदीरितोऽर्थः पशुनापि गृह्यते, हयाश्च नागाश्च वहन्ति बोधिताः। अनुक्तमप्यूहति पण्डितो जनः, परेङ्गितज्ञानफला हि बुद्धयः॥'", answerKey = "प्रसंग: यह श्लोक 'सुभाषितानि' पाठ से उद्धृत है। अर्थ: कहा हुआ अर्थ तो पशु भी समझ लेते हैं (घोड़े और हाथी भी सिखाने पर बोझ उठाते हैं)। किंतु विद्वान मनुष्य बिना कहे भी संकेत से अर्थ भाँप लेते हैं; क्योंकि बुद्धि का फल दूसरों के संकेत को समझना ही है।"),
                PaperQuestion("2", "C", "Long", 4, "‘जननी तुल्यवत्सला’ पाठ से हमें क्या शिक्षा मिलती है? स्पष्ट कीजिए।", answerKey = "माँ के लिए उसकी सभी संतानें समान रूप से प्रिय होती हैं, किंतु जो संतान दुर्बल या दीन होती है, उस पर माँ की विशेष कृपा रहती है। इस पाठ में सुरभि (गौमाता) का अपने दुर्बल पुत्र के प्रति प्रेम इसी सत्य को दर्शाता है।")
            ),
            writingOrApplied = listOf(
                PaperQuestion("1", "D", "Writing / Map", 4, "प्रधानाचार्य को अवकाश हेतु संस्कृत में प्रार्थना-पत्र (मञ्जूषा आधारित रिक्त स्थान पूर्ति प्रारूप)।", answerKey = "सही प्रारूप: सेवायाम्, श्रीमन्तः प्रधानाचार्य महोदयाः, विषयः - दिनद्वयस्य अवकाशार्थं प्रार्थनापत्रम्, भवतः आज्ञाकारी शिष्यः।"),
                PaperQuestion("2", "D", "Writing / Map", 4, "दिए गए विषय पर पाँच सरल संस्कृत वाक्य लिखिए: 'अस्माकं विद्यालयः' अथवा 'पर्यावरण संरक्षणम्'।", answerKey = "1. मम विद्यालयस्य नाम राजकीय उच्च माध्यमिक विद्यालयः अस्ति। 2. अत्र विंशतिः अध्यापकाः पाठयन्ति। 3. अस्माकं विद्यालयः अति सुन्दरः अस्ति। 4. अत्र एकं विशालं क्रीडाक्षेत्रम् अस्ति। 5. अहम् प्रतिदिनं विद्यालयं गच्छामि।")
            )
        )
    )
}
