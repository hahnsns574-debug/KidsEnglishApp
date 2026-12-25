package com.example.kidsenglish.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kidsenglish.data.VocabularyRepository
import com.example.kidsenglish.domain.GameAlgorithms
import com.example.kidsenglish.model.DifficultyLevel
import com.example.kidsenglish.model.Topic
import com.example.kidsenglish.model.WordProgress
import com.example.kidsenglish.ui.components.GameTopBar
import com.example.kidsenglish.ui.components.ResultDialog
import com.example.kidsenglish.ui.theme.CoralRed
import com.example.kidsenglish.ui.theme.DeepBlue
import com.example.kidsenglish.ui.theme.MintGreen
import com.example.kidsenglish.ui.theme.SkyBlue
import com.example.kidsenglish.ui.theme.SoftCream
import kotlinx.coroutines.delay

private data class LetterTile(val id: Int, val char: Char, val used: Boolean = false)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun WordScrambleScreen(
    difficulty: DifficultyLevel,
    topic: Topic,
    wordProgress: Map<String, WordProgress>,
    onSpeak: (String) -> Unit,
    onWordResult: (String, Boolean) -> Unit,
    onFinishStars: (Int) -> Unit,
    onBack: () -> Unit
) {
    var sessionSeed by remember { mutableIntStateOf(0) }
    val questions = remember(difficulty, topic, sessionSeed) {
        val rawPool = VocabularyRepository.getWords(topic, difficulty)
        val singleWords = rawPool.filter { it.english.matches(Regex("^[A-Z]{2,11}$")) }
        val pool = if (singleWords.size >= 4) singleWords else VocabularyRepository.allWords.filter { it.english.matches(Regex("^[A-Z]{2,11}$")) }
        GameAlgorithms.selectAdaptiveWords(pool, wordProgress, 5)
    }

    var currentIndex by remember(sessionSeed) { mutableIntStateOf(0) }
    var correctCount by remember(sessionSeed) { mutableIntStateOf(0) }
    var remainingSeconds by remember(sessionSeed) { mutableStateOf(difficulty.timeLimitSeconds) }
    var isFinished by remember(sessionSeed) { mutableStateOf(false) }
    var isTimeUp by remember(sessionSeed) { mutableStateOf(false) }
    var feedbackState by remember { mutableStateOf<Boolean?>(null) } // true=correct, false=wrong

    val currentWord = questions.getOrNull(currentIndex)
    val availableTiles = remember { mutableStateListOf<LetterTile>() }
    val selectedSlots = remember { mutableStateListOf<LetterTile?>() }

    // Initialize tiles for each question
    LaunchedEffect(currentIndex, sessionSeed) {
        feedbackState = null
        availableTiles.clear()
        selectedSlots.clear()
        if (currentWord != null) {
            val target = currentWord.english.uppercase()
            val scrambled = GameAlgorithms.generateScrambledLetters(target, difficulty)
            scrambled.forEachIndexed { idx, c ->
                availableTiles.add(LetterTile(id = idx, char = c, used = false))
            }
            repeat(target.length) { selectedSlots.add(null) }

            // On EASY, pre-fill the first letter as a helpful hint
            if (difficulty == DifficultyLevel.EASY && target.isNotEmpty()) {
                val firstChar = target[0]
                val tileIdx = availableTiles.indexOfFirst { it.char == firstChar && !it.used }
                if (tileIdx >= 0) {
                    val tile = availableTiles[tileIdx].copy(used = true)
                    availableTiles[tileIdx] = tile
                    selectedSlots[0] = tile
                }
            }
            onSpeak(currentWord.english)
        }
    }

    // Countdown timer for HARD mode
    LaunchedEffect(remainingSeconds, isFinished) {
        val sec = remainingSeconds
        if (sec != null && !isFinished) {
            if (sec <= 0) {
                isTimeUp = true
                isFinished = true
                val stars = GameAlgorithms.calculateStars(correctCount, questions.size)
                onFinishStars(stars)
            } else {
                delay(1000L)
                remainingSeconds = sec - 1
            }
        }
    }

    // Advance after feedback
    LaunchedEffect(feedbackState) {
        if (feedbackState != null) {
            delay(900L)
            if (currentIndex + 1 < questions.size) {
                currentIndex++
            } else {
                isFinished = true
                val stars = GameAlgorithms.calculateStars(correctCount, questions.size)
                onFinishStars(stars)
            }
        }
    }

    Scaffold(
        containerColor = SoftCream,
        topBar = {
            GameTopBar(
                title = "Ghép từ (${difficulty.labelVi})",
                progressText = "Câu ${minOf(currentIndex + 1, questions.size)}/${questions.size} • Đúng: $correctCount",
                remainingSeconds = remainingSeconds,
                onBack = onBack
            )
        }
    ) { innerPadding ->
        if (currentWord != null) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Picture & Meaning card
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = Color.White,
                    shadowElevation = 4.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(currentWord.emoji, fontSize = 72.sp)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = currentWord.vietnamese,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        OutlinedButton(onClick = { onSpeak(currentWord.english) }) {
                            Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = null)
                            Text(" Nghe phát âm")
                        }
                    }
                }

                // Answer Slots
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    selectedSlots.forEachIndexed { slotIdx, tile ->
                        val borderColor = when (feedbackState) {
                            true -> MintGreen
                            false -> CoralRed
                            null -> if (tile != null) DeepBlue else Color.LightGray
                        }
                        Box(
                            modifier = Modifier
                                .size(52.dp)
                                .background(Color.White, RoundedCornerShape(12.dp))
                                .border(2.dp, borderColor, RoundedCornerShape(12.dp))
                                .clickable(enabled = tile != null && feedbackState == null) {
                                    if (tile != null) {
                                        selectedSlots[slotIdx] = null
                                        val origIdx = availableTiles.indexOfFirst { it.id == tile.id }
                                        if (origIdx >= 0) {
                                            availableTiles[origIdx] = availableTiles[origIdx].copy(used = false)
                                        }
                                    }
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = tile?.char?.toString() ?: "",
                                fontSize = 24.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = DeepBlue
                            )
                        }
                    }
                }

                // Scrambled Letter Tiles
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    availableTiles.forEachIndexed { idx, tile ->
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (tile.used) Color.LightGray.copy(alpha = 0.4f) else SkyBlue,
                            shadowElevation = if (tile.used) 0.dp else 4.dp,
                            modifier = Modifier
                                .size(54.dp)
                                .clickable(enabled = !tile.used && feedbackState == null) {
                                    val emptySlot = selectedSlots.indexOfFirst { it == null }
                                    if (emptySlot >= 0) {
                                        availableTiles[idx] = tile.copy(used = true)
                                        selectedSlots[emptySlot] = tile
                                    }
                                }
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = tile.char.toString(),
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (tile.used) Color.Transparent else Color.White
                                )
                            }
                        }
                    }
                }

                // Check button
                val allFilled = selectedSlots.none { it == null }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedButton(
                        onClick = {
                            selectedSlots.forEachIndexed { i, t ->
                                if (t != null) {
                                    selectedSlots[i] = null
                                    val orig = availableTiles.indexOfFirst { it.id == t.id }
                                    if (orig >= 0) availableTiles[orig] = availableTiles[orig].copy(used = false)
                                }
                            }
                        },
                        enabled = feedbackState == null,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Xóa hết")
                    }
                    Button(
                        onClick = {
                            val attempt = selectedSlots.joinToString("") { it?.char?.toString() ?: "" }
                            val isCorrect = attempt.equals(currentWord.english, ignoreCase = true)
                            onWordResult(currentWord.id, isCorrect)
                            if (isCorrect) {
                                correctCount++
                                onSpeak(currentWord.english)
                            }
                            feedbackState = isCorrect
                        },
                        enabled = allFilled && feedbackState == null,
                        colors = ButtonDefaults.buttonColors(containerColor = MintGreen),
                        modifier = Modifier.weight(2f)
                    ) {
                        Text("Kiểm tra", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }

    if (isFinished) {
        val stars = GameAlgorithms.calculateStars(correctCount, questions.size)
        ResultDialog(
            stars = stars,
            scoreText = "Bạn ghép đúng $correctCount / ${questions.size} từ",
            isTimeUp = isTimeUp,
            onReplay = { sessionSeed++ },
            onHome = onBack
        )
    }
}
