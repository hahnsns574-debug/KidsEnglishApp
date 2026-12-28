package com.example.kidsenglish.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import com.example.kidsenglish.model.DifficultyLevel
import com.example.kidsenglish.model.PetSpecies
import com.example.kidsenglish.ui.components.ResultDialog

private data class ChainEntry(
    val isPlayer: Boolean,
    val english: String,
    val ipa: String,
    val vietnamese: String
)

@Composable
fun WordChainScreen(
    difficulty: DifficultyLevel,
    selectedPet: PetSpecies,
    onSpeak: (String) -> Unit,
    onWordResult: (String, Boolean) -> Unit,
    onFinishStars: (Int) -> Unit,
    onBack: () -> Unit
) {
    val singleWords = remember {
        VocabularyRepository.allWords.filter { it.english.matches(Regex("^[A-Z]{2,14}$")) }
    }
    var sessionSeed by remember { mutableIntStateOf(0) }
    val chain = remember(sessionSeed) { mutableStateListOf<ChainEntry>() }
    val used = remember(sessionSeed) { mutableSetOf<String>() }
    var inputText by remember(sessionSeed) { mutableStateOf("") }
    var score by remember(sessionSeed) { mutableIntStateOf(0) }
    var statusMsg by remember(sessionSeed) { mutableStateOf("") }
    var isFinished by remember(sessionSeed) { mutableStateOf(false) }

    LaunchedEffect(sessionSeed) {
        val starters = singleWords.filter { it.difficulty == DifficultyLevel.EASY || it.english.length <= 5 }
        val first = (starters.ifEmpty { singleWords }).random()
        chain.clear()
        used.clear()
        chain.add(ChainEntry(false, first.english, first.ipa, first.vietnamese))
        used.add(first.english)
        statusMsg = "${selectedPet.labelVi} ra từ đầu tiên: ${first.english} (${first.vietnamese}). Hãy nối từ bắt đầu bằng chữ '${first.english.last()}'!"
        onSpeak(first.english)
    }

    val lastEntry = chain.lastOrNull()
    val requiredChar = lastEntry?.english?.lastOrNull() ?: 'A'
    val easyHints = remember(lastEntry?.english, difficulty) {
        if (difficulty == DifficultyLevel.EASY && lastEntry != null) {
            singleWords.filter { it.english.startsWith(requiredChar) && it.english !in used }
                .shuffled()
                .take(3)
        } else emptyList()
    }

    val submitWord: (String) -> Unit = { rawInput ->
        val clean = rawInput.trim().uppercase().replace(Regex("[^A-Z]"), "")
        if (clean.length < 2) {
            statusMsg = "Từ tiếng Anh phải có ít nhất 2 chữ cái nhé!"
        } else if (!clean.startsWith(requiredChar)) {
            statusMsg = "Từ phải bắt đầu bằng chữ '$requiredChar' (chữ cuối của '${lastEntry?.english}')!"
        } else if (clean in used) {
            statusMsg = "Từ '$clean' đã dùng rồi! Hãy chọn từ khác bắt đầu bằng '$requiredChar'."
        } else {
            val matched = singleWords.firstOrNull { it.english == clean }
            if (matched == null) {
                statusMsg = "Chưa tìm thấy từ '$clean' trong kho 766 từ. Thử một từ khác hoặc chạm gợi ý nhé!"
            } else {
                used.add(matched.english)
                chain.add(ChainEntry(true, matched.english, matched.ipa, matched.vietnamese))
                score++
                inputText = ""
                onWordResult(matched.id, true)

                val botReq = matched.english.last()
                val botPick = singleWords
                    .filter { it.english.startsWith(botReq) && it.english !in used }
                    .shuffled()
                    .firstOrNull()

                if (botPick == null) {
                    isFinished = true
                    onFinishStars(3)
                } else {
                    used.add(botPick.english)
                    chain.add(ChainEntry(false, botPick.english, botPick.ipa, botPick.vietnamese))
                    statusMsg = "Tuyệt lắm! ${selectedPet.labelVi} nối tiếp: ${botPick.english} (${botPick.vietnamese}) → Đến lượt bạn nối chữ '${botPick.english.last()}'!"
                    onSpeak(botPick.english)
                }
            }
        }
    }

    Scaffold(containerColor = Color(0xFFE9EFEA)) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(onClick = onBack) {
                    Text("← Quay lại", fontWeight = FontWeight.Bold, color = Color(0xFF456F62))
                }
                Text(
                    text = "Nối từ (${score} từ)",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF2B3F39)
                )
                TextButton(onClick = {
                    isFinished = true
                    val stars = when {
                        score >= 6 -> 3
                        score >= 3 -> 2
                        score >= 1 -> 1
                        else -> 0
                    }
                    if (stars > 0) onFinishStars(stars)
                }) {
                    Text("Kết thúc", fontWeight = FontWeight.Bold, color = Color(0xFFDF8365))
                }
            }

            if (lastEntry != null) {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFCFBF7)),
                    border = BorderStroke(1.5.dp, Color(0xFFD2DFD7)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp)
                    ) {
                        Text(
                            text = "${selectedPet.labelVi} vừa ra từ:",
                            fontSize = 12.sp,
                            color = Color(0xFF627A72),
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = lastEntry.english.dropLast(1),
                                fontSize = 30.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color(0xFF2B3F39)
                            )
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = Color(0xFFDF8365),
                                modifier = Modifier.padding(start = 2.dp)
                            ) {
                                Text(
                                    text = requiredChar.toString(),
                                    fontSize = 30.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color.White,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "${lastEntry.ipa} • ${lastEntry.vietnamese}",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFF456F62)
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        OutlinedButton(onClick = { onSpeak(lastEntry.english) }) {
                            Text("🔊 Nghe phát âm", color = Color(0xFF2B3F39))
                        }
                    }
                }
            }

            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color(0xFFFCFBF7),
                border = BorderStroke(1.dp, Color(0xFFD2DFD7)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = statusMsg,
                    fontSize = 13.sp,
                    color = Color(0xFF2B3F39),
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.padding(12.dp)
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = inputText,
                    onValueChange = { inputText = it.uppercase() },
                    placeholder = { Text("Gõ từ bắt đầu bằng '$requiredChar'...") },
                    singleLine = true,
                    modifier = Modifier.weight(1f)
                )
                Button(
                    onClick = { submitWord(inputText) },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5B8C7D)),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Nối từ", fontWeight = FontWeight.Bold)
                }
            }

            if (easyHints.isNotEmpty()) {
                Text(
                    text = "Gợi ý chọn nhanh (chữ '$requiredChar'):",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF627A72)
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    easyHints.forEach { hint ->
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = Color(0xFFFCFBF7),
                            border = BorderStroke(1.5.dp, Color(0xFF5B8C7D)),
                            modifier = Modifier.clickable { submitWord(hint.english) }
                        ) {
                            Text(
                                text = "${hint.english} (${hint.vietnamese})",
                                fontSize = 12.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF2B3F39),
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                            )
                        }
                    }
                }
            }

            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFCFBF7)),
                border = BorderStroke(1.dp, Color(0xFFD2DFD7)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Chuỗi nối từ (${chain.size} từ):",
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        color = Color(0xFF627A72)
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        chain.forEachIndexed { idx, item ->
                            if (idx > 0) {
                                Text("→", fontWeight = FontWeight.Bold, color = Color(0xFF627A72))
                            }
                            Surface(
                                shape = RoundedCornerShape(9.dp),
                                color = if (item.isPlayer) Color(0xFFE1EEE9) else Color(0xFFF3F6F2),
                                border = BorderStroke(1.dp, if (item.isPlayer) Color(0xFF5B8C7D) else Color(0xFFD2DFD7)),
                                modifier = Modifier.clickable { onSpeak(item.english) }
                            ) {
                                Text(
                                    text = item.english,
                                    fontSize = 12.5.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color(0xFF2B3F39),
                                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp)
                                )
                            }
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(72.dp))
        }
    }

    if (isFinished) {
        val stars = when {
            score >= 6 -> 3
            score >= 3 -> 2
            score >= 1 -> 1
            else -> 0
        }
        ResultDialog(
            stars = stars,
            summary = "Bạn đã nối thành công $score từ tiếng Anh cùng ${selectedPet.labelVi}!",
            onReplay = {
                isFinished = false
                sessionSeed++
            },
            onHome = onBack
        )
    }
}
