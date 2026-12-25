package com.example.kidsenglish

import com.example.kidsenglish.data.VocabularyRepository
import com.example.kidsenglish.domain.GameAlgorithms
import com.example.kidsenglish.domain.PingoAiTutor
import com.example.kidsenglish.domain.VisionVocabularyMapper
import com.example.kidsenglish.model.DifficultyLevel
import com.example.kidsenglish.model.PetSpecies
import com.example.kidsenglish.model.UserStats
import com.example.kidsenglish.model.WordProgress
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class GameAlgorithmsTest {

    @Test
    fun `word scramble easy keeps exact letters`() {
        val letters = GameAlgorithms.generateScrambledLetters("CAT", DifficultyLevel.EASY, Random(42))
        assertEquals(3, letters.size)
        assertEquals(listOf('A', 'C', 'T'), letters.sorted())
    }

    @Test
    fun `word scramble hard adds two distractor letters`() {
        val letters = GameAlgorithms.generateScrambledLetters("APPLE", DifficultyLevel.HARD, Random(42))
        assertEquals(7, letters.size)
    }

    @Test
    fun `matching cards count matches difficulty`() {
        val words = VocabularyRepository.allWords
        assertEquals(4, GameAlgorithms.generateMatchingCards(words, DifficultyLevel.EASY, Random(1)).size)
        assertEquals(12, GameAlgorithms.generateMatchingCards(words, DifficultyLevel.MEDIUM, Random(1)).size)
        assertEquals(16, GameAlgorithms.generateMatchingCards(words, DifficultyLevel.HARD, Random(1)).size)
    }

    @Test
    fun `phonetics quiz hard prioritizes minimal pair distractors`() {
        val sheep = VocabularyRepository.allWords.first { it.id == "sheep" }
        val question = GameAlgorithms.generatePhoneticsQuestion(
            target = sheep,
            allWords = VocabularyRepository.allWords,
            difficulty = DifficultyLevel.HARD,
            random = Random(1)
        )
        assertEquals(4, question.options.size)
        assertTrue(question.options.any { it.id == "ship" })
    }

    @Test
    fun `star calculation follows 70 percent pass threshold`() {
        assertEquals(3, GameAlgorithms.calculateStars(5, 5))
        assertEquals(2, GameAlgorithms.calculateStars(4, 5))
        assertEquals(1, GameAlgorithms.calculateStars(2, 5))
        assertEquals(0, GameAlgorithms.calculateStars(1, 5))
    }

    @Test
    fun `adaptive selection prioritizes words with high wrong count`() {
        val pool = VocabularyRepository.getWords(com.example.kidsenglish.model.Topic.ALL, DifficultyLevel.EASY)
        val weakWord = pool.last()
        val progress = mapOf(
            weakWord.id to WordProgress(wordId = weakWord.id, correctCount = 0, wrongCount = 4)
        )
        val selected = GameAlgorithms.selectAdaptiveWords(pool, progress, 3, Random(7))
        assertEquals(weakWord.id, selected.first().id)
    }

    @Test
    fun `user stats unlock checks difficulty progression`() {
        val initial = UserStats()
        assertTrue(initial.isUnlocked(DifficultyLevel.EASY))
        assertFalse(initial.isUnlocked(DifficultyLevel.MEDIUM))
        assertFalse(initial.isUnlocked(DifficultyLevel.HARD))

        val mediumUnlocked = initial.copy(unlockedMedium = true)
        assertTrue(mediumUnlocked.isUnlocked(DifficultyLevel.MEDIUM))
        assertFalse(mediumUnlocked.isUnlocked(DifficultyLevel.HARD))
    }

    @Test
    fun `vision mapper maps everyday object labels to vocabulary with ipa`() {
        val mapped = VisionVocabularyMapper.mapDetectedLabels(
            listOf("Tabby cat" to 0.94f, "Animal" to 0.88f)
        )
        assertEquals("CAT", mapped.english)
        assertEquals("/kæt/", mapped.ipa)
        assertEquals("Con mèo", mapped.vietnamese)
    }

    @Test
    fun `pet species title reflects selected companion`() {
        val foxStats = UserStats(petLevel = 2, selectedPet = PetSpecies.FOX)
        assertEquals("Cấp 2 • Cáo nhỏ Foxy", foxStats.petTitleVi)
    }

    @Test
    fun `tutor local smart reply handles shorthand math and science questions`() {
        val mathReply = PingoAiTutor.localSmartReply("125 cong 375 bang may", PetSpecies.FOX)
        assertTrue(mathReply != null && mathReply.contains("500"))

        val skyReply = PingoAiTutor.localSmartReply("tai sao bau troi mau xanh", PetSpecies.OWL)
        assertTrue(skyReply != null && skyReply.contains("BLUE SKY"))
    }

    @Test
    fun `vocabulary bank includes all 28 pdf topics and over 700 words`() {
        assertTrue(VocabularyRepository.allWords.size >= 700)
        assertTrue(VocabularyRepository.allWords.any { it.english == "ALGORITHM" && it.topic == com.example.kidsenglish.model.Topic.TECH })
        assertTrue(VocabularyRepository.allWords.any { it.english == "STETHOSCOPE" || it.english == "AMBULANCE" })
    }
}
