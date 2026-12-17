package com.example.kidsenglish.ui.components

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.speech.RecognizerIntent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kidsenglish.data.VocabularyRepository
import com.example.kidsenglish.domain.PingoAiTutor
import com.example.kidsenglish.model.PetHat
import com.example.kidsenglish.model.PetSpecies
import com.example.kidsenglish.ui.theme.DeepBlue
import com.example.kidsenglish.ui.theme.SkyBlue
import com.example.kidsenglish.ui.theme.WarmOrange
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.Locale
import kotlin.math.roundToInt

private data class ChatMsg(val isPingo: Boolean, val text: String)

@Composable
fun FloatingMascotOverlay(
    hintMessage: String,
    reactionTrigger: Int,
    selectedPet: PetSpecies = PetSpecies.PENGUIN,
    selectedHat: PetHat = PetHat.BOW,
    petLevel: Int = 1,
    onTapMascot: () -> Unit,
    onSpeak: (String) -> Unit
) {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("pingo_ai_prefs", Context.MODE_PRIVATE) }
    val density = LocalDensity.current
    val config = LocalConfiguration.current
    val screenW = with(density) { config.screenWidthDp.dp.toPx() }
    val screenH = with(density) { config.screenHeightDp.dp.toPx() }
    val mascotSizePx = with(density) { 72.dp.toPx() }

    var targetX by remember { mutableFloatStateOf(screenW - mascotSizePx - 32f) }
    var targetY by remember { mutableFloatStateOf(screenH - mascotSizePx - 180f) }
    var isDragging by remember { mutableStateOf(false) }

    val animatedX by animateFloatAsState(
        targetValue = targetX,
        animationSpec = if (isDragging) spring(stiffness = Spring.StiffnessHigh) else spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        ),
        label = "pingo_x"
    )
    val animatedY by animateFloatAsState(
        targetValue = targetY,
        animationSpec = if (isDragging) spring(stiffness = Spring.StiffnessHigh) else spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        ),
        label = "pingo_y"
    )

    var showBubble by remember { mutableStateOf(false) }
    var showChatDialog by remember { mutableStateOf(false) }
    var geminiKey by remember { mutableStateOf(prefs.getString("gemini_api_key", "") ?: "") }
    var inputText by remember { mutableStateOf("") }
    var patrolStep by remember { mutableIntStateOf(0) }
    val scope = rememberCoroutineScope()
    val messages = remember {
        mutableStateListOf(
            ChatMsg(
                true,
                "Xin chào! Mình là ${selectedPet.labelVi}. Bạn có thể hỏi bất cứ điều gì: tra từ, dịch câu Anh – Việt, ngữ pháp, giải toán, khoa học, kể chuyện hoặc bấm Tập nói để luyện phát âm nhé."
            )
        )
    }

    val speechLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val spokenList = result.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
            val spoken = spokenList?.firstOrNull()?.trim()?.uppercase(Locale.US) ?: ""
            if (spoken.isNotEmpty()) {
                messages.add(ChatMsg(false, "🗣️ \"$spoken\""))
                val matchedWord = VocabularyRepository.allWords.firstOrNull {
                    spoken.contains(it.english.uppercase(Locale.US))
                }
                if (matchedWord != null) {
                    messages.add(
                        ChatMsg(
                            true,
                            "🌟 Xuất sắc! Bé phát âm chuẩn từ ${matchedWord.english} (${matchedWord.vietnamese} ${matchedWord.emoji}) rồi!"
                        )
                    )
                    onSpeak("Awesome! ${matchedWord.english}!")
                } else {
                    messages.add(
                        ChatMsg(
                            true,
                            "👏 Pingo nghe bé nói \"$spoken\"! Bé thử đọc tên một con vật hoặc quả bằng tiếng Anh nhé!"
                        )
                    )
                }
            }
        }
    }

    val startVoicePractice: () -> Unit = {
        try {
            val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                putExtra(RecognizerIntent.EXTRA_LANGUAGE, "en-US")
                putExtra(RecognizerIntent.EXTRA_PROMPT, "Bé hãy đọc to một từ tiếng Anh cho Pingo nghe nhé!")
            }
            speechLauncher.launch(intent)
        } catch (_: Exception) {
            messages.add(ChatMsg(true, "🎤 Thiết bị hiện chưa cài dịch vụ nhận diện giọng nói của Google."))
        }
    }

    val infiniteTransition = rememberInfiniteTransition(label = "pingo_bob")
    val bobOffset by infiniteTransition.animateFloat(
        initialValue = -6f,
        targetValue = 6f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1200),
            repeatMode = RepeatMode.Reverse
        ),
        label = "bob_y"
    )

    // Autonomous gentle patrol every 8s when idle
    LaunchedEffect(isDragging, showChatDialog) {
        while (!isDragging && !showChatDialog) {
            delay(8000L)
            patrolStep = (patrolStep + 1) % 4
            val maxX = (screenW - mascotSizePx - 24f).coerceAtLeast(24f)
            val maxY = (screenH - mascotSizePx - 140f).coerceAtLeast(120f)
            when (patrolStep) {
                0 -> { targetX = maxX; targetY = maxY }
                1 -> { targetX = maxX; targetY = (screenH * 0.52f).coerceIn(120f, maxY) }
                2 -> { targetX = 24f; targetY = maxY }
                else -> { targetX = maxX; targetY = (screenH * 0.34f).coerceIn(120f, maxY) }
            }
        }
    }

    // Autonomous movement & reaction bubble on answers
    LaunchedEffect(reactionTrigger) {
        if (reactionTrigger > 0) {
            val maxX = (screenW - mascotSizePx - 24f).coerceAtLeast(24f)
            if (hintMessage.startsWith("🎉")) {
                targetX = maxX
                targetY = (screenH * 0.22f).coerceAtLeast(100f)
            } else {
                targetX = 24f
                targetY = (screenH * 0.62f).coerceAtLeast(140f)
            }
            showBubble = true
        }
    }

    LaunchedEffect(showBubble, hintMessage) {
        if (showBubble) {
            delay(3800L)
            showBubble = false
        }
    }

    val alignBubbleStart = animatedX < screenW / 2f

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            horizontalAlignment = if (alignBubbleStart) Alignment.Start else Alignment.End,
            modifier = Modifier
                .offset {
                    IntOffset(
                        x = animatedX.roundToInt(),
                        y = (animatedY + bobOffset).roundToInt()
                    )
                }
                .pointerInput(screenW, screenH) {
                    detectDragGestures(
                        onDragStart = { isDragging = true },
                        onDragEnd = { isDragging = false },
                        onDragCancel = { isDragging = false }
                    ) { change, dragAmount ->
                        change.consume()
                        targetX = (targetX + dragAmount.x).coerceIn(16f, screenW - mascotSizePx - 16f)
                        targetY = (targetY + dragAmount.y).coerceIn(80f, screenH - mascotSizePx - 40f)
                    }
                }
        ) {
            AnimatedVisibility(visible = showBubble) {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = Color.White,
                    border = BorderStroke(2.dp, SkyBlue),
                    shadowElevation = 6.dp,
                    modifier = Modifier
                        .padding(bottom = 6.dp)
                        .widthIn(max = 220.dp)
                ) {
                    Text(
                        text = hintMessage,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                    )
                }
            }

            Box(
                modifier = Modifier
                    .size(78.dp)
                    .clickable {
                        showBubble = true
                        showChatDialog = true
                        onTapMascot()
                    },
                contentAlignment = Alignment.Center
            ) {
                ChibiPingoAvatar(
                    hat = selectedHat,
                    petLevel = petLevel,
                    petSpecies = selectedPet,
                    size = 76.dp,
                    isExcited = showBubble
                )
            }
        }
    }

    if (showChatDialog) {
        AlertDialog(
            onDismissRequest = { showChatDialog = false },
            title = {
                Text(
                    text = "${selectedPet.labelVi} • Hỏi bài & Luyện nói",
                    fontWeight = FontWeight.Bold,
                    color = DeepBlue
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = 210.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        items(messages) { msg ->
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = if (msg.isPingo) Color(0xFFE3F2FD) else DeepBlue
                            ) {
                                Text(
                                    text = msg.text,
                                    color = if (msg.isPingo) Color.Black else Color.White,
                                    fontSize = 13.sp,
                                    modifier = Modifier.padding(10.dp)
                                )
                            }
                        }
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        AssistChip(
                            onClick = { messages.add(ChatMsg(true, hintMessage)) },
                            label = { Text("💡 Gợi ý", fontSize = 12.sp) }
                        )
                        AssistChip(
                            onClick = {
                                val sample = VocabularyRepository.allWords.random()
                                val text = "📖 ${sample.english} (${sample.ipa}) ${sample.emoji} nghĩa là \"${sample.vietnamese}\"."
                                messages.add(ChatMsg(true, text))
                                onSpeak(sample.english)
                            },
                            label = { Text("📖 Từ ngẫu nhiên", fontSize = 12.sp) }
                        )
                        AssistChip(
                            onClick = {
                                scope.launch {
                                    val ans = PingoAiTutor.askGeminiOrOffline("Sao Hỏa là gì?", geminiKey, selectedPet)
                                    messages.add(ChatMsg(true, ans))
                                }
                            },
                            label = { Text("🌍 Khoa học", fontSize = 12.sp) }
                        )
                        AssistChip(
                            onClick = startVoicePractice,
                            label = { Text("🎤 Tập nói", fontSize = 12.sp) }
                        )
                    }

                    OutlinedTextField(
                        value = inputText,
                        onValueChange = { inputText = it },
                        placeholder = { Text("Hỏi bất cứ điều gì (từ vựng, dịch câu, toán, khoa học...)", fontSize = 12.sp) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = geminiKey,
                        onValueChange = {
                            geminiKey = it
                            prefs.edit().putString("gemini_api_key", it.trim()).apply()
                        },
                        placeholder = { Text("Gemini API Key (tùy chọn)", fontSize = 12.sp) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    TextButton(onClick = { showChatDialog = false }) {
                        Text("Đóng")
                    }
                    Button(
                        onClick = startVoicePractice,
                        colors = ButtonDefaults.buttonColors(containerColor = WarmOrange)
                    ) {
                        Text("🎤 Nói")
                    }
                    Button(
                        onClick = {
                            val q = inputText.trim()
                            if (q.isNotEmpty()) {
                                inputText = ""
                                messages.add(ChatMsg(false, q))
                                scope.launch {
                                    val ans = PingoAiTutor.askGeminiOrOffline(q, geminiKey, selectedPet)
                                    messages.add(ChatMsg(true, ans))
                                }
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = DeepBlue)
                    ) {
                        Text("Gửi")
                    }
                }
            }
        )
    }
}
