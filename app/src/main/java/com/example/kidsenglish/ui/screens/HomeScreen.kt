package com.example.kidsenglish.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kidsenglish.R
import com.example.kidsenglish.model.DifficultyLevel
import com.example.kidsenglish.model.GameType
import com.example.kidsenglish.model.Topic
import com.example.kidsenglish.model.UserStats
import com.example.kidsenglish.ui.theme.DeepBlue
import com.example.kidsenglish.ui.theme.LavenderPurple
import com.example.kidsenglish.ui.theme.MintGreen
import com.example.kidsenglish.ui.theme.SkyBlue
import com.example.kidsenglish.ui.theme.SoftCream
import com.example.kidsenglish.ui.theme.SunnyYellow
import com.example.kidsenglish.ui.theme.WarmOrange

@Composable
fun HomeScreen(
    stats: UserStats,
    selectedDifficulty: DifficultyLevel,
    selectedTopic: Topic,
    onSelectDifficulty: (DifficultyLevel) -> Unit,
    onSelectTopic: (Topic) -> Unit,
    onUnlockAll: () -> Unit,
    onOpenFlashcards: () -> Unit,
    onSpeakGreeting: (String) -> Unit,
    onStartGame: (GameType) -> Unit
) {
    Scaffold(containerColor = SoftCream) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Kids English Fun 🎈",
                        fontSize = 26.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = DeepBlue
                    )
                    Text(
                        text = "Học tiếng Anh qua trò chơi",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.Gray
                    )
                }
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = SunnyYellow
                ) {
                    Text(
                        text = "⭐ ${stats.totalStars}",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                    )
                }
            }

            // AI Penguin Companion Card (Pingo AI)
            val pingoMessage = when {
                stats.weakWordsCount > 0 ->
                    "Bé có ${stats.weakWordsCount} từ cần ôn lại nè! Thử Flashcards cùng Pingo nhé!"
                stats.totalStars > 0 ->
                    "Giỏi quá! Bé đã có ${stats.totalStars} sao rồi! Chạm vào Pingo để nghe cổ vũ!"
                else ->
                    "Chào bé! Mình là Pingo AI! Chạm vào mình để nghe lời chào tiếng Anh nhé!"
            }
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        val speech = if (stats.totalStars > 0) {
                            "Great job! You have ${stats.totalStars} stars. Let's keep learning!"
                        } else {
                            "Hello! I am Pingo. Let's learn English together!"
                        }
                        onSpeakGreeting(speech)
                    },
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE1F5FE))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.penguin_mascot),
                        contentDescription = "Pingo AI Mascot",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(64.dp)
                            .clip(CircleShape)
                            .border(2.dp, Color.White, CircleShape)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "🐧 Pingo AI • Bạn đồng hành",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 14.sp,
                            color = DeepBlue
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = pingoMessage,
                            fontSize = 12.sp,
                            color = Color(0xFF37474F)
                        )
                    }
                }
            }

            // Achievement Summary Bar
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = Color.White,
                shadowElevation = 2.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    StatPill("🎮 Đã chơi", "${stats.gamesPlayed}")
                    StatPill("✅ Đã thuộc", "${stats.masteredWordsCount} từ")
                    StatPill("🔁 Cần ôn", "${stats.weakWordsCount} từ")
                }
            }

            // Difficulty selector with Unlock state
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "1. Chọn mức độ",
                    fontWeight = FontWeight.Bold,
                    fontSize = 17.sp
                )
                if (!stats.unlockedMedium || !stats.unlockedHard) {
                    TextButton(onClick = onUnlockAll) {
                        Text("Mở khóa hết 🔓", fontSize = 12.sp)
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                DifficultyLevel.entries.forEach { level ->
                    val isUnlocked = stats.isUnlocked(level)
                    val isSelected = level == selectedDifficulty
                    val bgColor = when {
                        !isUnlocked -> Color(0xFFECEFF1)
                        !isSelected -> Color.White
                        level == DifficultyLevel.EASY -> MintGreen
                        level == DifficultyLevel.MEDIUM -> WarmOrange
                        else -> LavenderPurple
                    }
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .clickable(enabled = isUnlocked) { onSelectDifficulty(level) },
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = bgColor),
                        elevation = CardDefaults.cardElevation(defaultElevation = if (isSelected) 6.dp else 2.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = if (isUnlocked) level.labelVi else "🔒 ${level.labelVi}",
                                fontWeight = FontWeight.Bold,
                                color = when {
                                    !isUnlocked -> Color.Gray
                                    isSelected -> Color.White
                                    else -> Color.DarkGray
                                }
                            )
                        }
                    }
                }
            }
            Text(
                text = "📌 ${selectedDifficulty.descriptionVi}",
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFF546E7A)
            )

            // Topic filter
            Text(
                text = "2. Chọn chủ đề",
                fontWeight = FontWeight.Bold,
                fontSize = 17.sp
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Topic.entries.forEach { topic ->
                    val selected = topic == selectedTopic
                    FilterChip(
                        selected = selected,
                        onClick = { onSelectTopic(topic) },
                        label = { Text("${topic.emoji} ${topic.labelVi}") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = SkyBlue,
                            selectedLabelColor = Color.White
                        )
                    )
                }
            }

            // Flashcards Study Mode
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onOpenFlashcards),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = LavenderPurple.copy(alpha = 0.12f))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("🃏", fontSize = 30.sp)
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Học thẻ từ (Flashcards)",
                            fontWeight = FontWeight.ExtraBold,
                            color = LavenderPurple,
                            fontSize = 16.sp
                        )
                        Text(
                            text = "Làm quen từ mới & ôn từ hay sai trước khi chơi",
                            fontSize = 12.sp,
                            color = Color.DarkGray
                        )
                    }
                    Text("▶", color = LavenderPurple, fontSize = 18.sp)
                }
            }

            // Mini-games list
            Text(
                text = "3. Chọn trò chơi",
                fontWeight = FontWeight.Bold,
                fontSize = 17.sp
            )

            GameCard(
                gameType = GameType.WORD_SCRAMBLE,
                accentColor = SkyBlue,
                onClick = { onStartGame(GameType.WORD_SCRAMBLE) }
            )
            GameCard(
                gameType = GameType.PICTURE_MATCHING,
                accentColor = MintGreen,
                onClick = { onStartGame(GameType.PICTURE_MATCHING) }
            )
            GameCard(
                gameType = GameType.PHONETICS_QUIZ,
                accentColor = WarmOrange,
                onClick = { onStartGame(GameType.PHONETICS_QUIZ) }
            )
        }
    }
}

@Composable
private fun StatPill(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(label, fontSize = 12.sp, color = Color.Gray)
        Text(value, fontWeight = FontWeight.ExtraBold, fontSize = 15.sp, color = DeepBlue)
    }
}

@Composable
private fun GameCard(
    gameType: GameType,
    accentColor: Color,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .background(accentColor.copy(alpha = 0.2f), RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(gameType.emoji, fontSize = 30.sp)
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = gameType.titleVi,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 19.sp,
                    color = accentColor
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = gameType.subtitleVi,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.DarkGray
                )
            }
            Text("▶", fontSize = 20.sp, color = accentColor)
        }
    }
}
