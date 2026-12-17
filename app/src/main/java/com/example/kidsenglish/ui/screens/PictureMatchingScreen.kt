package com.example.kidsenglish.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kidsenglish.data.VocabularyRepository
import com.example.kidsenglish.domain.GameAlgorithms
import com.example.kidsenglish.domain.MatchingCard
import com.example.kidsenglish.model.DifficultyLevel
import com.example.kidsenglish.model.Topic
import com.example.kidsenglish.ui.components.GameTopBar
import com.example.kidsenglish.ui.components.ResultDialog
import com.example.kidsenglish.ui.theme.DeepBlue
import com.example.kidsenglish.ui.theme.MintGreen
import com.example.kidsenglish.ui.theme.SkyBlue
import com.example.kidsenglish.ui.theme.SoftCream
import kotlinx.coroutines.delay

@Composable
fun PictureMatchingScreen(
    difficulty: DifficultyLevel,
    topic: Topic,
    onSpeak: (String) -> Unit,
    onWordResult: (String, Boolean) -> Unit,
    onFinishStars: (Int) -> Unit,
    onBack: () -> Unit
) {
    var sessionSeed by remember { mutableIntStateOf(0) }
    val cards = remember { mutableStateListOf<MatchingCard>() }

    var firstSelectedIdx by remember(sessionSeed) { mutableStateOf<Int?>(null) }
    var secondSelectedIdx by remember(sessionSeed) { mutableStateOf<Int?>(null) }
    var isChecking by remember(sessionSeed) { mutableStateOf(false) }
    var moves by remember(sessionSeed) { mutableIntStateOf(0) }
    var remainingSeconds by remember(sessionSeed) { mutableStateOf(difficulty.timeLimitSeconds) }
    var isFinished by remember(sessionSeed) { mutableStateOf(false) }
    var isTimeUp by remember(sessionSeed) { mutableStateOf(false) }

    val columns = when (difficulty) {
        DifficultyLevel.EASY -> 2
        DifficultyLevel.MEDIUM -> 3
        DifficultyLevel.HARD -> 4
    }

    LaunchedEffect(difficulty, topic, sessionSeed) {
        cards.clear()
        val pool = VocabularyRepository.getWords(topic, difficulty)
        // Ensure enough words for 8 pairs on HARD if a single topic is small
        val source = if (pool.size < 8 && difficulty == DifficultyLevel.HARD) {
            VocabularyRepository.allWords
        } else {
            pool
        }
        cards.addAll(GameAlgorithms.generateMatchingCards(source, difficulty))
    }

    // Check pair match when two cards are flipped
    LaunchedEffect(firstSelectedIdx, secondSelectedIdx) {
        val i1 = firstSelectedIdx
        val i2 = secondSelectedIdx
        if (i1 != null && i2 != null) {
            isChecking = true
            moves++
            val c1 = cards[i1]
            val c2 = cards[i2]
            if (c1.wordId == c2.wordId) {
                onWordResult(c1.wordId, true)
                onSpeak(c1.spokenWord)
                delay(350L)
                cards[i1] = c1.copy(isMatched = true, isFlipped = true)
                cards[i2] = c2.copy(isMatched = true, isFlipped = true)
            } else {
                onWordResult(c1.wordId, false)
                delay(750L)
                cards[i1] = c1.copy(isFlipped = false)
                cards[i2] = c2.copy(isFlipped = false)
            }
            firstSelectedIdx = null
            secondSelectedIdx = null
            isChecking = false

            if (cards.isNotEmpty() && cards.all { it.isMatched }) {
                isFinished = true
                val pairCount = cards.size / 2
                val stars = if (moves <= pairCount + 2) 3 else if (moves <= pairCount * 2) 2 else 1
                onFinishStars(stars)
            }
        }
    }

    // Countdown timer on HARD
    LaunchedEffect(remainingSeconds, isFinished) {
        val sec = remainingSeconds
        if (sec != null && !isFinished) {
            if (sec <= 0) {
                isTimeUp = true
                isFinished = true
                val matchedPairs = cards.count { it.isMatched } / 2
                val totalPairs = (cards.size / 2).coerceAtLeast(1)
                onFinishStars(GameAlgorithms.calculateStars(matchedPairs, totalPairs))
            } else {
                delay(1000L)
                remainingSeconds = sec - 1
            }
        }
    }

    val matchedPairs = cards.count { it.isMatched } / 2
    val totalPairs = cards.size / 2

    Scaffold(
        containerColor = SoftCream,
        topBar = {
            GameTopBar(
                title = "Ghép hình (${difficulty.labelVi})",
                progressText = "Đã ghép: $matchedPairs/$totalPairs cặp • Lượt: $moves",
                remainingSeconds = remainingSeconds,
                onBack = onBack
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Lật 2 thẻ để ghép hình ảnh với từ tiếng Anh tương ứng!",
                color = Color.DarkGray,
                modifier = Modifier.padding(bottom = 12.dp)
            )

            LazyVerticalGrid(
                columns = GridCells.Fixed(columns),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                itemsIndexed(cards, key = { _, item -> item.uid }) { index, card ->
                    val revealed = card.isFlipped || card.isMatched
                    val cardColor = when {
                        card.isMatched -> MintGreen.copy(alpha = 0.25f)
                        revealed -> Color.White
                        else -> SkyBlue
                    }

                    Card(
                        modifier = Modifier
                            .aspectRatio(0.9f)
                            .clickable(enabled = !revealed && !isChecking && !isFinished) {
                                cards[index] = card.copy(isFlipped = true)
                                if (firstSelectedIdx == null) {
                                    firstSelectedIdx = index
                                } else {
                                    secondSelectedIdx = index
                                }
                            },
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = cardColor),
                        elevation = CardDefaults.cardElevation(defaultElevation = if (card.isMatched) 0.dp else 4.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(6.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            if (revealed) {
                                Text(
                                    text = card.displayText,
                                    fontSize = if (card.isPicture) 40.sp else 16.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = DeepBlue,
                                    textAlign = TextAlign.Center
                                )
                            } else {
                                Text(
                                    text = "❓",
                                    fontSize = 28.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    if (isFinished) {
        val pairCount = (cards.size / 2).coerceAtLeast(1)
        val stars = if (isTimeUp) {
            GameAlgorithms.calculateStars(matchedPairs, pairCount)
        } else {
            if (moves <= pairCount + 2) 3 else if (moves <= pairCount * 2) 2 else 1
        }
        ResultDialog(
            stars = stars,
            scoreText = "Hoàn thành $matchedPairs/$pairCount cặp sau $moves lượt lật",
            isTimeUp = isTimeUp,
            onReplay = { sessionSeed++ },
            onHome = onBack
        )
    }
}
