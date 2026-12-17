package com.example.kidsenglish.data

import android.content.Context
import com.example.kidsenglish.model.DifficultyLevel
import com.example.kidsenglish.model.PetHat
import com.example.kidsenglish.model.PetSpecies
import com.example.kidsenglish.model.UserStats
import com.example.kidsenglish.model.WordProgress

class ProgressManager(context: Context) {
    private val prefs = context.getSharedPreferences("kids_english_prefs_v3", Context.MODE_PRIVATE)

    fun loadStats(): UserStats {
        val stars = prefs.getInt(KEY_STARS, 2)
        val games = prefs.getInt(KEY_GAMES, 0)
        val streak = prefs.getInt(KEY_STREAK, 0)
        val treats = prefs.getInt(KEY_TREATS, 3)
        val petXp = prefs.getInt(KEY_PET_XP, 20)
        val petLv = prefs.getInt(KEY_PET_LV, 1)
        val petName = prefs.getString(KEY_PET_SPECIES, PetSpecies.PENGUIN.name) ?: PetSpecies.PENGUIN.name
        val petSpecies = runCatching { PetSpecies.valueOf(petName) }.getOrDefault(PetSpecies.PENGUIN)
        val hatName = prefs.getString(KEY_HAT, PetHat.BOW.name) ?: PetHat.BOW.name
        val hat = runCatching { PetHat.valueOf(hatName) }.getOrDefault(PetHat.BOW)
        val ownedRaw = prefs.getString(KEY_OWNED_HATS, "BOW,SNOW") ?: "BOW,SNOW"
        val owned = ownedRaw.split(",")
            .mapNotNull { runCatching { PetHat.valueOf(it) }.getOrNull() }
            .toSet() + setOf(PetHat.BOW, PetHat.SNOW)
        val scannedRaw = prefs.getString(KEY_SCANNED_WORDS, "") ?: ""
        val scannedList = scannedRaw.split(",").filter { it.isNotBlank() }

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
            streak = streak,
            treats = treats,
            petXp = petXp,
            petLevel = petLv,
            selectedPet = petSpecies,
            selectedHat = hat,
            ownedHats = owned,
            scannedWords = scannedList,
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
        val newStreak = if (isCorrect) current.streak + 1 else 0
        val newTreats = if (isCorrect) current.treats + 1 else current.treats
        val newMap = current.wordProgress.toMutableMap().apply { put(wordId, updated) }

        prefs.edit()
            .putInt(KEY_STREAK, newStreak)
            .putInt(KEY_TREATS, newTreats)
            .putString(KEY_WORD_PROGRESS, serializeWordMap(newMap))
            .apply()

        return current.copy(streak = newStreak, treats = newTreats, wordProgress = newMap)
    }

    fun feedPet(): UserStats {
        val current = loadStats()
        if (current.treats <= 0) return current
        var newXp = current.petXp + 25
        var newLv = current.petLevel
        if (newXp >= 100) {
            newLv++
            newXp -= 100
        }
        val newTreats = current.treats - 1
        prefs.edit()
            .putInt(KEY_TREATS, newTreats)
            .putInt(KEY_PET_XP, newXp)
            .putInt(KEY_PET_LV, newLv)
            .apply()
        return current.copy(treats = newTreats, petXp = newXp, petLevel = newLv)
    }

    fun selectPetSpecies(species: PetSpecies): UserStats {
        val current = loadStats()
        prefs.edit().putString(KEY_PET_SPECIES, species.name).apply()
        return current.copy(selectedPet = species)
    }

    fun recordScannedWord(wordEn: String): UserStats {
        val current = loadStats()
        val updatedList = (listOf(wordEn.uppercase()) + current.scannedWords)
            .distinct()
            .take(20)
        val newStars = current.totalStars + 1
        val newTreats = current.treats + 1
        prefs.edit()
            .putInt(KEY_STARS, newStars)
            .putInt(KEY_TREATS, newTreats)
            .putString(KEY_SCANNED_WORDS, updatedList.joinToString(","))
            .apply()
        return current.copy(
            totalStars = newStars,
            treats = newTreats,
            scannedWords = updatedList
        )
    }

    fun selectOrBuyHat(hat: PetHat): UserStats {
        val current = loadStats()
        var stars = current.totalStars
        val owned = current.ownedHats.toMutableSet()
        if (hat !in owned) {
            if (stars < hat.costStars) return current
            stars -= hat.costStars
            owned.add(hat)
        }
        prefs.edit()
            .putInt(KEY_STARS, stars)
            .putString(KEY_HAT, hat.name)
            .putString(KEY_OWNED_HATS, owned.joinToString(",") { it.name })
            .apply()
        return current.copy(totalStars = stars, selectedHat = hat, ownedHats = owned)
    }

    fun recordGameCompletion(
        difficulty: DifficultyLevel,
        starsEarned: Int
    ): UserStats {
        val current = loadStats()
        val newStars = current.totalStars + starsEarned
        val newGames = current.gamesPlayed + 1
        var newXp = current.petXp + starsEarned * 12
        var newLv = current.petLevel
        if (newXp >= 100) {
            newLv++
            newXp -= 100
        }
        val unlockMedium = current.unlockedMedium || (difficulty == DifficultyLevel.EASY && starsEarned >= 2)
        val unlockHard = current.unlockedHard || (difficulty == DifficultyLevel.MEDIUM && starsEarned >= 2)

        prefs.edit()
            .putInt(KEY_STARS, newStars)
            .putInt(KEY_GAMES, newGames)
            .putInt(KEY_PET_XP, newXp)
            .putInt(KEY_PET_LV, newLv)
            .putBoolean(KEY_UNLOCK_MEDIUM, unlockMedium)
            .putBoolean(KEY_UNLOCK_HARD, unlockHard)
            .apply()

        return current.copy(
            totalStars = newStars,
            gamesPlayed = newGames,
            petXp = newXp,
            petLevel = newLv,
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

    private fun serializeWordMap(map: Map<String, WordProgress>): String =
        map.values.joinToString(";") { "${it.wordId},${it.correctCount},${it.wrongCount}" }

    private companion object {
        const val KEY_STARS = "total_stars"
        const val KEY_GAMES = "games_played"
        const val KEY_STREAK = "streak"
        const val KEY_TREATS = "treats"
        const val KEY_PET_XP = "pet_xp"
        const val KEY_PET_LV = "pet_lv"
        const val KEY_PET_SPECIES = "pet_species"
        const val KEY_HAT = "pet_hat"
        const val KEY_OWNED_HATS = "owned_hats"
        const val KEY_SCANNED_WORDS = "scanned_words"
        const val KEY_UNLOCK_MEDIUM = "unlock_medium"
        const val KEY_UNLOCK_HARD = "unlock_hard"
        const val KEY_WORD_PROGRESS = "word_progress"
    }
}
