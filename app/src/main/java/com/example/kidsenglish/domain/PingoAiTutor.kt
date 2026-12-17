package com.example.kidsenglish.domain

import com.example.kidsenglish.data.VocabularyRepository
import com.example.kidsenglish.model.PetSpecies
import com.example.kidsenglish.model.WordItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder
import java.text.Normalizer
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.math.sqrt

object PingoAiTutor {

    fun foldAccents(input: String): String {
        val norm = Normalizer.normalize(input, Normalizer.Form.NFD)
        return norm.replace(Regex("\\p{InCombiningDiacriticalMarks}+"), "")
            .replace('đ', 'd')
            .replace('Đ', 'D')
            .lowercase(Locale.US)
            .trim()
    }

    fun expandShorthand(raw: String): String {
        var s = " ${raw.trim()} "
        val rules = listOf(
            Regex("\\bbn\\b", RegexOption.IGNORE_CASE) to "bạn",
            Regex("\\bj\\b", RegexOption.IGNORE_CASE) to "gì",
            Regex("\\b(?:ko|khong|k)\\b", RegexOption.IGNORE_CASE) to "không",
            Regex("\\b(?:dc|đc|duoc)\\b", RegexOption.IGNORE_CASE) to "được",
            Regex("\\b(?:mk|mik)\\b", RegexOption.IGNORE_CASE) to "mình",
            Regex("\\bvs\\b", RegexOption.IGNORE_CASE) to "với",
            Regex("\\bntn\\b", RegexOption.IGNORE_CASE) to "như thế nào",
            Regex("\\btieng\\s+anh\\b", RegexOption.IGNORE_CASE) to "tiếng Anh",
            Regex("\\btieng\\s+viet\\b", RegexOption.IGNORE_CASE) to "tiếng Việt",
            Regex("\\bnghia\\s+la\\b", RegexOption.IGNORE_CASE) to "nghĩa là"
        )
        for ((re, rep) in rules) {
            s = s.replace(re, rep)
        }
        return s.trim()
    }

    fun solveMathOrNull(folded: String): String? {
        val sqrtMatch = Regex("(?:can bac hai cua|can cua|sqrt)\\s*\\(?\\s*(\\d+(?:\\.\\d+)?)\\s*\\)?").find(folded)
        if (sqrtMatch != null) {
            val v = sqrtMatch.groupValues[1].toDoubleOrNull() ?: return null
            val ans = sqrt(v)
            val disp = if (ans % 1.0 == 0.0) ans.toLong().toString() else String.format(Locale.US, "%.2f", ans)
            return "Căn bậc hai của ${sqrtMatch.groupValues[1]} là $disp (The square root is $disp)."
        }

        val normalized = folded
            .replace(",", ".")
            .replace(Regex("(\\d)\\s*(?:cong|plus)\\s*(\\d)"), "$1 + $2")
            .replace(Regex("(\\d)\\s*(?:tru|minus)\\s*(\\d)"), "$1 - $2")
            .replace(Regex("(\\d)\\s*(?:nhan|x|×|times)\\s*(\\d)"), "$1 * $2")
            .replace(Regex("(\\d)\\s*(?:chia|÷|:|divided by)\\s*(\\d)"), "$1 / $2")

        val opMatch = Regex("(\\d+(?:\\.\\d+)?)\\s*([+\\-*/])\\s*(\\d+(?:\\.\\d+)?)").find(normalized)
        if (opMatch != null) {
            val a = opMatch.groupValues[1].toDoubleOrNull() ?: return null
            val op = opMatch.groupValues[2]
            val b = opMatch.groupValues[3].toDoubleOrNull() ?: return null
            if (op == "/" && b == 0.0) return "Không thể chia một số cho 0 được bạn nhé!"
            val res = when (op) {
                "+" -> a + b
                "-" -> a - b
                "*" -> a * b
                "/" -> a / b
                else -> return null
            }
            val dispA = if (a % 1.0 == 0.0) a.toLong().toString() else a.toString()
            val dispB = if (b % 1.0 == 0.0) b.toLong().toString() else b.toString()
            val dispRes = if (res % 1.0 == 0.0) res.toLong().toString() else String.format(Locale.US, "%.2f", res)
            return "Kết quả phép tính: $dispA $op $dispB = $dispRes."
        }
        return null
    }

    fun localSmartReply(
        query: String,
        pet: PetSpecies = PetSpecies.PENGUIN,
        currentWord: WordItem? = null
    ): String? {
        val expanded = expandShorthand(query)
        val f = foldAccents(expanded)

        solveMathOrNull(f)?.let { return it }

        if (Regex("^(?:xin chao|chao|chao ban|hello|hi|hey)(?:\\s+\\w+){0,2}[!?.]*$").matches(f)) {
            return "Chào bạn! Mình là ${pet.labelVi}. Bạn muốn tra từ vựng bất kỳ, dịch câu Anh – Việt, hỏi ngữ pháp, giải toán hay tìm hiểu khoa học cứ hỏi mình nhé!"
        }
        if (f.contains("ban ten gi") || f.contains("ban la ai") || f.contains("what is your name")) {
            return "Mình là ${pet.labelVi} (${pet.descVi}), thích ăn ${pet.foodNameVi} và luôn sẵn sàng giải đáp mọi câu hỏi của bạn!"
        }
        if (f.contains("may gio") || f.contains("hom nay ngay") || f.contains("what time")) {
            val sdf = SimpleDateFormat("HH:mm - dd/MM/yyyy", Locale.US)
            return "Hiện tại là ${sdf.format(Date())}."
        }
        if (f.contains("sheep") && f.contains("ship")) {
            return "SHEEP (/ʃiːp/ - con cừu) đọc nguyên âm /iː/ kéo dài, còn SHIP (/ʃɪp/ - con tàu) đọc âm /ɪ/ ngắn gọn."
        }
        if (f.contains("hien tai don") || f.contains("present simple")) {
            return "Thì Hiện tại đơn: I/You/We/They + V | He/She/It + V(s/es). Dùng cho thói quen & sự thật. Ví dụ: She walks to school every day."
        }
        if (f.contains("hien tai tiep dien") || f.contains("present continuous")) {
            return "Thì Hiện tại tiếp diễn: S + am/is/are + V-ing. Diễn tả việc đang xảy ra. Ví dụ: I am learning English right now."
        }
        if (f.contains("qua khu don") || f.contains("past simple")) {
            return "Thì Quá khứ đơn: S + V-ed / V2. Diễn tả việc đã kết thúc trong quá khứ. Ví dụ: We visited the zoo yesterday."
        }
        if (Regex("\\bin\\s+on\\s+at\\b").containsMatchIn(f)) {
            return "Mẹo nhớ IN / ON / AT: IN đi với tháng, năm, mùa, buổi (in May); ON đi với thứ, ngày (on Monday); AT đi với giờ giấc, địa điểm cụ thể (at 7 o'clock)."
        }
        if (f.contains("dung a va an") || f.contains("phan biet a va an")) {
            return "Dùng AN trước âm nguyên âm (u, e, o, a, i) như 'an apple, an orange'; dùng A trước âm phụ âm như 'a cat, a book'."
        }
        if (f.contains("tai sao bau troi") && f.contains("xanh")) {
            return "Bầu trời màu xanh vì khí quyển Trái Đất tán xạ ánh sáng màu xanh lam từ Mặt Trời mạnh hơn các màu khác. Tiếng Anh: BLUE SKY (/bluː skaɪ/)."
        }
        if (f.contains("cau vong") && f.contains("mau")) {
            return "Cầu vồng (RAINBOW /ˈreɪn.bəʊ/) có 7 màu: Red (Đỏ), Orange (Cam), Yellow (Vàng), Green (Lục), Blue (Lam), Indigo (Chàm), Violet (Tím)."
        }
        if (f.contains("ke chuyen") || f.contains("story")) {
            return "Truyện ngắn Rùa và Thỏ: 'A slow tortoise kept walking step by step while the fast hare fell asleep, and the tortoise won!' — Bài học: Slow and steady wins the race (Chậm mà chắc)."
        }
        if (f.contains("do vui") || f.contains("cau do")) {
            return "Đố bạn: What animal has a very long trunk and big ears? (Con vật nào có vòi dài và tai to?) — Đáp án tiếng Anh là ELEPHANT (/ˈɛl.ɪ.fənt/ - Con voi)!"
        }

        val cleanedTarget = expanded
            .replace(Regex("\\s+(?:tiếng anh là gì|nghĩa là gì|là gì|đọc sao)[?.!]*$", RegexOption.IGNORE_CASE), "")
            .trim()

        val exactWord = VocabularyRepository.allWords.firstOrNull {
            it.english.equals(cleanedTarget, ignoreCase = true) ||
                foldAccents(it.vietnamese) == foldAccents(cleanedTarget)
        }
        if (exactWord != null) {
            return "${exactWord.english} (${exactWord.ipa}) nghĩa là \"${exactWord.vietnamese}\". Ví dụ: \"Look! It is a ${exactWord.english.lowercase()}.\""
        }

        if (f == "goi y" && currentWord != null) {
            return "Từ đang học là ${currentWord.english} (${currentWord.ipa}) nghĩa là \"${currentWord.vietnamese}\"."
        }
        return null
    }

    private fun httpGetText(urlStr: String, timeoutMs: Int = 5500): String? {
        return try {
            val conn = (URL(urlStr).openConnection() as HttpURLConnection).apply {
                requestMethod = "GET"
                setRequestProperty("User-Agent", "PingoEnglishAndroid/5.1")
                connectTimeout = timeoutMs
                readTimeout = timeoutMs
            }
            if (conn.responseCode == 200) {
                conn.inputStream.bufferedReader().use { it.readText() }
            } else null
        } catch (_: Exception) {
            null
        }
    }

    private fun translateGtx(text: String, sl: String, tl: String): Pair<String, String>? {
        val enc = URLEncoder.encode(text, "UTF-8")
        val raw = httpGetText("https://translate.googleapis.com/translate_a/single?client=gtx&sl=$sl&tl=$tl&dt=t&q=$enc")
            ?: return null
        return try {
            val arr = JSONArray(raw)
            val segs = arr.optJSONArray(0) ?: return null
            val sb = StringBuilder()
            for (i in 0 until segs.length()) {
                val seg = segs.optJSONArray(i)
                if (seg != null) sb.append(seg.optString(0, ""))
            }
            val detected = arr.optString(2, sl)
            val res = sb.toString().trim()
            if (res.isNotEmpty()) res to detected else null
        } catch (_: Exception) {
            null
        }
    }

    private fun lookupIpaAndExample(enWord: String): Pair<String, String>? {
        val clean = enWord.lowercase(Locale.US)
            .replace(Regex("^(?:a|an|the|to)\\s+"), "")
            .replace(Regex("[^a-z\\- ]"), "")
            .trim()
        if (clean.isEmpty() || clean.split(" ").size > 2) return null
        val raw = httpGetText("https://api.dictionaryapi.dev/api/v2/entries/en/${URLEncoder.encode(clean, "UTF-8")}")
            ?: return null
        return try {
            val entry = JSONArray(raw).optJSONObject(0) ?: return null
            var ipa = entry.optString("phonetic", "")
            if (ipa.isBlank()) {
                val phs = entry.optJSONArray("phonetics")
                if (phs != null) {
                    for (i in 0 until phs.length()) {
                        val t = phs.optJSONObject(i)?.optString("text", "") ?: ""
                        if (t.isNotBlank()) { ipa = t; break }
                    }
                }
            }
            var ex = ""
            val meanings = entry.optJSONArray("meanings")
            if (meanings != null) {
                for (i in 0 until meanings.length()) {
                    val defs = meanings.optJSONObject(i)?.optJSONArray("definitions") ?: continue
                    for (j in 0 until defs.length()) {
                        val e = defs.optJSONObject(j)?.optString("example", "") ?: ""
                        if (e.isNotBlank()) { ex = e; break }
                    }
                    if (ex.isNotBlank()) break
                }
            }
            (ipa.ifBlank { "/$clean/" }) to ex
        } catch (_: Exception) {
            null
        }
    }

    private fun searchWikipediaVi(topic: String): Pair<String, String>? {
        val enc = URLEncoder.encode(topic, "UTF-8")
        val raw = httpGetText("https://vi.wikipedia.org/w/api.php?action=query&format=json&prop=extracts&exintro=1&explaintext=1&exsentences=2&generator=search&gsrsearch=$enc&gsrlimit=1")
            ?: return null
        return try {
            val pages = JSONObject(raw).optJSONObject("query")?.optJSONObject("pages") ?: return null
            val keys = pages.keys()
            if (!keys.hasNext()) return null
            val first = pages.optJSONObject(keys.next()) ?: return null
            val title = first.optString("title", "")
            val extract = first.optString("extract", "").trim().replace(Regex("\\s+"), " ")
            if (extract.length > 25) title to extract else null
        } catch (_: Exception) {
            null
        }
    }

    suspend fun askGeminiOrOffline(
        userText: String,
        apiKey: String,
        pet: PetSpecies = PetSpecies.PENGUIN,
        currentWord: WordItem? = null
    ): String {
        return withContext(Dispatchers.IO) {
            // 1. Optional user-supplied Gemini API key
            if (apiKey.isNotBlank()) {
                try {
                    val url = URL("https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash:generateContent?key=$apiKey")
                    val conn = (url.openConnection() as HttpURLConnection).apply {
                        requestMethod = "POST"
                        setRequestProperty("Content-Type", "application/json")
                        doOutput = true
                        connectTimeout = 7500
                        readTimeout = 7500
                    }
                    val prompt = "Bạn là ${pet.labelVi}, bạn đồng hành thông minh của học sinh Việt Nam. Trả lời chính xác mọi câu hỏi (tiếng Anh, dịch câu, toán, khoa học, đời sống) ngắn gọn 2-3 câu, tự nhiên. Câu hỏi: $userText"
                    val body = JSONObject().put(
                        "contents",
                        JSONArray().put(
                            JSONObject().put("parts", JSONArray().put(JSONObject().put("text", prompt)))
                        )
                    )
                    conn.outputStream.use { it.write(body.toString().toByteArray()) }
                    if (conn.responseCode == 200) {
                        val json = JSONObject(conn.inputStream.bufferedReader().readText())
                        val text = json.optJSONArray("candidates")
                            ?.optJSONObject(0)
                            ?.optJSONObject("content")
                            ?.optJSONArray("parts")
                            ?.optJSONObject(0)
                            ?.optString("text")
                        if (!text.isNullOrBlank()) return@withContext text.trim()
                    }
                } catch (_: Exception) {}
            }

            // 2. Fast built-in smart engine (math, grammar, persona, stories, science, core words)
            localSmartReply(userText, pet, currentWord)?.let { return@withContext it }

            val expanded = expandShorthand(userText)
            val folded = foldAccents(expanded)
            val hasLangCue = Regex("(?:tieng anh|tieng viet|\\bdich\\b|nghia la|phat am|doc sao|translate|\\bmean\\b)").containsMatchIn(folded)
            val isKnowledgeCue = !hasLangCue && Regex("(?:tai sao|vi sao|la ai|o dau|khi nao|ai phat minh|thu do|la gi)").containsMatchIn(folded)

            // 3. Wikipedia World-Knowledge Q&A
            if (isKnowledgeCue) {
                val entity = expanded
                    .replace(Regex("^(?:cho mình hỏi|hãy kể về|tại sao|vì sao)\\s+", RegexOption.IGNORE_CASE), "")
                    .replace(Regex("\\s+(?:là gì|là ai|ở đâu|như thế nào)[?.!]*$", RegexOption.IGNORE_CASE), "")
                    .trim()
                val enTr = translateGtx(entity, "vi", "en")
                val restoredVi = if (enTr != null) translateGtx(enTr.first, "en", "vi")?.first ?: entity else entity
                val wiki = searchWikipediaVi(restoredVi)
                if (wiki != null) {
                    val enLabel = enTr?.first?.uppercase(Locale.US) ?: ""
                    return@withContext "${wiki.first}: ${wiki.second}" +
                        if (enLabel.isNotBlank()) "\n• Từ tiếng Anh liên quan: $enLabel" else ""
                }
            }

            // 4. Universal Live Bilingual Translation + 150k-word IPA Dictionary
            val targetPhrase = expanded
                .replace(Regex("^(?:hãy dịch|dịch câu|dịch từ|dịch|translate)\\s*[:\\-]?\\s*", RegexOption.IGNORE_CASE), "")
                .replace(Regex("\\s+(?:trong tiếng anh là gì|tiếng anh là gì|tiếng anh đọc sao|tiếng anh|sang tiếng anh)[?.!]*$", RegexOption.IGNORE_CASE), "")
                .replace(Regex("\\s+(?:tiếng việt là gì|nghĩa là gì|là gì|đọc sao|sang tiếng việt)[?.!]*$", RegexOption.IGNORE_CASE), "")
                .trim()
                .ifBlank { expanded }

            val wantsEnToVi = Regex("(?:tieng viet|nghia la|\\bmean\\b)").containsMatchIn(folded)
            val autoEn = translateGtx(targetPhrase, if (wantsEnToVi) "en" else "auto", "en")
            if (autoEn != null) {
                val isInputEn = wantsEnToVi || (autoEn.second == "en" && foldAccents(targetPhrase) == targetPhrase.lowercase(Locale.US))
                if (isInputEn) {
                    val viTr = translateGtx(targetPhrase, "en", "vi")?.first ?: ""
                    val dict = lookupIpaAndExample(targetPhrase)
                    if (dict != null && viTr.isNotBlank()) {
                        val exPart = if (dict.second.isNotBlank()) "\n• Ví dụ: \"${dict.second}\"" else ""
                        return@withContext "${targetPhrase.uppercase(Locale.US)} (${dict.first}) có nghĩa là \"$viTr\".$exPart"
                    }
                    if (viTr.isNotBlank()) {
                        return@withContext "Tiếng Anh: \"$targetPhrase\"\nTiếng Việt: \"$viTr\""
                    }
                } else {
                    val enOut = autoEn.first
                    val dict = lookupIpaAndExample(enOut)
                    if (dict != null && targetPhrase.split(" ").size <= 4) {
                        val exPart = if (dict.second.isNotBlank()) "\n• Ví dụ: \"${dict.second}\"" else ""
                        return@withContext "\"$targetPhrase\" trong tiếng Anh là ${enOut.uppercase(Locale.US)} (${dict.first}).$exPart"
                    }
                    return@withContext "Diễn đạt sang tiếng Anh:\n\"$enOut\""
                }
            }

            "Hiện thiết bị đang ngoại tuyến. Khi có mạng bạn có thể hỏi bất kỳ từ vựng, dịch câu hay kiến thức khoa học; khi ngoại tuyến bạn vẫn hỏi được phép tính toán, ngữ pháp, đố vui và kho từ cốt lõi nhé!"
        }
    }
}
