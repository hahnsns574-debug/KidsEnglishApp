package com.example.kidsenglish.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import com.example.kidsenglish.model.DifficultyLevel
import com.example.kidsenglish.model.Topic
import com.example.kidsenglish.model.WordProgress
import com.example.kidsenglish.ui.components.GameTopBar
import com.example.kidsenglish.ui.theme.DeepBlue
import com.example.kidsenglish.ui.theme.LavenderPurple
import com.example.kidsenglish.ui.theme.MintGreen
import com.example.kidsenglish.ui.theme.SoftCream
import com.example.kidsenglish.ui.theme.WarmOrange

@Composable
fun FlashcardsScreen(
    difficulty: DifficultyLevel,
    topic: Topic,
    wordProgress: Map<String, WordProgress>,
    onSpeak: (String) -> Unit,
    onBack: () -> Unit
) {
    var reviewWeakOnly by remember { mutableStateOf(false) }

    val baseWords = remember(topic, difficulty) {
        VocabularyRepository.getWords(topic, difficulty)
    }
    val weakWords = remember(baseWords, wordProgress) {
        baseWords.filter { wordProgress[it.id]?.needsReview == true }
    }
    val cards = if (reviewWeakOnly && weakWords.isNotEmpty()) weakWords else baseWords

    var index by remember(reviewWeakOnly, topic, difficulty) { mutableIntStateOf(0) }
    var isFlipped by remember(index, reviewWeakOnly) { mutableStateOf(false) }

    val currentWord = cards.getOrNull(index)

    Scaffold(
        containerColor = SoftCream,
        topBar = {
            GameTopBar(
                title = "Thẻ học từ (Flashcards)",
                progressText = if (cards.isNotEmpty()) "Thẻ ${index + 1}/${cards.size}" else "0 thẻ",
                remainingSeconds = null,
                onBack = onBack
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            if (weakWords.isNotEmpty()) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = !reviewWeakOnly,
                        onClick = { reviewWeakOnly = false },
                        label = { Text("Tất cả (${baseWords.size})") }
                    )
                    FilterChip(
                        selected = reviewWeakOnly,
                        onClick = { reviewWeakOnly = true },
                        label = { Text("Từ hay sai (${weakWords.size})") }
                    )
                }
            } else {
                Spacer(modifier = Modifier.height(8.dp))
            }

            if (currentWord != null) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(340.dp)
                        .clickable {
                            isFlipped = !isFlipped
                            onSpeak(currentWord.english)
                        },
                    shape = RoundedCornerShape(28.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isFlipped) Color(0xFFE3F2FD) else Color.White
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(currentWord.emoji, fontSize = 84.sp)
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = currentWord.english,
                            fontSize = 34.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = DeepBlue
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = currentWord.ipa,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = LavenderPurple
                        )
                        if (isFlipped) {
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = currentWord.vietnamese,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                color = MintGreen
                            )
                        } else {
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = "Chạm vào thẻ để xem nghĩa tiếng Việt",
                                fontSize = 13.sp,
                                color = Color.Gray
                            )
                        }
                    }
                }

                Button(
                    onClick = { onSpeak(currentWord.english) },
                    colors = ButtonDefaults.buttonColors(containerColor = WarmOrange),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = null)
                    Text(" Nghe phát âm", fontWeight = FontWeight.Bold)
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedButton(
                        onClick = { if (index > 0) index-- },
                        enabled = index > 0,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("← Trước")
                    }
                    Button(
                        onClick = { if (index + 1 < cards.size) index++ else index = 0 },
                        colors = ButtonDefaults.buttonColors(containerColor = DeepBlue),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(if (index + 1 < cards.size) "Tiếp →" else "Xem lại từ đầu")
                    }
                }
            }
        }
    }
}
