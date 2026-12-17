package com.example.kidsenglish.ui.screens

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.draw.clip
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
import com.example.kidsenglish.ui.theme.LavenderPurple
import com.example.kidsenglish.ui.theme.SoftCream
import kotlinx.coroutines.delay

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun BubblePopScreen(
    difficulty: DifficultyLevel,
    topic: Topic,
    wordProgress: Map<String, WordProgress>,
    onSpeak: (String) -> Unit,
    onWordResult: (String, Boolean) -> Unit,
    onFinishStars: (Int) -> Unit,
    onBack: () -> Unit
) {
    var sessionSeed by remember { mutableIntStateOf(0) }
    val rounds = remember(difficulty, topic, sessionSeed) {
        val pool = VocabularyRepository.getWords(topic, difficulty)
        GameAlgorithms.selectAdaptiveWords(pool, wordProgress, 6)
    }

    var currentIndex by remember(sessionSeed) { mutableIntStateOf(0) }
    var correctCount by remember(sessionSeed) { mutableIntStateOf(0) }
    var poppedId by remember { mutableStateOf<String?>(null) }
    var isFinished by remember(sessionSeed) { mutableStateOf(false) }

    val target = rounds.getOrNull(currentIndex)
    val bubbles = remember(currentIndex, sessionSeed) {
        if (target == null) emptyList()
        else {
            val count = if (difficulty == DifficultyLevel.EASY) 3 else 5
            val others = VocabularyRepository.allWords.filter { it.id != target.id }.shuffled().take(count - 1)
            (listOf(target) + others).shuffled()
        }
    }

    val infiniteTransition = rememberInfiniteTransition(label = "bubbles")
    val wobbleY by infiniteTransition.animateFloat(
        initialValue = -7f,
        targetValue = 7f,
        animationSpec = infiniteRepeatable(tween(1500), RepeatMode.Reverse),
        label = "wobble"
    )

    LaunchedEffect(currentIndex, sessionSeed) {
        poppedId = null
        target?.let { onSpeak(it.english) }
    }

    LaunchedEffect(poppedId) {
        if (poppedId != null) {
            delay(850L)
            if (currentIndex + 1 < rounds.size) {
                currentIndex++
            } else {
                isFinished = true
                onFinishStars(GameAlgorithms.calculateStars(correctCount, rounds.size))
            }
        }
    }

    val bubbleColors = listOf(
        Color(0xFFFFD1E8),
        Color(0xFFC7EEFF),
        Color(0xFFC6F7E2),
        Color(0xFFFFF1B8),
        Color(0xFFE5DBFF)
    )

    Scaffold(
        containerColor = SoftCream,
        topBar = {
            GameTopBar(
                title = "🎈 Đập Bong Bóng (${difficulty.labelVi})",
                progressText = "Vòng ${minOf(currentIndex + 1, rounds.size)}/${rounds.size} • Đúng: $correctCount",
                remainingSeconds = null,
                onBack = onBack
            )
        }
    ) { innerPadding ->
        if (target != null) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = Color.White,
                    border = BorderStroke(2.dp, Color(0xFFE9D5FF)),
                    shadowElevation = 4.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Nghe & chạm nổ bóng bay có nghĩa:", fontSize = 12.sp, color = Color.Gray)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "\"${target.vietnamese}\" (${target.ipa})",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = LavenderPurple
                            )
                        }
                        Button(
                            onClick = { onSpeak(target.english) },
                            colors = ButtonDefaults.buttonColors(containerColor = LavenderPurple),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = null)
                            Text(" Nghe")
                        }
                    }
                }

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(18.dp, Alignment.CenterHorizontally),
                    verticalArrangement = Arrangement.spacedBy(18.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp)
                ) {
                    bubbles.forEachIndexed { idx, item ->
                        if (poppedId != item.id) {
                            Surface(
                                shape = CircleShape,
                                color = bubbleColors[idx % bubbleColors.size],
                                border = BorderStroke(3.dp, Color.White),
                                shadowElevation = 6.dp,
                                modifier = Modifier
                                    .size(116.dp)
                                    .offset(y = (if (idx % 2 == 0) wobbleY else -wobbleY).dp)
                                    .clip(CircleShape)
                                    .clickable(enabled = poppedId == null) {
                                        poppedId = item.id
                                        val isCorrect = item.id == target.id
                                        onWordResult(target.id, isCorrect)
                                        if (isCorrect) {
                                            correctCount++
                                            onSpeak(target.english)
                                        }
                                    }
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Text(item.emoji, fontSize = 34.sp)
                                        Text(
                                            text = item.english,
                                            fontWeight = FontWeight.ExtraBold,
                                            fontSize = 15.sp,
                                            color = Color(0xFF1E293B)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (isFinished) {
        ResultDialog(
            stars = GameAlgorithms.calculateStars(correctCount, rounds.size),
            scoreText = "Bé đập trúng $correctCount / ${rounds.size} bong bóng từ vựng!",
            isTimeUp = false,
            onReplay = { sessionSeed++ },
            onHome = onBack
        )
    }
}
