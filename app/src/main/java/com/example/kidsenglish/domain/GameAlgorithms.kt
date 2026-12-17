package com.example.kidsenglish.domain

import com.example.kidsenglish.model.DifficultyLevel
import com.example.kidsenglish.model.WordItem
import com.example.kidsenglish.model.WordProgress
import kotlin.random.Random

data class MatchingCard(
    val uid: Int,
    val wordId: String,
    val displayText: String,
    val isPicture: Boolean,
    val spokenWord: String,
    val isFlipped: Boolean = false,
    val isMatched: Boolean = false
)

data class PhoneticsQuestion(
    val target: WordItem,
    val options: List<WordItem>
)

object GameAlgorithms {

    /**
     * Fisher-Yates shuffle on characters of [word].
     * On HARD difficulty, adds 2 distractor letters to increase challenge.
     * Guarantees the scrambled order differs from the original word when length > 1.
     */
    fun generateScrambledLetters(
        word: String,
        difficulty: DifficultyLevel,
        random: Random = Random.Default
    ): List<Char> {
        val clean = word.uppercase().filter { it.isLetter() }
        val pool = clean.toMutableList()

        if (difficulty == DifficultyLevel.HARD) {
            val alphabet = ('A'..'Z').filter { it !in clean }
            repeat(2) {
                if (alphabet.isNotEmpty()) {
                    pool.add(alphabet[random.nextInt(alphabet.size)])
                }
            }
        }

        // Fisher-Yates shuffle
        for (i in pool.size - 1 downTo 1) {
            val j = random.nextInt(i + 1)
            val tmp = pool[i]
            pool[i] = pool[j]
            pool[j] = tmp
        }

        // Avoid identical order to the answer if possible
        if (pool.joinToString("") == clean && pool.size > 1) {
            val tmp = pool[0]
            pool[0] = pool[1]
            pool[1] = tmp
        }

        return pool
    }

    /**
     * Generates card pairs for the Picture Matching game:
     * - EASY: 2 pairs (2x2 grid)
     * - MEDIUM: 6 pairs (3x4 grid)
     * - HARD: 8 pairs (4x4 grid)
     */
    fun generateMatchingCards(
        availableWords: List<WordItem>,
        difficulty: DifficultyLevel,
        random: Random = Random.Default
    ): List<MatchingCard> {
        val pairCount = when (difficulty) {
            DifficultyLevel.EASY -> 2
            DifficultyLevel.MEDIUM -> 6
            DifficultyLevel.HARD -> 8
        }.coerceAtMost(availableWords.size)

        val selected = availableWords.shuffled(random).take(pairCount)
        val cards = mutableListOf<MatchingCard>()
        var uidCounter = 0

        selected.forEach { word ->
            cards.add(
                MatchingCard(
                    uid = uidCounter++,
                    wordId = word.id,
                    displayText = word.emoji,
                    isPicture = true,
                    spokenWord = word.english
                )
            )
            cards.add(
                MatchingCard(
                    uid = uidCounter++,
                    wordId = word.id,
                    displayText = word.english,
                    isPicture = false,
                    spokenWord = word.english
                )
            )
        }

        return cards.shuffled(random)
    }

    /**
     * Generates a Phonetics/Listening quiz question:
     * - EASY: 2 options (clear contrast)
     * - MEDIUM: 4 options
     * - HARD: 4 options, prioritizing minimal pairs / phonetically similar distractors
     */
    fun generatePhoneticsQuestion(
        target: WordItem,
        allWords: List<WordItem>,
        difficulty: DifficultyLevel,
        random: Random = Random.Default
    ): PhoneticsQuestion {
        val optionCount = if (difficulty == DifficultyLevel.EASY) 2 else 4
        val others = allWords.filter { it.id != target.id }

        val distractors = if (difficulty == DifficultyLevel.HARD) {
            val similar = others.filter { it.id in target.similarPairIds }
            val remaining = others.filter { it.id !in target.similarPairIds }.shuffled(random)
            (similar + remaining).take(optionCount - 1)
        } else {
            others.shuffled(random).take(optionCount - 1)
        }

        val options = (listOf(target) + distractors).shuffled(random)
        return PhoneticsQuestion(target = target, options = options)
    }

    /**
     * Adaptive word selection (Spaced Repetition):
     * Prioritizes words with higher wrongCount / lower correctCount,
     * while keeping randomness among words of similar priority.
     */
    fun selectAdaptiveWords(
        pool: List<WordItem>,
        progressMap: Map<String, WordProgress>,
        count: Int,
        random: Random = Random.Default
    ): List<WordItem> {
        return pool
            .shuffled(random)
            .sortedByDescending { word ->
                val p = progressMap[word.id]
                if (p == null) {
                    1 // Unseen words get slight priority
                } else {
                    (p.wrongCount * 3) - p.correctCount
                }
            }
            .take(count)
    }

    /**
     * Calculates 0..3 stars based on accuracy. Passing threshold is >= 70%.
     */
    fun calculateStars(correct: Int, total: Int): Int {
        if (total <= 0) return 0
        val ratio = correct.toFloat() / total.toFloat()
        return when {
            ratio >= 0.9f -> 3
            ratio >= 0.7f -> 2
            ratio >= 0.4f -> 1
            else -> 0
        }
    }
}
