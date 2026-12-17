package com.example.kidsenglish.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kidsenglish.ui.theme.CoralRed
import com.example.kidsenglish.ui.theme.DeepBlue
import com.example.kidsenglish.ui.theme.MintGreen
import com.example.kidsenglish.ui.theme.SunnyYellow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameTopBar(
    title: String,
    progressText: String,
    remainingSeconds: Int?,
    onBack: () -> Unit
) {
    TopAppBar(
        title = {
            Column {
                Text(title, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text(progressText, fontSize = 13.sp, color = Color.White.copy(alpha = 0.9f))
            }
        },
        navigationIcon = {
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Quay lại",
                    tint = Color.White
                )
            }
        },
        actions = {
            if (remainingSeconds != null) {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = if (remainingSeconds <= 10) CoralRed else Color.White.copy(alpha = 0.2f),
                    modifier = Modifier.padding(end = 12.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Timer,
                            contentDescription = null,
                            tint = Color.White
                        )
                        Text(
                            text = " ${remainingSeconds}s",
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = DeepBlue,
            titleContentColor = Color.White
        )
    )
}

@Composable
fun ResultDialog(
    stars: Int,
    scoreText: String,
    isTimeUp: Boolean = false,
    onReplay: () -> Unit,
    onHome: () -> Unit
) {
    val starString = buildString {
        repeat(stars) { append("⭐ ") }
        repeat(3 - stars) { append("☆ ") }
    }.trim()

    val headline = when {
        isTimeUp -> "Hết giờ rồi!"
        stars >= 2 -> "Tuyệt vời quá!"
        stars == 1 -> "Cố gắng tốt lắm!"
        else -> "Thử lại nhé!"
    }

    AlertDialog(
        onDismissRequest = {},
        title = {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(starString, fontSize = 36.sp)
                Spacer(modifier = Modifier.height(8.dp))
                Text(headline, fontWeight = FontWeight.Bold, fontSize = 22.sp)
            }
        },
        text = {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(scoreText, style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = if (stars >= 2) "Bạn đã đạt chuẩn qua màn (≥ 70%)!" else "Đạt ≥ 70% để nhận 2–3 sao nhé!",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )
            }
        },
        confirmButton = {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedButton(
                    onClick = onHome,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Trang chủ")
                }
                Button(
                    onClick = onReplay,
                    colors = ButtonDefaults.buttonColors(containerColor = MintGreen),
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Chơi lại", fontWeight = FontWeight.Bold)
                }
            }
        }
    )
}
