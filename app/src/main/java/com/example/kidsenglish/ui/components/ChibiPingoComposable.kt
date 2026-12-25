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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kidsenglish.model.PetHat
import com.example.kidsenglish.model.PetSpecies

/**
 * Hand-inked cozy storybook companion avatar (Miffy / Quiet-Place picture-book style):
 * Soft espresso outlines, wide-set tiny dot eyes, rosy cheek dots, cozy terracotta/sage sweater.
 */
@Composable
fun ChibiPingoAvatar(
    hat: PetHat,
    petLevel: Int,
    petSpecies: PetSpecies = PetSpecies.RABBIT,
    size: Dp = 84.dp,
    isExcited: Boolean = false
) {
    val transition = rememberInfiniteTransition(label = "pet_anim")
    val limbAngle by transition.animateFloat(
        initialValue = -8f,
        targetValue = if (isExcited) 22f else 10f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = if (isExcited) 280 else 1000),
            repeatMode = RepeatMode.Reverse
        ),
        label = "limb_move"
    )
    val eyeScaleY by transition.animateFloat(
        initialValue = 1f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = keyframes {
                durationMillis = 3600
                1f at 0
                1f at 3300
                0.15f at 3440
                1f at 3600
            }
        ),
        label = "eye_blink"
    )

    val ink = Color(0xFF423E3A)
    val cream = Color(0xFFFCFBF7)
    val blush = Color(0xB8EDA698)
    val outfitColor = when (petSpecies) {
        PetSpecies.FOX, PetSpecies.CAT, PetSpecies.OWL -> Color(0xFF6C8C82)
        else -> Color(0xFFDF8365)
    }
    val headColor = when (petSpecies) {
        PetSpecies.RABBIT -> cream
        PetSpecies.PENGUIN -> Color(0xFF526D7A)
        PetSpecies.FOX -> Color(0xFFD9825B)
        PetSpecies.CAT -> Color(0xFFE8C68A)
        PetSpecies.OWL -> Color(0xFF9A826F)
    }
    val footColor = when (petSpecies) {
        PetSpecies.PENGUIN, PetSpecies.OWL -> Color(0xFFE2A45B)
        else -> headColor
    }

    Box(modifier = Modifier.size(size), contentAlignment = Alignment.TopCenter) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = this.size.width
            val h = this.size.height
            val strokePx = (w * 0.022f).coerceAtLeast(1.8f)
            val outline = Stroke(width = strokePx, cap = StrokeCap.Round, join = StrokeJoin.Round)

            // Soft ground shadow
            drawOval(
                color = Color(0x1F423E3A),
                topLeft = Offset(w * 0.30f, h * 0.90f),
                size = Size(w * 0.40f, h * 0.07f)
            )

            // Species-specific Ears
            when (petSpecies) {
                PetSpecies.RABBIT -> {
                    val leftEar = Path().apply {
                        moveTo(w * 0.37f, h * 0.31f)
                        cubicTo(w * 0.34f, h * 0.09f, w * 0.46f, h * 0.08f, w * 0.46f, h * 0.29f)
                        close()
                    }
                    val rightEar = Path().apply {
                        moveTo(w * 0.63f, h * 0.31f)
                        cubicTo(w * 0.66f, h * 0.09f, w * 0.54f, h * 0.08f, w * 0.54f, h * 0.29f)
                        close()
                    }
                    drawPath(leftEar, color = cream)
                    drawPath(leftEar, color = ink, style = outline)
                    drawPath(rightEar, color = cream)
                    drawPath(rightEar, color = ink, style = outline)
                    drawLine(
                        color = blush,
                        start = Offset(w * 0.41f, h * 0.17f),
                        end = Offset(w * 0.42f, h * 0.27f),
                        strokeWidth = strokePx * 1.15f,
                        cap = StrokeCap.Round
                    )
                    drawLine(
                        color = blush,
                        start = Offset(w * 0.59f, h * 0.17f),
                        end = Offset(w * 0.58f, h * 0.27f),
                        strokeWidth = strokePx * 1.15f,
                        cap = StrokeCap.Round
                    )
                }

                PetSpecies.FOX, PetSpecies.CAT, PetSpecies.OWL -> {
                    val leftEar = Path().apply {
                        moveTo(w * 0.30f, h * 0.37f)
                        lineTo(w * 0.31f, h * 0.16f)
                        lineTo(w * 0.44f, h * 0.28f)
                        close()
                    }
                    val rightEar = Path().apply {
                        moveTo(w * 0.70f, h * 0.37f)
                        lineTo(w * 0.69f, h * 0.16f)
                        lineTo(w * 0.56f, h * 0.28f)
                        close()
                    }
                    drawPath(leftEar, color = headColor)
                    drawPath(leftEar, color = ink, style = outline)
                    drawPath(rightEar, color = headColor)
                    drawPath(rightEar, color = ink, style = outline)
                }

                PetSpecies.PENGUIN -> Unit
            }

            // Little Feet
            drawOval(color = footColor, topLeft = Offset(w * 0.35f, h * 0.85f), size = Size(w * 0.12f, h * 0.07f))
            drawOval(color = ink, topLeft = Offset(w * 0.35f, h * 0.85f), size = Size(w * 0.12f, h * 0.07f), style = outline)
            drawOval(color = footColor, topLeft = Offset(w * 0.53f, h * 0.85f), size = Size(w * 0.12f, h * 0.07f))
            drawOval(color = ink, topLeft = Offset(w * 0.53f, h * 0.85f), size = Size(w * 0.12f, h * 0.07f), style = outline)

            // Cozy Little Sleeves (Animated)
            rotate(degrees = limbAngle, pivot = Offset(w * 0.34f, h * 0.65f)) {
                drawOval(color = outfitColor, topLeft = Offset(w * 0.23f, h * 0.64f), size = Size(w * 0.14f, h * 0.16f))
                drawOval(color = ink, topLeft = Offset(w * 0.23f, h * 0.64f), size = Size(w * 0.14f, h * 0.16f), style = outline)
            }
            rotate(degrees = -limbAngle, pivot = Offset(w * 0.66f, h * 0.65f)) {
                drawOval(color = outfitColor, topLeft = Offset(w * 0.63f, h * 0.64f), size = Size(w * 0.14f, h * 0.16f))
                drawOval(color = ink, topLeft = Offset(w * 0.63f, h * 0.64f), size = Size(w * 0.14f, h * 0.16f), style = outline)
            }

            // A-Line Cozy Storybook Sweater / Dress
            val dress = Path().apply {
                moveTo(w * 0.34f, h * 0.62f)
                lineTo(w * 0.30f, h * 0.85f)
                quadraticTo(w * 0.50f, h * 0.90f, w * 0.70f, h * 0.85f)
                lineTo(w * 0.66f, h * 0.62f)
                close()
            }
            drawPath(dress, color = outfitColor)
            drawPath(dress, color = ink, style = outline)

            // Cream Peter-Pan Collar
            val collar = Path().apply {
                moveTo(w * 0.38f, h * 0.62f)
                quadraticTo(w * 0.44f, h * 0.69f, w * 0.50f, h * 0.64f)
                quadraticTo(w * 0.56f, h * 0.69f, w * 0.62f, h * 0.62f)
            }
            drawPath(collar, color = cream)
            drawPath(collar, color = ink, style = outline)

            // Chubby Rounded Storybook Head
            drawOval(color = headColor, topLeft = Offset(w * 0.28f, h * 0.26f), size = Size(w * 0.44f, h * 0.38f))
            if (petSpecies == PetSpecies.PENGUIN || petSpecies == PetSpecies.OWL) {
                drawOval(color = cream, topLeft = Offset(w * 0.33f, h * 0.35f), size = Size(w * 0.34f, h * 0.27f))
            } else if (petSpecies == PetSpecies.FOX) {
                drawOval(color = cream, topLeft = Offset(w * 0.31f, h * 0.44f), size = Size(w * 0.38f, h * 0.19f))
            }
            drawOval(color = ink, topLeft = Offset(w * 0.28f, h * 0.26f), size = Size(w * 0.44f, h * 0.38f), style = outline)

            // Soft Rosy Blush Dots
            drawOval(color = blush, topLeft = Offset(w * 0.30f, h * 0.48f), size = Size(w * 0.075f, h * 0.042f))
            drawOval(color = blush, topLeft = Offset(w * 0.625f, h * 0.48f), size = Size(w * 0.075f, h * 0.042f))

            // Minimalist Tiny Wide-Set Dot Eyes
            val eyeH = (w * 0.046f * eyeScaleY).coerceAtLeast(1.8f)
            val eyeW = w * 0.046f
            drawOval(color = ink, topLeft = Offset(w * 0.37f, h * 0.45f - eyeH / 2f), size = Size(eyeW, eyeH))
            drawOval(color = ink, topLeft = Offset(w * 0.584f, h * 0.45f - eyeH / 2f), size = Size(eyeW, eyeH))

            // Minimalist Storybook Mouth / Beak
            when (petSpecies) {
                PetSpecies.RABBIT -> {
                    drawLine(ink, Offset(w * 0.48f, h * 0.48f), Offset(w * 0.52f, h * 0.515f), strokeWidth = strokePx * 0.85f, cap = StrokeCap.Round)
                    drawLine(ink, Offset(w * 0.52f, h * 0.48f), Offset(w * 0.48f, h * 0.515f), strokeWidth = strokePx * 0.85f, cap = StrokeCap.Round)
                }
                PetSpecies.PENGUIN, PetSpecies.OWL -> {
                    drawOval(color = Color(0xFFE2A45B), topLeft = Offset(w * 0.455f, h * 0.475f), size = Size(w * 0.09f, h * 0.055f))
                    drawOval(color = ink, topLeft = Offset(w * 0.455f, h * 0.475f), size = Size(w * 0.09f, h * 0.055f), style = outline)
                }
                else -> {
                    drawCircle(color = ink, radius = w * 0.022f, center = Offset(w * 0.50f, h * 0.485f))
                }
            }
        }

        if (hat != PetHat.SNOW) {
            Text(
                text = hat.icon,
                fontSize = (size.value * 0.22f).sp,
                modifier = Modifier.offset(y = (-2).dp)
            )
        }
    }
}
