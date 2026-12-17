package com.example.kidsenglish.data

import android.content.Context
import com.example.kidsenglish.model.DifficultyLevel
import com.example.kidsenglish.model.UserStats
import com.example.kidsenglish.model.WordProgress

class ProgressManager(context: Context) {
    private val prefs = context.getSharedPreferences("kids_english_prefs", Context.MODE_PRIVATE)

    fun loadStats(): UserStats {
        val stars = prefs.getInt(KEY_STARS, 0)
        val games = prefs.getInt(KEY_GAMES, 0)
        val unlockedMedium = prefs.getBoolean(KEY_UNLOCK_MEDIUM, false)
        val unlockedHard = prefs.getBoolean(KEY_UNLOCK_HARD, false)
        val rawProgress = prefs.getString(KEY_WORD_PROGRESS, "") ?: ""

        val map = mutableMapOf<String, WordProgress>()
        if (rawProgress.isNotBlank()) {
            rawProgress.split(";").forEach { entry ->
                val parts = entry.split(",")
                if (parts.size == 3) {
                    val id = parts[0]
                    val ok = parts[1].toIntOrNull() ?: 0
                    val wrong = parts[2].toIntOrNull() ?: 0
                    map[id] = WordProgress(wordId = id, correctCount = ok, wrongCount = wrong)
                }
            }
        }

        return UserStats(
            totalStars = stars,
            gamesPlayed = games,
            unlockedMedium = unlockedMedium,
            unlockedHard = unlockedHard,
            wordProgress = map
        )
    }

    fun recordWordResult(wordId: String, isCorrect: Boolean): UserStats {
        val current = loadStats()
        val prev = current.wordProgress[wordId] ?: WordProgress(wordId)
        val updated = if (isCorrect) {
            prev.copy(correctCount = prev.correctCount + 1)
        } else {
            prev.copy(wrongCount = prev.wrongCount + 1)
        }
        val newMap = current.wordProgress.toMutableMap().apply { put(wordId, updated) }
        saveWordMap(newMap)
        return current.copy(wordProgress = newMap)
    }

    fun recordGameCompletion(
        difficulty: DifficultyLevel,
        starsEarned: Int
    ): UserStats {
        val current = loadStats()
        val newStars = current.totalStars + starsEarned
        val newGames = current.gamesPlayed + 1
        // >= 2 stars (>= 70%) unlocks the next difficulty level
        val unlockMedium = current.unlockedMedium || (difficulty == DifficultyLevel.EASY && starsEarned >= 2)
        val unlockHard = current.unlockedHard || (difficulty == DifficultyLevel.MEDIUM && starsEarned >= 2)

        prefs.edit()
            .putInt(KEY_STARS, newStars)
            .putInt(KEY_GAMES, newGames)
            .putBoolean(KEY_UNLOCK_MEDIUM, unlockMedium)
            .putBoolean(KEY_UNLOCK_HARD, unlockHard)
            .apply()

        return current.copy(
            totalStars = newStars,
            gamesPlayed = newGames,
            unlockedMedium = unlockMedium,
            unlockedHard = unlockHard
        )
    }

    fun unlockAllLevels(): UserStats {
        prefs.edit()
            .putBoolean(KEY_UNLOCK_MEDIUM, true)
            .putBoolean(KEY_UNLOCK_HARD, true)
            .apply()
        return loadStats()
    }

    private fun saveWordMap(map: Map<String, WordProgress>) {
        val serialized = map.values.joinToString(";") { "${it.wordId},${it.correctCount},${it.wrongCount}" }
        prefs.edit().putString(KEY_WORD_PROGRESS, serialized).apply()
    }

    private companion object {
        const val KEY_STARS = "total_stars"
        const val KEY_GAMES = "games_played"
        const val KEY_UNLOCK_MEDIUM = "unlock_medium"
        const val KEY_UNLOCK_HARD = "unlock_hard"
        const val KEY_WORD_PROGRESS = "word_progress"
    }
}
