package com.example.kidsenglish.data

import com.example.kidsenglish.model.DifficultyLevel
import com.example.kidsenglish.model.Topic
import com.example.kidsenglish.model.WordItem

object VocabularyRepository {

    private val coreWords: List<WordItem> = listOf(
        // EASY (short 3-4 letter words)
        WordItem("cat", "CAT", "Con mèo", "/kæt/", "🐱", Topic.ANIMALS, DifficultyLevel.EASY, listOf("hat")),
        WordItem("dog", "DOG", "Con chó", "/dɔːɡ/", "🐶", Topic.ANIMALS, DifficultyLevel.EASY),
        WordItem("bee", "BEE", "Con ong", "/biː/", "🐝", Topic.ANIMALS, DifficultyLevel.EASY),
        WordItem("pig", "PIG", "Con lợn", "/pɪɡ/", "🐷", Topic.ANIMALS, DifficultyLevel.EASY),
        WordItem("red", "RED", "Màu đỏ", "/red/", "🔴", Topic.COLORS, DifficultyLevel.EASY, listOf("bed")),
        WordItem("blue", "BLUE", "Màu xanh dương", "/bluː/", "🔵", Topic.COLORS, DifficultyLevel.EASY),
        WordItem("hat", "HAT", "Cái mũ", "/hæt/", "👒", Topic.OBJECTS, DifficultyLevel.EASY, listOf("cat")),
        WordItem("bed", "BED", "Cái giường", "/bed/", "🛏️", Topic.OBJECTS, DifficultyLevel.EASY, listOf("red")),
        WordItem("pen", "PEN", "Cái bút mực", "/pen/", "🖊️", Topic.OBJECTS, DifficultyLevel.EASY, listOf("pan")),
        WordItem("pan", "PAN", "Cái chảo", "/pæn/", "🍳", Topic.OBJECTS, DifficultyLevel.EASY, listOf("pen")),
        WordItem("pear", "PEAR", "Quả lê", "/peər/", "🍐", Topic.FRUITS, DifficultyLevel.EASY),
        WordItem("plum", "PLUM", "Quả mận", "/plʌm/", "🫐", Topic.FRUITS, DifficultyLevel.EASY),
        WordItem("mom", "MOM", "Mẹ", "/mɒm/", "👩", Topic.FAMILY, DifficultyLevel.EASY, listOf("dad")),
        WordItem("dad", "DAD", "Bố", "/dæd/", "👨", Topic.FAMILY, DifficultyLevel.EASY, listOf("mom")),
        WordItem("one", "ONE", "Số một", "/wʌn/", "1️⃣", Topic.NUMBERS, DifficultyLevel.EASY),
        WordItem("two", "TWO", "Số hai", "/tuː/", "2️⃣", Topic.NUMBERS, DifficultyLevel.EASY),
        WordItem("eye", "EYE", "Đôi mắt", "/aɪ/", "👁️", Topic.BODY, DifficultyLevel.EASY, listOf("ear")),
        WordItem("ear", "EAR", "Cái tai", "/ɪər/", "👂", Topic.BODY, DifficultyLevel.EASY, listOf("eye")),

        // MEDIUM (4-6 letter words)
        WordItem("apple", "APPLE", "Quả táo", "/ˈæp.əl/", "🍎", Topic.FRUITS, DifficultyLevel.MEDIUM),
        WordItem("grape", "GRAPE", "Quả nho", "/ɡreɪp/", "🍇", Topic.FRUITS, DifficultyLevel.MEDIUM),
        WordItem("mango", "MANGO", "Quả xoài", "/ˈmæŋ.ɡəʊ/", "🥭", Topic.FRUITS, DifficultyLevel.MEDIUM),
        WordItem("lemon", "LEMON", "Quả chanh", "/ˈlem.ən/", "🍋", Topic.FRUITS, DifficultyLevel.MEDIUM),
        WordItem("tiger", "TIGER", "Con hổ", "/ˈtaɪ.ɡər/", "🐯", Topic.ANIMALS, DifficultyLevel.MEDIUM),
        WordItem("zebra", "ZEBRA", "Ngựa vằn", "/ˈzeb.rə/", "🦓", Topic.ANIMALS, DifficultyLevel.MEDIUM),
        WordItem("sheep", "SHEEP", "Con cừu", "/ʃiːp/", "🐑", Topic.ANIMALS, DifficultyLevel.MEDIUM, listOf("ship")),
        WordItem("ship", "SHIP", "Con tàu", "/ʃɪp/", "🚢", Topic.OBJECTS, DifficultyLevel.MEDIUM, listOf("sheep")),
        WordItem("green", "GREEN", "Màu xanh lá", "/ɡriːn/", "🟢", Topic.COLORS, DifficultyLevel.MEDIUM),
        WordItem("white", "WHITE", "Màu trắng", "/waɪt/", "⚪", Topic.COLORS, DifficultyLevel.MEDIUM),
        WordItem("clock", "CLOCK", "Đồng hồ", "/klɒk/", "⏰", Topic.OBJECTS, DifficultyLevel.MEDIUM),
        WordItem("chair", "CHAIR", "Cái ghế", "/tʃeər/", "🪑", Topic.OBJECTS, DifficultyLevel.MEDIUM),
        WordItem("sister", "SISTER", "Chị / Em gái", "/ˈsɪs.tər/", "👧", Topic.FAMILY, DifficultyLevel.MEDIUM),
        WordItem("three", "THREE", "Số ba", "/θriː/", "3️⃣", Topic.NUMBERS, DifficultyLevel.MEDIUM, listOf("tree")),
        WordItem("seven", "SEVEN", "Số bảy", "/ˈsev.ən/", "7️⃣", Topic.NUMBERS, DifficultyLevel.MEDIUM),
        WordItem("hand", "HAND", "Bàn tay", "/hænd/", "🖐️", Topic.BODY, DifficultyLevel.MEDIUM),
        WordItem("nose", "NOSE", "Cái mũi", "/nəʊz/", "👃", Topic.BODY, DifficultyLevel.MEDIUM),

        // HARD (longer words & minimal pairs)
        WordItem("banana", "BANANA", "Quả chuối", "/bəˈnɑː.nə/", "🍌", Topic.FRUITS, DifficultyLevel.HARD),
        WordItem("orange", "ORANGE", "Quả cam", "/ˈɒr.ɪndʒ/", "🍊", Topic.FRUITS, DifficultyLevel.HARD),
        WordItem("monkey", "MONKEY", "Con khỉ", "/ˈmʌŋ.ki/", "🐵", Topic.ANIMALS, DifficultyLevel.HARD),
        WordItem("rabbit", "RABBIT", "Con thỏ", "/ˈræb.ɪt/", "🐰", Topic.ANIMALS, DifficultyLevel.HARD),
        WordItem("turtle", "TURTLE", "Con rùa", "/ˈtɜː.təl/", "🐢", Topic.ANIMALS, DifficultyLevel.HARD),
        WordItem("yellow", "YELLOW", "Màu vàng", "/ˈjel.əʊ/", "🟡", Topic.COLORS, DifficultyLevel.HARD),
        WordItem("purple", "PURPLE", "Màu tím", "/ˈpɜː.pəl/", "🟣", Topic.COLORS, DifficultyLevel.HARD),
        WordItem("pencil", "PENCIL", "Bút chì", "/ˈpen.səl/", "✏️", Topic.OBJECTS, DifficultyLevel.HARD, listOf("pen")),
        WordItem("school", "SCHOOL", "Trường học", "/skuːl/", "🏫", Topic.OBJECTS, DifficultyLevel.HARD),
        WordItem("window", "WINDOW", "Cửa sổ", "/ˈwɪn.dəʊ/", "🪟", Topic.OBJECTS, DifficultyLevel.HARD),
        WordItem("brother", "BROTHER", "Anh / Em trai", "/ˈbrʌð.ər/", "👦", Topic.FAMILY, DifficultyLevel.HARD),
        WordItem("grandma", "GRANDMA", "Bà", "/ˈɡræn.mɑː/", "👵", Topic.FAMILY, DifficultyLevel.HARD),
        WordItem("eight", "EIGHT", "Số tám", "/eɪt/", "8️⃣", Topic.NUMBERS, DifficultyLevel.HARD),
        WordItem("mouth", "MOUTH", "Cái miệng", "/maʊθ/", "👄", Topic.BODY, DifficultyLevel.HARD)
    )

    val allWords: List<WordItem> by lazy {
        PdfVocabularyBank.buildMergedWords(coreWords)
    }

    fun getWords(topic: Topic, difficulty: DifficultyLevel): List<WordItem> {
        val byTopic = if (topic == Topic.ALL) allWords else allWords.filter { it.topic == topic }
        val byDifficulty = byTopic.filter { it.difficulty == difficulty }
        return if (byDifficulty.size >= 4) byDifficulty else byTopic
    }
}
