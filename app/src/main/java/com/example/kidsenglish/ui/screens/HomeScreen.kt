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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kidsenglish.model.DifficultyLevel
import com.example.kidsenglish.model.GameType
import com.example.kidsenglish.model.PetHat
import com.example.kidsenglish.model.PetSpecies
import com.example.kidsenglish.model.Topic
import com.example.kidsenglish.model.UserStats
import com.example.kidsenglish.ui.components.ChibiPingoAvatar
import com.example.kidsenglish.ui.theme.DeepBlue
import com.example.kidsenglish.ui.theme.LavenderPurple
import com.example.kidsenglish.ui.theme.MintGreen
import com.example.kidsenglish.ui.theme.SkyBlue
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
    onSelectPet: (PetSpecies) -> Unit,
    onSelectHat: (PetHat) -> Unit,
    onOpenScanner: () -> Unit,
    onOpenFlashcards: () -> Unit,
    onSpeakGreeting: (String) -> Unit,
    onStartGame: (GameType) -> Unit
) {
    var showWardrobe by remember { mutableStateOf(false) }
    var showPetSwitcher by remember { mutableStateOf(false) }
    var petExcited by remember { mutableStateOf(false) }

    Scaffold(containerColor = Color(0xFFE9EFEA)) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Clean Header & Stat Pills
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Pingo English",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF2B3F39)
                    )
                    Text(
                        text = "Đồng hành cùng ${stats.selectedPet.labelVi}",
                        fontSize = 12.5.sp,
                        color = Color(0xFF627A72)
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    PillBadge("${stats.streak} chuỗi", Color(0xFFFCFBF7))
                    PillBadge("${stats.totalStars} sao", Color(0xFFF9EAE1))
                }
            }

            // Clean Storybook Companion Card (with Pet Switcher)
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFCFBF7)),
                border = BorderStroke(1.5.dp, Color(0xFFD2DFD7)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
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
                                    onSpeakGreeting(stats.selectedPet.greetEn)
                                }
                                .padding(4.dp)
                        ) {
                            ChibiPingoAvatar(
                                hat = stats.selectedHat,
                                petLevel = stats.petLevel,
                                petSpecies = stats.selectedPet,
                                size = 92.dp,
                                isExcited = petExcited
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = Color(0xFFE3EEE9)
                            ) {
                                Text(
                                    text = stats.petTitleVi,
                                    fontSize = 11.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF3E685C),
                                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = stats.selectedPet.descVi,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 13.sp,
                                color = Color(0xFF2B3F39)
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            LinearProgressIndicator(
                                progress = { stats.petXp / 100f },
                                color = Color(0xFF5C8B7D),
                                trackColor = Color(0xFFE2EBE6),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(8.dp)
                                    .clip(RoundedCornerShape(99.dp))
                            )
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = "Kinh nghiệm: ${stats.petXp}/100 • Đã thuộc ${stats.masteredWordsCount} từ",
                                fontSize = 11.5.sp,
                                color = Color(0xFF64748B)
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        PetActionChip("Đổi linh thú", Modifier.weight(1f), highlight = true) {
                            showPetSwitcher = true
                        }
                        PetActionChip("Cho ăn (${stats.treats})", Modifier.weight(1f)) {
                            petExcited = true
                            onFeedPet()
                        }
                        PetActionChip("Phụ kiện", Modifier.weight(1f)) {
                            showWardrobe = true
                        }
                    }
                }
            }

            // Highlighted New Feature: Image Object Scanner
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onOpenScanner),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFCFBF7)),
                border = BorderStroke(1.5.dp, Color(0xFFD2DFD7))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color(0xFF5C8B7D),
                        modifier = Modifier.size(44.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text("📷", fontSize = 20.sp)
                        }
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Quét hình ảnh học từ vựng",
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFF2B3F39),
                            fontSize = 15.5.sp
                        )
                        Text(
                            text = "Chụp đồ vật qua Camera hoặc chọn ảnh để xem từ tiếng Anh & IPA",
                            fontSize = 12.sp,
                            color = Color(0xFF627A72)
                        )
                    }
                    Text("→", color = Color(0xFF5C8B7D), fontWeight = FontWeight.Bold, fontSize = 18.sp)
                }
            }

            // 1. Difficulty
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "1. Mức độ bài học",
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 15.5.sp,
                    color = Color(0xFF1E293B)
                )
                if (!stats.unlockedMedium || !stats.unlockedHard) {
                    TextButton(onClick = onUnlockAll) {
                        Text("Mở tất cả mức", fontSize = 12.sp, color = Color(0xFF0284C7))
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
                        !isUnlocked -> Color(0xFFF1F5F9)
                        !isSelected -> Color.White
                        level == DifficultyLevel.EASY -> Color(0xFF22C55E)
                        level == DifficultyLevel.MEDIUM -> Color(0xFFF59E0B)
                        else -> Color(0xFF0EA5E9)
                    }
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .clickable(enabled = isUnlocked) { onSelectDifficulty(level) },
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = bgColor),
                        border = BorderStroke(
                            1.5.dp,
                            if (isSelected && isUnlocked) bgColor else Color(0xFFE2E8F0)
                        )
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 10.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = if (isUnlocked) level.labelVi else "🔒 ${level.labelVi}",
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp,
                                color = if (isSelected && isUnlocked) Color.White else Color(0xFF334155)
                            )
                        }
                    }
                }
            }

            // 2. Topics
            Text(
                "2. Chủ đề từ vựng",
                fontWeight = FontWeight.ExtraBold,
                fontSize = 15.5.sp,
                color = Color(0xFF1E293B)
            )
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
                            selectedContainerColor = Color(0xFF0EA5E9),
                            selectedLabelColor = Color.White
                        )
                    )
                }
            }

            // Flashcards Banner
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onOpenFlashcards),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.5.dp, Color(0xFFE2E8F0))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color(0xFFDCFCE7),
                        modifier = Modifier.size(44.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text("🃏", fontSize = 20.sp)
                        }
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Thẻ học từ vựng (Flashcards)",
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFF16A34A),
                            fontSize = 15.5.sp
                        )
                        Text(
                            text = "Lật thẻ hai mặt xem nghĩa, phiên âm IPA và nghe đọc mẫu",
                            fontSize = 12.sp,
                            color = Color(0xFF475569)
                        )
                    }
                    Text("→", color = Color(0xFF16A34A), fontWeight = FontWeight.Bold, fontSize = 18.sp)
                }
            }

            // 5 Mini-Games
            Text(
                "3. Trò chơi thực hành (5 trò chơi)",
                fontWeight = FontWeight.ExtraBold,
                fontSize = 15.5.sp,
                color = Color(0xFF2B3F39)
            )
            MiniGameTile(GameType.WORD_CHAIN, Color(0xFF5B8C7D), Modifier.fillMaxWidth()) {
                onStartGame(GameType.WORD_CHAIN)
            }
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

    // Pet Species Switcher Dialog ("Đổi linh thú")
    if (showPetSwitcher) {
        AlertDialog(
            onDismissRequest = { showPetSwitcher = false },
            title = {
                Text("Chọn bạn đồng hành", fontWeight = FontWeight.ExtraBold)
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    PetSpecies.entries.forEach { species ->
                        val active = species == stats.selectedPet
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = if (active) Color(0xFFF0F9FF) else Color(0xFFF8FAFC),
                            border = BorderStroke(
                                1.5.dp,
                                if (active) Color(0xFF0EA5E9) else Color(0xFFE2E8F0)
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    onSelectPet(species)
                                    onSpeakGreeting(species.greetEn)
                                }
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                ChibiPingoAvatar(
                                    hat = stats.selectedHat,
                                    petLevel = stats.petLevel,
                                    petSpecies = species,
                                    size = 48.dp,
                                    isExcited = active
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = species.labelVi,
                                        fontWeight = FontWeight.ExtraBold,
                                        fontSize = 14.sp,
                                        color = Color(0xFF1E293B)
                                    )
                                    Text(
                                        text = species.descVi,
                                        fontSize = 11.5.sp,
                                        color = Color(0xFF64748B)
                                    )
                                }
                                if (active) {
                                    Text(
                                        text = "Đang chọn",
                                        fontSize = 11.5.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF0284C7)
                                    )
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = { showPetSwitcher = false },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0EA5E9))
                ) {
                    Text("Hoàn tất")
                }
            }
        )
    }

    // Accessory Dialog
    if (showWardrobe) {
        AlertDialog(
            onDismissRequest = { showWardrobe = false },
            title = { Text("Phụ kiện cho ${stats.selectedPet.labelVi}", fontWeight = FontWeight.ExtraBold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    PetHat.entries.forEach { hat ->
                        val owned = hat in stats.ownedHats
                        val equipped = hat == stats.selectedHat
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = if (equipped) Color(0xFFF0FDF4) else Color(0xFFF8FAFC),
                            border = BorderStroke(
                                1.5.dp,
                                if (equipped) Color(0xFF22C55E) else Color(0xFFE2E8F0)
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
                                        equipped -> "Đang dùng"
                                        owned -> "Chọn"
                                        else -> "${hat.costStars} sao"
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
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF22C55E))
                ) {
                    Text("Đóng")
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
        border = BorderStroke(1.dp, Color(0xFFE2E8F0))
    ) {
        Text(
            text = text,
            fontWeight = FontWeight.Bold,
            fontSize = 12.5.sp,
            color = Color(0xFF1E293B),
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
        )
    }
}

@Composable
private fun PetActionChip(
    label: String,
    modifier: Modifier = Modifier,
    highlight: Boolean = false,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = if (highlight) Color(0xFFE0F2FE) else Color(0xFFF8FAFC),
        border = BorderStroke(
            1.dp,
            if (highlight) Color(0xFF7DD3FC) else Color(0xFFE2E8F0)
        ),
        modifier = modifier.clickable(onClick = onClick)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp)
        ) {
            Text(
                text = label,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = if (highlight) Color(0xFF0284C7) else Color(0xFF334155)
            )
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
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.5.dp, Color(0xFFE2E8F0))
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .background(accent.copy(alpha = 0.15f), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(gameType.emoji, fontSize = 22.sp)
            }
            Text(
                text = gameType.titleVi,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 14.5.sp,
                color = Color(0xFF1E293B)
            )
            Text(
                text = gameType.subtitleVi,
                fontSize = 11.5.sp,
                color = Color(0xFF64748B)
            )
        }
    }
}
