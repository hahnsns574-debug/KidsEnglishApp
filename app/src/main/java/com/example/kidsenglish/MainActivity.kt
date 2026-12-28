package com.example.kidsenglish

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.kidsenglish.audio.SoundEffectManager
import com.example.kidsenglish.audio.TtsManager
import com.example.kidsenglish.data.ProgressManager
import com.example.kidsenglish.model.DifficultyLevel
import com.example.kidsenglish.model.GameType
import com.example.kidsenglish.model.Topic
import com.example.kidsenglish.ui.components.FloatingMascotOverlay
import com.example.kidsenglish.ui.screens.BubblePopScreen
import com.example.kidsenglish.ui.screens.FlashcardsScreen
import com.example.kidsenglish.ui.screens.HomeScreen
import com.example.kidsenglish.ui.screens.ImageScannerScreen
import com.example.kidsenglish.ui.screens.PhoneticsQuizScreen
import com.example.kidsenglish.ui.screens.PictureMatchingScreen
import com.example.kidsenglish.ui.screens.WordChainScreen
import com.example.kidsenglish.ui.screens.WordScrambleScreen
import com.example.kidsenglish.ui.theme.KidsEnglishTheme

class MainActivity : ComponentActivity() {
    private lateinit var ttsManager: TtsManager
    private lateinit var soundEffects: SoundEffectManager
    private lateinit var progressManager: ProgressManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        ttsManager = TtsManager(this)
        soundEffects = SoundEffectManager()
        progressManager = ProgressManager(this)

        setContent {
            KidsEnglishTheme {
                val navController = rememberNavController()
                var userStats by remember { mutableStateOf(progressManager.loadStats()) }
                var selectedDifficulty by remember { mutableStateOf(DifficultyLevel.EASY) }
                var selectedTopic by remember { mutableStateOf(Topic.ALL) }
                var reactionTrigger by remember { mutableIntStateOf(0) }
                var reactionMessage by remember { mutableStateOf("") }

                val recordWord: (String, Boolean) -> Unit = { wordId, isCorrect ->
                    if (isCorrect) {
                        soundEffects.playCorrect()
                        reactionMessage = "🎉 Tuyệt đỉnh! Bé nhận +1 🍓 cho Pingo!"
                    } else {
                        soundEffects.playWrong()
                        reactionMessage = "🐧 Cố lên bé yêu! Chạm vào Pingo để hỏi bài nhé!"
                    }
                    reactionTrigger++
                    userStats = progressManager.recordWordResult(wordId, isCorrect)
                }

                val finishGame: (Int) -> Unit = { starsEarned ->
                    if (starsEarned >= 2) soundEffects.playVictory()
                    userStats = progressManager.recordGameCompletion(selectedDifficulty, starsEarned)
                }

                val backStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = backStackEntry?.destination?.route ?: "home"
                val mascotHint = when (currentRoute) {
                    "word_scramble" -> "Gợi ý: Xếp các chữ cái để tạo từ tiếng Anh đúng nghĩa nhé."
                    "picture_matching" -> "Gợi ý: Lật 2 thẻ có hình ảnh và từ khớp nhau."
                    "phonetics_quiz" -> "Gợi ý: Nghe phát âm và đối chiếu ký hiệu IPA."
                    "bubble_pop" -> "Gợi ý: Nghe đọc từ và chọn nhanh quả bóng tương ứng."
                    "word_chain" -> "Gợi ý: Nối từ tiếng Anh bắt đầu bằng chữ cái cuối của từ trước đó."
                    "flashcards" -> "Gợi ý: Chạm vào thẻ để lật xem nghĩa tiếng Việt."
                    "image_scanner" -> "Gợi ý: Hướng camera vào đồ vật để xem từ tiếng Anh."
                    else -> "Chạm vào ${userStats.selectedPet.labelVi} để hỏi từ vựng hoặc luyện phát âm."
                }

                Box(modifier = Modifier.fillMaxSize()) {
                    NavHost(navController = navController, startDestination = "home") {
                        composable("home") {
                            HomeScreen(
                                stats = userStats,
                                selectedDifficulty = selectedDifficulty,
                                selectedTopic = selectedTopic,
                                onSelectDifficulty = { selectedDifficulty = it },
                                onSelectTopic = { selectedTopic = it },
                                onUnlockAll = { userStats = progressManager.unlockAllLevels() },
                                onFeedPet = {
                                    soundEffects.playCorrect()
                                    userStats = progressManager.feedPet()
                                },
                                onSelectPet = { species ->
                                    soundEffects.playCorrect()
                                    userStats = progressManager.selectPetSpecies(species)
                                },
                                onSelectHat = { hat ->
                                    soundEffects.playCorrect()
                                    userStats = progressManager.selectOrBuyHat(hat)
                                },
                                onOpenScanner = { navController.navigate("image_scanner") },
                                onOpenFlashcards = { navController.navigate("flashcards") },
                                onSpeakGreeting = { ttsManager.speak(it) },
                                onStartGame = { gameType ->
                                    val route = when (gameType) {
                                        GameType.WORD_SCRAMBLE -> "word_scramble"
                                        GameType.PICTURE_MATCHING -> "picture_matching"
                                        GameType.PHONETICS_QUIZ -> "phonetics_quiz"
                                        GameType.BUBBLE_POP -> "bubble_pop"
                                        GameType.WORD_CHAIN -> "word_chain"
                                    }
                                    navController.navigate(route)
                                }
                            )
                        }

                        composable("image_scanner") {
                            ImageScannerScreen(
                                selectedPet = userStats.selectedPet,
                                scannedHistory = userStats.scannedWords,
                                onSpeak = { ttsManager.speak(it) },
                                onSaveScannedWord = { wordEn ->
                                    soundEffects.playVictory()
                                    userStats = progressManager.recordScannedWord(wordEn)
                                },
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable("flashcards") {
                            FlashcardsScreen(
                                difficulty = selectedDifficulty,
                                topic = selectedTopic,
                                wordProgress = userStats.wordProgress,
                                onSpeak = { ttsManager.speak(it) },
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable("word_scramble") {
                            WordScrambleScreen(
                                difficulty = selectedDifficulty,
                                topic = selectedTopic,
                                wordProgress = userStats.wordProgress,
                                onSpeak = { ttsManager.speak(it) },
                                onWordResult = recordWord,
                                onFinishStars = finishGame,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable("picture_matching") {
                            PictureMatchingScreen(
                                difficulty = selectedDifficulty,
                                topic = selectedTopic,
                                onSpeak = { ttsManager.speak(it) },
                                onWordResult = recordWord,
                                onFinishStars = finishGame,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable("phonetics_quiz") {
                            PhoneticsQuizScreen(
                                difficulty = selectedDifficulty,
                                topic = selectedTopic,
                                wordProgress = userStats.wordProgress,
                                onSpeak = { ttsManager.speak(it) },
                                onWordResult = recordWord,
                                onFinishStars = finishGame,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable("bubble_pop") {
                            BubblePopScreen(
                                difficulty = selectedDifficulty,
                                topic = selectedTopic,
                                wordProgress = userStats.wordProgress,
                                onSpeak = { ttsManager.speak(it) },
                                onWordResult = recordWord,
                                onFinishStars = finishGame,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable("word_chain") {
                            WordChainScreen(
                                difficulty = selectedDifficulty,
                                selectedPet = userStats.selectedPet,
                                onSpeak = { ttsManager.speak(it) },
                                onWordResult = recordWord,
                                onFinishStars = finishGame,
                                onBack = { navController.popBackStack() }
                            )
                        }
                    }

                    FloatingMascotOverlay(
                        hintMessage = reactionMessage.ifBlank { mascotHint },
                        reactionTrigger = reactionTrigger,
                        selectedPet = userStats.selectedPet,
                        selectedHat = userStats.selectedHat,
                        petLevel = userStats.petLevel,
                        onTapMascot = {
                            soundEffects.playCorrect()
                            ttsManager.speak(userStats.selectedPet.greetEn)
                        },
                        onSpeak = { ttsManager.speak(it) }
                    )
                }
            }
        }
    }

    override fun onDestroy() {
        ttsManager.shutdown()
        soundEffects.release()
        super.onDestroy()
    }
}
