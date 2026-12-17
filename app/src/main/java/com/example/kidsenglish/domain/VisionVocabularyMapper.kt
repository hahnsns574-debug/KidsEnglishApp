package com.example.kidsenglish.domain

data class ScannedVocabResult(
    val english: String,
    val ipa: String,
    val vietnamese: String,
    val exampleEn: String,
    val exampleVi: String,
    val confidencePercent: Int
)

object VisionVocabularyMapper {

    private data class VisionEntry(
        val keywords: List<String>,
        val english: String,
        val ipa: String,
        val vietnamese: String,
        val exampleEn: String,
        val exampleVi: String
    )

    private val entries = listOf(
        VisionEntry(listOf("cat", "kitten", "feline", "tabby"), "CAT", "/kæt/", "Con mèo", "Look! A cute cat is sitting here.", "Nhìn kìa! Một chú mèo đang ngồi ở đây."),
        VisionEntry(listOf("dog", "puppy", "canine", "retriever", "pug", "terrier"), "DOG", "/dɔːɡ/", "Con chó", "This friendly dog wags its tail.", "Chú chó thân thiện đang vẫy đuôi."),
        VisionEntry(listOf("banana"), "BANANA", "/bəˈnɑː.nə/", "Quả chuối", "A ripe yellow banana is sweet.", "Quả chuối chín vàng ăn rất ngọt."),
        VisionEntry(listOf("apple"), "APPLE", "/ˈæp.əl/", "Quả táo", "I eat a fresh apple every day.", "Mình ăn một quả táo tươi mỗi ngày."),
        VisionEntry(listOf("orange", "citrus", "lemon"), "ORANGE", "/ˈɒr.ɪndʒ/", "Quả cam / chanh", "Oranges have lots of vitamin C.", "Quả cam có rất nhiều vitamin C."),
        VisionEntry(listOf("fruit", "strawberry", "berry"), "FRUIT", "/fruːt/", "Trái cây", "Fresh fruit is good for your health.", "Trái cây tươi rất tốt cho sức khỏe."),
        VisionEntry(listOf("vegetable", "carrot", "tomato"), "VEGETABLE", "/ˈvedʒ.tə.bəl/", "Rau củ", "Eat green vegetables every day.", "Hãy ăn rau xanh mỗi ngày nhé."),
        VisionEntry(listOf("food", "bread", "cake", "meal", "snack"), "FOOD", "/fuːd/", "Đồ ăn", "Thank you for the delicious food.", "Cảm ơn vì món ăn ngon."),
        VisionEntry(listOf("pen", "marker"), "PEN", "/pen/", "Cây bút mực", "I write my name with a pen.", "Mình viết tên bằng cây bút mực."),
        VisionEntry(listOf("pencil", "crayon", "stationery"), "PENCIL", "/ˈpen.səl/", "Bút chì", "Draw a picture with your pencil.", "Hãy vẽ tranh bằng cây bút chì nhé."),
        VisionEntry(listOf("book", "paper", "notebook", "publication"), "BOOK", "/bʊk/", "Quyển sách / Vở", "Open your English book!", "Hãy mở sách tiếng Anh ra nào!"),
        VisionEntry(listOf("computer", "laptop", "monitor", "screen", "display", "television"), "COMPUTER", "/kəmˈpjuː.tər/", "Máy tính", "I learn English on my computer.", "Mình học tiếng Anh trên máy tính."),
        VisionEntry(listOf("keyboard"), "KEYBOARD", "/ˈkiː.bɔːd/", "Bàn phím", "Type the letters on the keyboard.", "Gõ các chữ cái trên bàn phím."),
        VisionEntry(listOf("phone", "mobile", "telephone", "gadget"), "PHONE", "/fəʊn/", "Điện thoại", "Mom is talking on the phone.", "Mẹ đang nói chuyện điện thoại."),
        VisionEntry(listOf("cup", "mug", "coffee", "tea", "tableware", "drinkware"), "CUP", "/kʌp/", "Cái cốc / Ly", "Drink a cup of warm water.", "Hãy uống một cốc nước ấm nhé."),
        VisionEntry(listOf("bottle", "drink"), "BOTTLE", "/ˈbɒt.əl/", "Chai nước", "Bring your water bottle to school.", "Mang bình nước của bạn tới trường nhé."),
        VisionEntry(listOf("chair", "couch", "sofa", "furniture", "seat"), "CHAIR", "/tʃeər/", "Cái ghế", "Sit nicely on your chair.", "Ngồi ngay ngắn trên ghế nhé."),
        VisionEntry(listOf("table", "desk"), "TABLE", "/ˈteɪ.bəl/", "Cái bàn", "Put your books on the table.", "Đặt sách của bạn lên bàn."),
        VisionEntry(listOf("bag", "backpack", "luggage", "handbag"), "BAG", "/bæɡ/", "Cặp sách / Túi", "Pack your school bag neatly.", "Sắp xếp cặp đi học thật gọn gàng."),
        VisionEntry(listOf("clock", "watch"), "CLOCK", "/klɒk/", "Đồng hồ", "Look at the clock on the wall.", "Nhìn chiếc đồng hồ trên tường kìa."),
        VisionEntry(listOf("shoe", "footwear", "sneaker", "sandal"), "SHOE", "/ʃuː/", "Đôi giày / Dép", "Tie your shoes before running.", "Buộc dây giày trước khi chạy nhé."),
        VisionEntry(listOf("glasses", "eyewear", "sunglasses"), "GLASSES", "/ˈɡlɑː.sɪz/", "Mắt kính", "Grandpa wears reading glasses.", "Ông đeo kính đọc sách."),
        VisionEntry(listOf("hat", "cap", "helmet"), "HAT", "/hæt/", "Cái mũ", "Wear a hat on sunny days.", "Đội mũ vào những ngày trời nắng nhé."),
        VisionEntry(listOf("toy", "plush", "stuffed", "doll", "teddy", "bear"), "TOY", "/tɔɪ/", "Đồ chơi / Gấu bông", "Put your toys back in the box.", "Cất đồ chơi gọn vào hộp nhé."),
        VisionEntry(listOf("bird", "owl", "duck", "chicken"), "BIRD", "/bɜːd/", "Con chim", "A little bird sings in the tree.", "Chú chim nhỏ hót trên cây."),
        VisionEntry(listOf("rabbit", "bunny"), "RABBIT", "/ˈræb.ɪt/", "Con thỏ", "The white rabbit hops quickly.", "Chú thỏ trắng nhảy rất nhanh."),
        VisionEntry(listOf("car", "vehicle", "wheel", "truck", "bus"), "CAR", "/kɑːr/", "Xe ô tô", "The red car stops at the light.", "Chiếc ô tô màu đỏ dừng trước đèn tín hiệu."),
        VisionEntry(listOf("bicycle", "bike", "cycling"), "BICYCLE", "/ˈbaɪ.sɪ.kəl/", "Xe đạp", "I ride my bicycle in the park.", "Mình đi xe đạp trong công viên."),
        VisionEntry(listOf("flower", "plant", "petal", "tree", "leaf", "houseplant"), "FLOWER", "/ˈflaʊ.ər/", "Hoa / Cây xanh", "These flowers smell wonderful.", "Những bông hoa này thơm quá."),
        VisionEntry(listOf("bed", "pillow", "room"), "BED", "/bed/", "Cái giường", "Good night! Time for bed.", "Chúc ngủ ngon! Đến giờ đi ngủ rồi."),
        VisionEntry(listOf("hand", "finger", "skin"), "HAND", "/hænd/", "Bàn tay", "Wash your hands before meals.", "Rửa tay sạch trước bữa ăn nhé."),
        VisionEntry(listOf("smile", "person", "face", "child"), "FRIEND", "/frend/", "Người bạn", "You are my good friend!", "Bạn là người bạn tốt của mình!")
    )

    fun mapDetectedLabels(labels: List<Pair<String, Float>>): ScannedVocabResult {
        if (labels.isEmpty()) {
            return ScannedVocabResult(
                english = "OBJECT",
                ipa = "/ˈɒb.dʒɪkt/",
                vietnamese = "Đồ vật quanh bạn",
                exampleEn = "Let's take a closer photo of the object.",
                exampleVi = "Hãy chụp gần đồ vật hơn để nhận diện rõ nhé.",
                confidencePercent = 75
            )
        }

        for ((rawText, conf) in labels) {
            val low = rawText.lowercase()
            val matched = entries.firstOrNull { entry ->
                entry.keywords.any { kw -> low.contains(kw) }
            }
            if (matched != null) {
                return ScannedVocabResult(
                    english = matched.english,
                    ipa = matched.ipa,
                    vietnamese = matched.vietnamese,
                    exampleEn = matched.exampleEn,
                    exampleVi = matched.exampleVi,
                    confidencePercent = (conf * 100f).toInt().coerceIn(50, 99)
                )
            }
        }

        val (topText, topConf) = labels.first()
        val cleanWord = topText.trim().uppercase()
        return ScannedVocabResult(
            english = cleanWord,
            ipa = "/${cleanWord.lowercase()}/",
            vietnamese = "Từ nhận diện từ ảnh",
            exampleEn = "Look! This is ${cleanWord.lowercase()}.",
            exampleVi = "Nhìn kìa! Đây là ${cleanWord.lowercase()}.",
            confidencePercent = (topConf * 100f).toInt().coerceIn(50, 99)
        )
    }
}
