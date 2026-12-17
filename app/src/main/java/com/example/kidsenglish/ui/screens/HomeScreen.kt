package com.example.kidsenglish.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kidsenglish.model.DifficultyLevel
import com.example.kidsenglish.model.GameType
import com.example.kidsenglish.model.PetHat
import com.example.kidsenglish.model.Topic
import com.example.kidsenglish.model.UserStats
import com.example.kidsenglish.ui.components.ChibiPingoAvatar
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
    onFeedPet: () -> Unit,
    onSelectHat: (PetHat) -> Unit,
    onOpenFlashcards: () -> Unit,
    onSpeakGreeting: (String) -> Unit,
    onStartGame: (GameType) -> Unit
) {
    var showWardrobe by remember { mutableStateOf(false) }
    var petExcited by remember { mutableStateOf(false) }

    Scaffold(containerColor = SoftCream) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Top Rainbow Header & Currency Pills
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Kids Wonderland 🌈",
                        fontSize = 23.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = DeepBlue
                    )
                    Text(
                        text = "Học vui cùng Linh Thú Pingo",
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    PillBadge("🔥 ${stats.streak}", Color.White)
                    PillBadge("🍓 ${stats.treats}", Color.White)
                    PillBadge("⭐ ${stats.totalStars}", SunnyYellow.copy(alpha = 0.45f))
                }
            }

            // Cute Living Spirit Pet Sanctuary Card
            Card(
                shape = RoundedCornerShape(26.dp),
                border = BorderStroke(2.5.dp, Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .background(
                            Brush.linearGradient(
                                listOf(Color(0xFFE0F2FE), Color(0xFFFCE7F3), Color(0xFFFEF3C7))
                            )
                        )
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Box(
                            modifier = Modifier
                                .clickable {
                                    petExcited = !petExcited
                                    onSpeakGreeting("Hehe! I love learning English with you!")
                                }
                                .padding(4.dp)
                        ) {
                            ChibiPingoAvatar(
                                hat = stats.selectedHat,
                                petLevel = stats.petLevel,
                                size = 96.dp,
                                isExcited = petExcited
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Surface(
                                shape = RoundedCornerShape(99.dp),
                                color = Color.White.copy(alpha = 0.85f)
                            ) {
                                Text(
                                    text = "Lv.${stats.petLevel} • ${stats.petTitleVi}",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color(0xFFE11D74),
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Linh Thú Pingo AI 🐧",
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 16.sp
                            )
                            Text(
                                text = if (stats.weakWordsCount > 0)
                                    "Bé có ${stats.weakWordsCount} từ cần ôn nè!"
                                else
                                    "Đút 🍓 để Pingo tiến hóa & đổi mũ xinh nhé!",
                                fontSize = 12.sp,
                                color = Color(0xFF475569)
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            LinearProgressIndicator(
                                progress = { stats.petXp / 100f },
                                color = Color(0xFFEC4899),
                                trackColor = Color.White,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(8.dp)
                                    .clip(RoundedCornerShape(99.dp))
                            )
                            Text(
                                text = "Tiến hóa: ${stats.petXp}/100 EXP • Đã thuộc ${stats.masteredWordsCount} từ",
                                fontSize = 11.sp,
                                color = Color.DarkGray
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        PetActionChip("💕 Xoa đầu", Modifier.weight(1f)) {
                            petExcited = true
                            onSpeakGreeting("You are a superstar!")
                        }
                        PetActionChip("🍓 Đút kẹo", Modifier.weight(1f)) {
                            petExcited = true
                            onFeedPet()
                        }
                        PetActionChip("🎀 Đổi mũ", Modifier.weight(1f)) {
                            showWardrobe = true
                        }
                    }
                }
            }

            // 1. Difficulty
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("1. Cấp độ thử thách", fontWeight = FontWeight.ExtraBold, fontSize = 16.sp)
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
                        elevation = CardDefaults.cardElevation(defaultElevation = if (isSelected) 5.dp else 2.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 10.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = if (isUnlocked) level.labelVi else "🔒 ${level.labelVi}",
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 13.sp,
                                color = if (isSelected && isUnlocked) Color.White else Color.DarkGray
                            )
                        }
                    }
                }
            }

            // 2. Topics
            Text("2. Chủ đề yêu thích", fontWeight = FontWeight.ExtraBold, fontSize = 16.sp)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Topic.entries.forEach { topic ->
                    FilterChip(
                        selected = topic == selectedTopic,
                        onClick = { onSelectTopic(topic) },
                        label = { Text("${topic.emoji} ${topic.labelVi}") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = SkyBlue,
                            selectedLabelColor = Color.White
                        )
                    )
                }
            }

            // 3D Flashcards Banner
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onOpenFlashcards),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFCE7F3))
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
                            text = "Thẻ Từ 3D Song Ngữ",
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFFE11D74),
                            fontSize = 16.sp
                        )
                        Text(
                            text = "Lật thẻ xem nghĩa, nghe phát âm & ôn từ hay sai",
                            fontSize = 12.sp,
                            color = Color.DarkGray
                        )
                    }
                    Text("▶", color = Color(0xFFE11D74), fontSize = 18.sp)
                }
            }

            // 4 Mini-Games (2x2 Grid)
            Text("3. Khu Vườn Trò Chơi (4 Game)", fontWeight = FontWeight.ExtraBold, fontSize = 16.sp)
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                MiniGameTile(GameType.WORD_SCRAMBLE, SkyBlue, Modifier.weight(1f)) {
                    onStartGame(GameType.WORD_SCRAMBLE)
                }
                MiniGameTile(GameType.PICTURE_MATCHING, MintGreen, Modifier.weight(1f)) {
                    onStartGame(GameType.PICTURE_MATCHING)
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                MiniGameTile(GameType.PHONETICS_QUIZ, WarmOrange, Modifier.weight(1f)) {
                    onStartGame(GameType.PHONETICS_QUIZ)
                }
                MiniGameTile(GameType.BUBBLE_POP, LavenderPurple, Modifier.weight(1f)) {
                    onStartGame(GameType.BUBBLE_POP)
                }
            }
            Spacer(modifier = Modifier.height(64.dp))
        }
    }

    if (showWardrobe) {
        AlertDialog(
            onDismissRequest = { showWardrobe = false },
            title = { Text("🎀 Tủ Đồ Linh Thú Pingo", fontWeight = FontWeight.ExtraBold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    PetHat.entries.forEach { hat ->
                        val owned = hat in stats.ownedHats
                        val equipped = hat == stats.selectedHat
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = if (equipped) Color(0xFFFDF2F8) else Color(0xFFF8FAFC),
                            border = BorderStroke(
                                1.5.dp,
                                if (equipped) Color(0xFFEC4899) else Color(0xFFE2E8F0)
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onSelectHat(hat) }
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("${hat.icon} ${hat.labelVi}", fontWeight = FontWeight.Bold)
                                Text(
                                    text = when {
                                        equipped -> "✅ Đang đội"
                                        owned -> "Đội ngay"
                                        else -> "⭐ ${hat.costStars}"
                                    },
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = DeepBlue
                                )
                            }
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = { showWardrobe = false },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEC4899))
                ) {
                    Text("Xong rồi ✨")
                }
            }
        )
    }
}

@Composable
private fun PillBadge(text: String, bg: Color) {
    Surface(
        shape = RoundedCornerShape(99.dp),
        color = bg,
        shadowElevation = 2.dp
    ) {
        Text(
            text = text,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 13.sp,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
        )
    }
}

@Composable
private fun PetActionChip(label: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = Color.White,
        shadowElevation = 2.dp,
        modifier = modifier.clickable(onClick = onClick)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp)
        ) {
            Text(label, fontSize = 12.sp, fontWeight = FontWeight.ExtraBold)
        }
    }
}

@Composable
private fun MiniGameTile(
    gameType: GameType,
    accent: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .background(accent.copy(alpha = 0.18f), RoundedCornerShape(14.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(gameType.emoji, fontSize = 24.sp)
            }
            Text(
                text = gameType.titleVi,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 15.sp,
                color = accent
            )
            Text(
                text = gameType.subtitleVi,
                fontSize = 11.5.sp,
                color = Color.DarkGray
            )
        }
    }
}
