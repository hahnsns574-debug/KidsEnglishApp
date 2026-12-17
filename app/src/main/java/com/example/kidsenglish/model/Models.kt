package com.example.kidsenglish.model

enum class DifficultyLevel(
    val labelVi: String,
    val descriptionVi: String,
    val timeLimitSeconds: Int?
) {
    EASY(
        labelVi = "🌱 Dễ",
        descriptionVi = "Từ ngắn, có gợi ý chữ đầu, thong thả học vui",
        timeLimitSeconds = null
    ),
    MEDIUM(
        labelVi = "🌟 Vừa",
        descriptionVi = "Từ 5–6 chữ, thử thách trí nhớ & phản xạ",
        timeLimitSeconds = null
    ),
    HARD(
        labelVi = "👑 Khó",
        descriptionVi = "Từ dài/âm gần giống, có chữ nhiễu & đếm ngược 60s",
        timeLimitSeconds = 60
    )
}

enum class Topic(val labelVi: String, val emoji: String) {
    ALL("Tất cả", "🌈"),
    ANIMALS("Thú cưng", "🐾"),
    FRUITS("Trái cây", "🍓"),
    COLORS("Sắc màu", "🎨"),
    OBJECTS("Đồ vật", "🎒"),
    FAMILY("Gia đình", "👨‍👩‍👧"),
    NUMBERS("Số đếm", "🔢"),
    BODY("Cơ thể", "🖐️")
}

enum class GameType(val titleVi: String, val subtitleVi: String, val emoji: String) {
    WORD_SCRAMBLE(
        titleVi = "Ghép Từ Kẹo",
        subtitleVi = "Xếp viên kẹo chữ cái tạo từ đúng",
        emoji = "🔤"
    ),
    PICTURE_MATCHING(
        titleVi = "Lật Thẻ Trí Nhớ",
        subtitleVi = "Lật thẻ ngôi sao ghép hình và từ",
        emoji = "🧩"
    ),
    PHONETICS_QUIZ(
        titleVi = "Giải Mã IPA",
        subtitleVi = "Nghe phát âm & đọc IPA chọn từ",
        emoji = "🔊"
    ),
    BUBBLE_POP(
        titleVi = "Đập Bong Bóng",
        subtitleVi = "Nghe Pingo đọc & chạm nổ bóng bay!",
        emoji = "🎈"
    )
}

enum class PetHat(val labelVi: String, val icon: String, val costStars: Int) {
    BOW("Nơ Hồng Xinh", "🎀", 0),
    SNOW("Tóc Chỏm Tuyết", "❄️", 0),
    CROWN("Vương Miện Vàng", "👑", 3),
    BERRY("Mũ Dâu Ngọt", "🍓", 5),
    GRAD("Mũ Bác Học", "🎓", 8),
    HALO("Sao Thiên Thần", "🌟", 12)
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
    val totalStars: Int = 2,
    val gamesPlayed: Int = 0,
    val streak: Int = 0,
    val treats: Int = 3,
    val petXp: Int = 20,
    val petLevel: Int = 1,
    val selectedHat: PetHat = PetHat.BOW,
    val ownedHats: Set<PetHat> = setOf(PetHat.BOW, PetHat.SNOW),
    val unlockedMedium: Boolean = false,
    val unlockedHard: Boolean = false,
    val wordProgress: Map<String, WordProgress> = emptyMap()
) {
    fun isUnlocked(level: DifficultyLevel): Boolean = when (level) {
        DifficultyLevel.EASY -> true
        DifficultyLevel.MEDIUM -> unlockedMedium
        DifficultyLevel.HARD -> unlockedHard
    }

    val petTitleVi: String
        get() = when {
            petLevel >= 3 -> "👑 Hoàng Tử Băng Giá"
            petLevel == 2 -> "✨ Linh Thú Sao Băng"
            else -> "🐣 Cánh Cụt Bé Bỏng"
        }

    val masteredWordsCount: Int
        get() = wordProgress.values.count { it.correctCount >= 2 && it.correctCount >= it.wrongCount }

    val weakWordsCount: Int
        get() = wordProgress.values.count { it.needsReview }
}
