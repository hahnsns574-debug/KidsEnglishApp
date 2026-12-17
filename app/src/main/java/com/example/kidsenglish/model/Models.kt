package com.example.kidsenglish.model

enum class DifficultyLevel(
    val labelVi: String,
    val descriptionVi: String,
    val timeLimitSeconds: Int?
) {
    EASY(
        labelVi = "Dễ",
        descriptionVi = "Từ ngắn, có gợi ý, không giới hạn thời gian",
        timeLimitSeconds = null
    ),
    MEDIUM(
        labelVi = "Trung bình",
        descriptionVi = "Từ vừa, nhiều lựa chọn hơn",
        timeLimitSeconds = null
    ),
    HARD(
        labelVi = "Khó",
        descriptionVi = "Từ dài/âm gần giống, có chữ nhiễu & đếm ngược",
        timeLimitSeconds = 60
    )
}

enum class Topic(val labelVi: String, val emoji: String) {
    ALL("Tất cả", "🌟"),
    ANIMALS("Động vật", "🐾"),
    FRUITS("Hoa quả", "🍎"),
    COLORS("Màu sắc", "🎨"),
    OBJECTS("Đồ vật", "🎒"),
    FAMILY("Gia đình", "👨‍👩‍👧"),
    NUMBERS("Số đếm", "🔢"),
    BODY("Cơ thể", "🖐️")
}

enum class GameType(val titleVi: String, val subtitleVi: String, val emoji: String) {
    WORD_SCRAMBLE(
        titleVi = "Ghép từ",
        subtitleVi = "Sắp xếp chữ cái tạo thành từ đúng",
        emoji = "🔤"
    ),
    PICTURE_MATCHING(
        titleVi = "Ghép hình",
        subtitleVi = "Lật thẻ ghép cặp hình ảnh và từ vựng",
        emoji = "🧩"
    ),
    PHONETICS_QUIZ(
        titleVi = "Xác định phiên âm",
        subtitleVi = "Nghe phát âm & đọc IPA để chọn từ đúng",
        emoji = "🔊"
    )
}

data class WordItem(
    val id: String,
    val english: String,
    val vietnamese: String,
    val ipa: String,
    val emoji: String,
    val topic: Topic,
    val difficulty: DifficultyLevel,
    val similarPairIds: List<String> = emptyList()
)

data class WordProgress(
    val wordId: String,
    val correctCount: Int = 0,
    val wrongCount: Int = 0
) {
    val needsReview: Boolean
        get() = wrongCount > correctCount || (wrongCount > 0 && correctCount < 2)
}

data class UserStats(
    val totalStars: Int = 0,
    val gamesPlayed: Int = 0,
    val unlockedMedium: Boolean = false,
    val unlockedHard: Boolean = false,
    val wordProgress: Map<String, WordProgress> = emptyMap()
) {
    fun isUnlocked(level: DifficultyLevel): Boolean = when (level) {
        DifficultyLevel.EASY -> true
        DifficultyLevel.MEDIUM -> unlockedMedium
        DifficultyLevel.HARD -> unlockedHard
    }

    val masteredWordsCount: Int
        get() = wordProgress.values.count { it.correctCount >= 2 && it.correctCount >= it.wrongCount }

    val weakWordsCount: Int
        get() = wordProgress.values.count { it.needsReview }
}
