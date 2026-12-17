package com.example.kidsenglish.ui.components

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.keyframes
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kidsenglish.model.PetHat

/**
 * Animated Kawaii Chibi Spirit Pet Penguin ("Linh Thú Cánh Cụt Pingo")
 * rendered natively with Jetpack Compose Canvas:
 * - Blinks big glossy anime eyes
 * - Flaps stubby pastel-blue flippers
 * - Glows with evolution aura at Lv.2+
 * - Wears cute unlockable hats on top!
 */
@Composable
fun ChibiPingoAvatar(
    hat: PetHat,
    petLevel: Int,
    size: Dp = 84.dp,
    isExcited: Boolean = false
) {
    val transition = rememberInfiniteTransition(label = "chibi_pingo")
    val wingAngle by transition.animateFloat(
        initialValue = -12f,
        targetValue = if (isExcited) 32f else 16f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = if (isExcited) 280 else 900),
            repeatMode = RepeatMode.Reverse
        ),
        label = "wing_flap"
    )
    val eyeScaleY by transition.animateFloat(
        initialValue = 1f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = keyframes {
                durationMillis = 3400
                1f at 0
                1f at 3100
                0.12f at 3250
                1f at 3400
            }
        ),
        label = "eye_blink"
    )

    Box(modifier = Modifier.size(size), contentAlignment = Alignment.TopCenter) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = this.size.width
            val h = this.size.height

            // Magical Aura for Lv.2+
            if (petLevel >= 2) {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(Color(0x66F472B6), Color(0x3338BDF8), Color.Transparent)
                    ),
                    radius = w * 0.48f,
                    center = Offset(w * 0.5f, h * 0.55f)
                )
            }

            // Cute Orange Feet
            drawOval(
                color = Color(0xFFFB923C),
                topLeft = Offset(w * 0.27f, h * 0.85f),
                size = Size(w * 0.18f, h * 0.1f)
            )
            drawOval(
                color = Color(0xFFFB923C),
                topLeft = Offset(w * 0.55f, h * 0.85f),
                size = Size(w * 0.18f, h * 0.1f)
            )

            // Left & Right Chubby Flippers
            rotate(degrees = wingAngle, pivot = Offset(w * 0.2f, h * 0.55f)) {
                drawOval(
                    color = Color(0xFF60A5FA),
                    topLeft = Offset(w * 0.08f, h * 0.48f),
                    size = Size(w * 0.16f, h * 0.28f)
                )
            }
            rotate(degrees = -wingAngle, pivot = Offset(w * 0.8f, h * 0.55f)) {
                drawOval(
                    color = Color(0xFF60A5FA),
                    topLeft = Offset(w * 0.76f, h * 0.48f),
                    size = Size(w * 0.16f, h * 0.28f)
                )
            }

            // Plump Chibi Pastel Blue Body
            drawOval(
                brush = Brush.verticalGradient(listOf(Color(0xFF60A5FA), Color(0xFF3B82F6))),
                topLeft = Offset(w * 0.18f, h * 0.2f),
                size = Size(w * 0.64f, h * 0.7f)
            )

            // White Tummy & Face Mask
            drawOval(
                color = Color.White,
                topLeft = Offset(w * 0.24f, h * 0.31f),
                size = Size(w * 0.52f, h * 0.55f)
            )

            // Rosy Kawaii Blush Cheeks
            drawOval(
                color = Color(0xD9FDA4AF),
                topLeft = Offset(w * 0.23f, h * 0.49f),
                size = Size(w * 0.11f, h * 0.065f)
            )
            drawOval(
                color = Color(0xD9FDA4AF),
                topLeft = Offset(w * 0.66f, h * 0.49f),
                size = Size(w * 0.11f, h * 0.065f)
            )

            // Big Glossy Anime Eyes (with blink)
            val eyeH = (h * 0.15f * eyeScaleY).coerceAtLeast(2f)
            val eyeTop = h * 0.44f - eyeH / 2f
            drawOval(
                color = Color(0xFF1E293B),
                topLeft = Offset(w * 0.29f, eyeTop),
                size = Size(w * 0.14f, eyeH)
            )
            drawOval(
                color = Color(0xFF1E293B),
                topLeft = Offset(w * 0.57f, eyeTop),
                size = Size(w * 0.14f, eyeH)
            )
            if (eyeScaleY > 0.4f) {
                drawCircle(Color.White, radius = w * 0.028f, center = Offset(w * 0.34f, h * 0.415f))
                drawCircle(Color.White, radius = w * 0.014f, center = Offset(w * 0.39f, h * 0.46f))
                drawCircle(Color.White, radius = w * 0.028f, center = Offset(w * 0.62f, h * 0.415f))
                drawCircle(Color.White, radius = w * 0.014f, center = Offset(w * 0.67f, h * 0.46f))
            }

            // Cute Tiny Beak
            drawOval(
                color = Color(0xFFFB923C),
                topLeft = Offset(w * 0.44f, h * 0.47f),
                size = Size(w * 0.12f, h * 0.075f)
            )

            // Pink Star Collar & Golden Bell
            drawOval(
                color = Color(0xFFF472B6),
                topLeft = Offset(w * 0.31f, h * 0.6f),
                size = Size(w * 0.38f, h * 0.055f)
            )
            drawCircle(
                color = Color(0xFFFBBF24),
                radius = w * 0.048f,
                center = Offset(w * 0.5f, h * 0.645f)
            )
        }

        // Cute Hat / Accessory on Pingo's Head
        if (hat != PetHat.SNOW) {
            Text(
                text = hat.icon,
                fontSize = (size.value * 0.28f).sp,
                modifier = Modifier.offset(y = (-2).dp)
            )
        }
    }
}
