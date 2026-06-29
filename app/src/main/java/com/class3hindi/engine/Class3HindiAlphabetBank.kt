package com.class3hindi.engine

import com.class3hindi.domain.model.HindiAlphabetEntry

object Class3HindiAlphabetBank {

    val all: List<HindiAlphabetEntry> = listOf(
        entry("क्ष", "ksh", "क्षमा", "Forgiveness", "🙏", listOf("त्र", "ज्ञ", "श्र"), quizPrompt = "Which letter is in क्षमा?"),
        entry("त्र", "tra", "त्रिशूल", "Trident", "🔱", listOf("क्ष", "ज्ञ", "द्व"), quizPrompt = "Which letter is in त्रिशूल?"),
        entry("ज्ञ", "gya", "ज्ञान", "Knowledge", "📖", listOf("क्ष", "त्र", "श्र"), quizPrompt = "Which letter is in ज्ञान?"),
        entry("श्र", "shra", "श्रम", "Labour", "💪", listOf("क्ष", "त्र", "द्य"), quizPrompt = "Which letter is in श्रम?"),
        entry("द्य", "dya", "विद्या", "Education", "🎓", listOf("द्व", "क्त", "ह्न"), quizPrompt = "Which letter is in विद्या?"),
        entry("द्व", "dva", "द्वार", "Door", "🚪", listOf("द्य", "क्त", "श्र"), quizPrompt = "Which letter is in द्वार?"),
        entry("ह्न", "hna", "महत्व", "Importance", "⭐", listOf("क्त", "द्य", "द्व"), quizPrompt = "Which conjunct is in महत्व?"),
        entry("क्त", "kta", "सक्त", "Busy", "⏰", listOf("ह्न", "द्य", "द्व"), quizPrompt = "Which conjunct is in सक्त?"),
        entry("लड़का", "ladka", "लड़का", "Boy (masculine)", "👦", listOf("लड़की", "औरत", "बच्ची"), quizPrompt = "Masculine gender word?"),
        entry("लड़की", "ladki", "लड़की", "Girl (feminine)", "👧", listOf("लड़का", "आदमी", "बच्चा"), quizPrompt = "Feminine gender word?"),
        entry("बिल्ला", "billa", "बिल्ला", "Male cat", "🐱", listOf("बिल्ली", "कुत्ता", "खरगोश"), quizPrompt = "Masculine: बिल्ला or बिल्ली?"),
        entry("बिल्ली", "billi", "बिल्ली", "Female cat", "🐈", listOf("बिल्ला", "कुत्ता", "शेर"), quizPrompt = "Feminine: बिल्ला or बिल्ली?"),
        entry("राजा", "raja", "राजा", "King (masculine)", "👑", listOf("रानी", "महारानी", "राजकुमारी"), quizPrompt = "Masculine word?"),
        entry("रानी", "rani", "रानी", "Queen (feminine)", "👸", listOf("राजा", "राजकुमार", "मंत्री"), quizPrompt = "Feminine word?"),
        entry("गाय", "gay", "गाय", "Cow (feminine)", "🐄", listOf("बैल", "भैंस", "बछड़ा"), quizPrompt = "Feminine animal word?"),
        entry("बैल", "bail", "बैल", "Ox (masculine)", "🐂", listOf("गाय", "भैंस", "बछिया"), quizPrompt = "Masculine animal word?"),
        entry("लड़के", "ladke", "लड़के", "Boys (plural)", "👦👦", listOf("लड़का", "लड़की", "लड़कियाँ"), quizPrompt = "Plural of लड़का?"),
        entry("लड़कियाँ", "ladkiyaan", "लड़कियाँ", "Girls (plural)", "👧👧", listOf("लड़की", "लड़का", "लड़के"), quizPrompt = "Plural of लड़की?"),
        entry("किताबें", "kitaaben", "किताबें", "Books (plural)", "📚", listOf("किताब", "कलमें", "कागज"), quizPrompt = "Plural of किताब?"),
        entry("फूल", "phool", "फूल", "Flower (singular)", "🌸", listOf("फूलों", "फूलें", "फूलस"), quizPrompt = "Singular word?"),
        entry("फूलों", "phoolon", "फूलों", "Flowers (plural)", "💐", listOf("फूल", "फूलें", "फूलस"), quizPrompt = "Plural of फूल?"),
        entry("पेड़", "ped", "पेड़", "Tree (singular)", "🌳", listOf("पेड़ों", "पत्ते", "जड़"), quizPrompt = "Singular word?"),
        entry("पेड़ों", "pedon", "पेड़ों", "Trees (plural)", "🌲🌲", listOf("पेड़", "पत्ते", "जंगल"), quizPrompt = "Plural of पेड़?"),
        entry("बच्चे", "bachche", "बच्चे", "Children (plural)", "👶👶", listOf("बच्चा", "बच्ची", "आदमी"), quizPrompt = "Plural of बच्चा?"),
        entry("गाँव में बच्चे खेलते हैं।", "gaon", "गाँव में बच्चे खेलते हैं।", "Children play in village", "🏘️", listOf("शहर में", "स्कूल में", "घर में"), quizPrompt = "Where do children play?"),
        entry("सूरज पूर्व में उगता है।", "suraj ugta", "सूरज पूर्व में उगता है।", "Sun rises in east", "🌅", listOf("पश्चिम में", "उत्तर में", "दक्षिण में"), quizPrompt = "Where does sun rise?"),
        entry("माँ ने खाना बनाया।", "maan khana", "माँ ने खाना बनाया।", "Mother cooked food", "🍲", listOf("पिता ने", "दादी ने", "बहन ने"), quizPrompt = "Who cooked food?"),
        entry("हम स्कूल जाते हैं।", "hum school", "हम स्कूल जाते हैं।", "We go to school", "🏫", listOf("घर जाते हैं", "बाज़ार जाते हैं", "पार्क जाते हैं"), quizPrompt = "Where do we go?"),
        entry("पेड़ पर पक्षी बैठे हैं।", "pakshi", "पेड़ पर पक्षी बैठे हैं।", "Birds sit on tree", "🐦", listOf("ज़मीन पर", "घर पर", "पानी में"), quizPrompt = "Where are birds?"),
        entry("बारिश से खेत हरे हो गए।", "barish", "बारिश से खेत हरे हो गए।", "Fields turned green from rain", "🌧️", listOf("धूप से", "हवा से", "बर्फ से"), quizPrompt = "What made fields green?"),
        entry("राम ने पुस्तक पढ़ी।", "ram book", "राम ने पुस्तक पढ़ी।", "Ram read a book", "📖", listOf("लिखी", "खरीदी", "बेची"), quizPrompt = "What did Ram do?"),
        entry("बाज़ार में भीड़ थी।", "bazaar", "बाज़ार में भीड़ थी।", "Market was crowded", "🏪", listOf("खाली था", "बंद था", "साफ था"), quizPrompt = "How was the market?"),
        entry("चिड़िया घोंसले में रहती है।", "chidiya", "चिड़िया घोंसले में रहती है।", "Bird lives in nest", "🪺", listOf("पेड़ पर", "पानी में", "ज़मीन में"), quizPrompt = "Where does bird live?"),
        entry("दादी कहानी सुनाती हैं।", "dadi", "दादी कहानी सुनाती हैं।", "Grandmother tells stories", "📚", listOf("गाती हैं", "लिखती हैं", "पढ़ती हैं"), quizPrompt = "What does grandmother do?"),
        entry("हमें पानी बचाना चाहिए।", "paani bachao", "हमें पानी बचाना चाहिए।", "We should save water", "💧", listOf("बर्बाद करना", "खरीदना", "बेचना"), quizPrompt = "What should we do with water?"),
    )

    fun byIndex(index: Int): HindiAlphabetEntry = all[index.coerceIn(0, all.lastIndex)]

    fun byLetter(letter: String): HindiAlphabetEntry? =
        all.firstOrNull { it.letter == letter }

    private fun entry(
        letter: String,
        romanization: String,
        exampleWord: String,
        meaning: String,
        emoji: String,
        distractors: List<String>,
        quizPrompt: String? = null
    ): HindiAlphabetEntry = HindiAlphabetEntry(
        letter = letter,
        romanization = romanization,
        exampleWord = exampleWord,
        meaning = meaning,
        emoji = emoji,
        quizDistractors = distractors,
        quizPrompt = quizPrompt
    )
}
