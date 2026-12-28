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
    ALL("Tất cả", "📚"),
    BODY("Cơ thể", "🖐️"),
    APPEARANCE("Ngoại hình", "🧑"),
    PERSONALITY("Tính cách", "🌟"),
    EMOTIONS("Cảm xúc", "😊"),
    FAMILY("Gia đình", "👨‍👩‍👧"),
    HOBBIES("Sở thích", "🎨"),
    FASHION("Thời trang", "👕"),
    SHOPPING("Mua sắm", "🛍️"),
    TRAVEL("Du lịch", "✈️"),
    TIME("Thời gian", "⏰"),
    SCHOOL("Trường học", "🏫"),
    FRIENDS("Bạn bè", "🤝"),
    WEATHER("Thời tiết", "🌤️"),
    ENVIRONMENT("Môi trường", "🌍"),
    ANIMALS("Động vật", "🐾"),
    FOOD("Đồ ăn", "🍽️"),
    DRINKS("Đồ uống", "🥤"),
    COLORS("Màu sắc", "🌈"),
    JOBS("Nghề nghiệp", "💼"),
    TRAFFIC("Giao thông", "🚗"),
    NATURE("Thiên nhiên", "🌿"),
    BUSINESS("Kinh doanh", "📊"),
    GREETINGS("Chào hỏi", "👋"),
    ART("Nghệ thuật", "🎭"),
    TECH("Công nghệ TT", "💻"),
    HEALTH("Sức khỏe & Y tế", "🩺"),
    PHONE_MAIL("Điện thoại & Thư", "📱"),
    MEDIA("Truyền hình & Báo", "📰"),
    FRUITS("Trái cây", "🍓"),
    OBJECTS("Đồ vật", "🎒"),
    NUMBERS("Số đếm", "🔢")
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
        subtitleVi = "Nghe đọc & chạm nổ bóng bay!",
        emoji = "🎈"
    ),
    WORD_CHAIN(
        titleVi = "Nối Từ Tiếng Anh",
        subtitleVi = "Đấu nối chữ cái cuối với linh thú",
        emoji = "🔗"
    )
}

enum class PetSpecies(
    val labelVi: String,
    val descVi: String,
    val foodNameVi: String,
    val greetEn: String
) {
    PENGUIN("Cánh cụt Pingo", "Chăm chỉ, thích đọc phiên âm chuẩn", "cá thưởng", "Hello! I am Pingo the penguin!"),
    FOX("Cáo nhỏ Foxy", "Nhanh nhẹn, giỏi ghép từ vựng", "quả mọng", "Hi there! Foxy is ready to learn!"),
    RABBIT("Thỏ trắng Mochi", "Nhẹ nhàng, nhớ thẻ hình rất siêu", "cà rốt", "Hop hop! Let's practice English!"),
    CAT("Mèo vàng Leo", "Tinh mắt, thích quét ảnh tìm đồ vật", "bánh cá", "Meow! Let's explore new words!"),
    OWL("Cú mèo Ollie", "Thông thái, chuyên giải thích câu ví dụ", "hạt dẻ", "Hoot hoot! Let's read together!")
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
    val selectedPet: PetSpecies = PetSpecies.PENGUIN,
    val selectedHat: PetHat = PetHat.BOW,
    val ownedHats: Set<PetHat> = setOf(PetHat.BOW, PetHat.SNOW),
    val scannedWords: List<String> = emptyList(),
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
        get() = "Cấp $petLevel • ${selectedPet.labelVi}"

    val masteredWordsCount: Int
        get() = wordProgress.values.count { it.correctCount >= 2 && it.correctCount >= it.wrongCount }

    val weakWordsCount: Int
        get() = wordProgress.values.count { it.needsReview }
}
