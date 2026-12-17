package com.example.kidsenglish.domain

import com.example.kidsenglish.data.VocabularyRepository
import com.example.kidsenglish.model.WordItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

object PingoAiTutor {

    fun offlineReply(query: String, currentWord: WordItem? = null): String {
        val q = query.trim().lowercase()
        val matched = VocabularyRepository.allWords.firstOrNull {
            q.contains(it.english.lowercase()) || q.contains(it.vietnamese.lowercase())
        }
        if (matched != null) {
            return "🐧 Từ ${matched.english} (${matched.ipa}) ${matched.emoji} nghĩa là \"${matched.vietnamese}\". Ví dụ: \"Look! It is a ${matched.english.lowercase()}!\""
        }
        if (q.contains("chào") || q.contains("hello") || q.contains("hi")) {
            return "🐧 Hello bé! Hôm nay bé muốn học từ vựng chủ đề nào nè?"
        }
        if (currentWord != null) {
            return "🐧 Từ đang học là ${currentWord.english} (${currentWord.ipa}) nghĩa là \"${currentWord.vietnamese}\" ${currentWord.emoji}. Bé đọc to cùng Pingo nhé!"
        }
        return "🐧 Bé có thể gõ bất kỳ từ tiếng Anh nào (vd: CAT, APPLE, SHEEP...) để Pingo dịch nghĩa và đặt câu ví dụ nhé!"
    }

    suspend fun askGeminiOrOffline(
        userText: String,
        apiKey: String,
        currentWord: WordItem? = null
    ): String {
        if (apiKey.isBlank()) return offlineReply(userText, currentWord)
        return withContext(Dispatchers.IO) {
            try {
                val url = URL("https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash:generateContent?key=$apiKey")
                val conn = (url.openConnection() as HttpURLConnection).apply {
                    requestMethod = "POST"
                    setRequestProperty("Content-Type", "application/json")
                    doOutput = true
                    connectTimeout = 8000
                    readTimeout = 8000
                }
                val ctx = currentWord?.let { "Từ hiện tại bé đang học: ${it.english} (${it.ipa}, nghĩa: ${it.vietnamese})." } ?: ""
                val prompt = "Bạn là Pingo, chú chim cánh cụt gia sư tiếng Anh vui vẻ cho trẻ em Việt Nam. Trả lời ngắn gọn 2-3 câu. $ctx Bé hỏi: $userText"
                val body = JSONObject().put(
                    "contents",
                    JSONArray().put(
                        JSONObject().put(
                            "parts",
                            JSONArray().put(JSONObject().put("text", prompt))
                        )
                    )
                )
                conn.outputStream.use { it.write(body.toString().toByteArray()) }
                if (conn.responseCode == 200) {
                    val response = conn.inputStream.bufferedReader().readText()
                    val json = JSONObject(response)
                    val text = json.optJSONArray("candidates")
                        ?.optJSONObject(0)
                        ?.optJSONObject("content")
                        ?.optJSONArray("parts")
                        ?.optJSONObject(0)
                        ?.optString("text")
                    if (!text.isNullOrBlank()) return@withContext text
                }
                offlineReply(userText, currentWord)
            } catch (_: Exception) {
                offlineReply(userText, currentWord)
            }
        }
    }
}
