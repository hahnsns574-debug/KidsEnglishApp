package com.example.kidsenglish.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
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
import com.example.kidsenglish.ui.theme.LavenderPurple
import com.example.kidsenglish.ui.theme.MintGreen
import com.example.kidsenglish.ui.theme.SoftCream
import com.example.kidsenglish.ui.theme.WarmOrange
import kotlinx.coroutines.delay

@Composable
fun PhoneticsQuizScreen(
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
        val pool = VocabularyRepository.getWords(topic, difficulty)
        val targets = GameAlgorithms.selectAdaptiveWords(pool, wordProgress, 6)
        targets.map { target ->
            GameAlgorithms.generatePhoneticsQuestion(
                target = target,
                allWords = VocabularyRepository.allWords,
                difficulty = difficulty
            )
        }
    }

    var currentIndex by remember(sessionSeed) { mutableIntStateOf(0) }
    var correctCount by remember(sessionSeed) { mutableIntStateOf(0) }
    var selectedOptionId by remember { mutableStateOf<String?>(null) }
    var remainingSeconds by remember(sessionSeed) { mutableStateOf(difficulty.timeLimitSeconds) }
    var isFinished by remember(sessionSeed) { mutableStateOf(false) }
    var isTimeUp by remember(sessionSeed) { mutableStateOf(false) }

    val currentQuestion = questions.getOrNull(currentIndex)

    // Auto-speak when a new question appears
    LaunchedEffect(currentIndex, sessionSeed) {
        selectedOptionId = null
        currentQuestion?.let { onSpeak(it.target.english) }
    }

    // Countdown timer on HARD
    LaunchedEffect(remainingSeconds, isFinished) {
        val sec = remainingSeconds
        if (sec != null && !isFinished) {
            if (sec <= 0) {
                isTimeUp = true
                isFinished = true
                onFinishStars(GameAlgorithms.calculateStars(correctCount, questions.size))
            } else {
                delay(1000L)
                remainingSeconds = sec - 1
            }
        }
    }

    // Advance after selection
    LaunchedEffect(selectedOptionId) {
        if (selectedOptionId != null) {
            delay(950L)
            if (currentIndex + 1 < questions.size) {
                currentIndex++
            } else {
                isFinished = true
                onFinishStars(GameAlgorithms.calculateStars(correctCount, questions.size))
            }
        }
    }

    Scaffold(
        containerColor = SoftCream,
        topBar = {
            GameTopBar(
                title = "Xác định phiên âm (${difficulty.labelVi})",
                progressText = "Câu ${minOf(currentIndex + 1, questions.size)}/${questions.size} • Đúng: $correctCount",
                remainingSeconds = remainingSeconds,
                onBack = onBack
            )
        }
    ) { innerPadding ->
        if (currentQuestion != null) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Phonetic & Audio Prompt Card
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = Color.White,
                    shadowElevation = 4.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Nghe và chọn từ khớp với phiên âm:",
                            color = Color.Gray,
                            fontSize = 15.sp
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = LavenderPurple.copy(alpha = 0.12f)
                        ) {
                            Text(
                                text = currentQuestion.target.ipa,
                                fontSize = 34.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = LavenderPurple,
                                modifier = Modifier.padding(horizontal = 24.dp, vertical = 10.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(
                            onClick = { onSpeak(currentQuestion.target.english) },
                            colors = ButtonDefaults.buttonColors(containerColor = WarmOrange),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Nghe lại phát âm", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }

                // Options list
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    currentQuestion.options.forEach { option ->
                        val isSelected = selectedOptionId == option.id
                        val isTarget = option.id == currentQuestion.target.id

                        val containerColor = when {
                            selectedOptionId == null -> Color.White
                            isTarget -> MintGreen.copy(alpha = 0.25f)
                            isSelected -> CoralRed.copy(alpha = 0.25f)
                            else -> Color.White
                        }
                        val borderColor = when {
                            selectedOptionId == null -> Color.LightGray.copy(alpha = 0.5f)
                            isTarget -> MintGreen
                            isSelected -> CoralRed
                            else -> Color.LightGray.copy(alpha = 0.4f)
                        }

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(enabled = selectedOptionId == null) {
                                    selectedOptionId = option.id
                                    onWordResult(currentQuestion.target.id, isTarget)
                                    if (isTarget) {
                                        correctCount++
                                    }
                                    onSpeak(option.english)
                                },
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(containerColor = containerColor),
                            border = BorderStroke(2.dp, borderColor),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 20.dp, vertical = 16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    // Show picture hint on EASY; hide on MEDIUM/HARD to test phonetics
                                    if (difficulty == DifficultyLevel.EASY) {
                                        Text(option.emoji, fontSize = 30.sp)
                                        Spacer(modifier = Modifier.width(12.dp))
                                    }
                                    Column {
                                        Text(
                                            text = option.english,
                                            fontSize = 22.sp,
                                            fontWeight = FontWeight.ExtraBold,
                                            color = DeepBlue
                                        )
                                        if (selectedOptionId != null) {
                                            Text(
                                                text = "${option.ipa} • ${option.vietnamese}",
                                                fontSize = 13.sp,
                                                color = Color.DarkGray
                                            )
                                        }
                                    }
                                }
                                if (selectedOptionId != null && isTarget) {
                                    Text("✅", fontSize = 22.sp)
                                } else if (isSelected && !isTarget) {
                                    Text("❌", fontSize = 22.sp)
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (isFinished) {
        val stars = GameAlgorithms.calculateStars(correctCount, questions.size)
        ResultDialog(
            stars = stars,
            scoreText = "Bạn trả lời đúng $correctCount / ${questions.size} câu",
            isTimeUp = isTimeUp,
            onReplay = { sessionSeed++ },
            onHome = onBack
        )
    }
}
