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
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kidsenglish.model.PetHat
import com.example.kidsenglish.model.PetSpecies

/**
 * Clean flat-storybook multi-species companion pet avatar:
 * Supports Penguin Pingo, Fox Foxy, Rabbit Mochi, Cat Leo, and Owl Ollie.
 */
@Composable
fun ChibiPingoAvatar(
    hat: PetHat,
    petLevel: Int,
    petSpecies: PetSpecies = PetSpecies.PENGUIN,
    size: Dp = 84.dp,
    isExcited: Boolean = false
) {
    val transition = rememberInfiniteTransition(label = "pet_anim")
    val limbAngle by transition.animateFloat(
        initialValue = -10f,
        targetValue = if (isExcited) 26f else 12f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = if (isExcited) 300 else 950),
            repeatMode = RepeatMode.Reverse
        ),
        label = "limb_move"
    )
    val eyeScaleY by transition.animateFloat(
        initialValue = 1f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = keyframes {
                durationMillis = 3500
                1f at 0
                1f at 3200
                0.14f at 3340
                1f at 3500
            }
        ),
        label = "eye_blink"
    )

    val mainBodyColor = when (petSpecies) {
        PetSpecies.PENGUIN -> Color(0xFF334155)
        PetSpecies.FOX -> Color(0xFFEA580C)
        PetSpecies.RABBIT -> Color(0xFFFFFFFF)
        PetSpecies.CAT -> Color(0xFFF59E0B)
        PetSpecies.OWL -> Color(0xFF854D0E)
    }
    val bellyColor = when (petSpecies) {
        PetSpecies.PENGUIN -> Color(0xFFFFFFFF)
        PetSpecies.FOX -> Color(0xFFFFF7ED)
        PetSpecies.RABBIT -> Color(0xFFFDF2F8)
        PetSpecies.CAT -> Color(0xFFFEF3C7)
        PetSpecies.OWL -> Color(0xFFFEF9C3)
    }
    val footColor = when (petSpecies) {
        PetSpecies.PENGUIN, PetSpecies.OWL -> Color(0xFFF97316)
        PetSpecies.FOX -> Color(0xFF1E293B)
        PetSpecies.RABBIT -> Color(0xFFFBCFE8)
        PetSpecies.CAT -> Color(0xFFD97706)
    }

    Box(modifier = Modifier.size(size), contentAlignment = Alignment.TopCenter) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = this.size.width
            val h = this.size.height

            // Soft ground shadow
            drawOval(
                color = Color(0x180F172A),
                topLeft = Offset(w * 0.22f, h * 0.89f),
                size = Size(w * 0.56f, h * 0.08f)
            )

            // Species-specific Ears (Fox, Rabbit, Cat, Owl)
            when (petSpecies) {
                PetSpecies.FOX, PetSpecies.CAT -> {
                    val innerEar = if (petSpecies == PetSpecies.FOX) Color(0xFFFFEDD5) else Color(0xFFF9A8D4)
                    val leftEar = Path().apply {
                        moveTo(w * 0.22f, h * 0.36f)
                        lineTo(w * 0.16f, h * 0.10f)
                        lineTo(w * 0.40f, h * 0.24f)
                        close()
                    }
                    val rightEar = Path().apply {
                        moveTo(w * 0.78f, h * 0.36f)
                        lineTo(w * 0.84f, h * 0.10f)
                        lineTo(w * 0.60f, h * 0.24f)
                        close()
                    }
                    drawPath(leftEar, color = mainBodyColor)
                    drawPath(rightEar, color = mainBodyColor)

                    val leftInner = Path().apply {
                        moveTo(w * 0.24f, h * 0.32f)
                        lineTo(w * 0.20f, h * 0.16f)
                        lineTo(w * 0.35f, h * 0.25f)
                        close()
                    }
                    val rightInner = Path().apply {
                        moveTo(w * 0.76f, h * 0.32f)
                        lineTo(w * 0.80f, h * 0.16f)
                        lineTo(w * 0.65f, h * 0.25f)
                        close()
                    }
                    drawPath(leftInner, color = innerEar)
                    drawPath(rightInner, color = innerEar)
                }

                PetSpecies.RABBIT -> {
                    rotate(degrees = limbAngle * 0.25f, pivot = Offset(w * 0.36f, h * 0.28f)) {
                        drawOval(
                            color = Color.White,
                            topLeft = Offset(w * 0.26f, h * 0.03f),
                            size = Size(w * 0.16f, h * 0.32f)
                        )
                        drawOval(
                            color = Color(0xFFCBD5E1),
                            topLeft = Offset(w * 0.26f, h * 0.03f),
                            size = Size(w * 0.16f, h * 0.32f),
                            style = Stroke(width = 2f)
                        )
                        drawOval(
                            color = Color(0xFFF9A8D4),
                            topLeft = Offset(w * 0.30f, h * 0.08f),
                            size = Size(w * 0.08f, h * 0.22f)
                        )
                    }
                    rotate(degrees = -limbAngle * 0.25f, pivot = Offset(w * 0.64f, h * 0.28f)) {
                        drawOval(
                            color = Color.White,
                            topLeft = Offset(w * 0.58f, h * 0.03f),
                            size = Size(w * 0.16f, h * 0.32f)
                        )
                        drawOval(
                            color = Color(0xFFCBD5E1),
                            topLeft = Offset(w * 0.58f, h * 0.03f),
                            size = Size(w * 0.16f, h * 0.32f),
                            style = Stroke(width = 2f)
                        )
                        drawOval(
                            color = Color(0xFFF9A8D4),
                            topLeft = Offset(w * 0.62f, h * 0.08f),
                            size = Size(w * 0.08f, h * 0.22f)
                        )
                    }
                }

                PetSpecies.OWL -> {
                    val leftTuft = Path().apply {
                        moveTo(w * 0.24f, h * 0.30f)
                        lineTo(w * 0.18f, h * 0.16f)
                        lineTo(w * 0.36f, h * 0.24f)
                        close()
                    }
                    val rightTuft = Path().apply {
                        moveTo(w * 0.76f, h * 0.30f)
                        lineTo(w * 0.82f, h * 0.16f)
                        lineTo(w * 0.64f, h * 0.24f)
                        close()
                    }
                    drawPath(leftTuft, color = Color(0xFF713F12))
                    drawPath(rightTuft, color = Color(0xFF713F12))
                }

                PetSpecies.PENGUIN -> Unit
            }

            // Feet
            drawOval(
                color = footColor,
                topLeft = Offset(w * 0.28f, h * 0.84f),
                size = Size(w * 0.17f, h * 0.09f)
            )
            drawOval(
                color = footColor,
                topLeft = Offset(w * 0.55f, h * 0.84f),
                size = Size(w * 0.17f, h * 0.09f)
            )

            // Animated Arms / Flippers / Wings
            val wingColor = when (petSpecies) {
                PetSpecies.RABBIT -> Color(0xFFF1F5F9)
                PetSpecies.OWL -> Color(0xFF713F12)
                else -> mainBodyColor
            }
            rotate(degrees = limbAngle, pivot = Offset(w * 0.2f, h * 0.56f)) {
                drawOval(
                    color = wingColor,
                    topLeft = Offset(w * 0.09f, h * 0.49f),
                    size = Size(w * 0.15f, h * 0.26f)
                )
            }
            rotate(degrees = -limbAngle, pivot = Offset(w * 0.8f, h * 0.56f)) {
                drawOval(
                    color = wingColor,
                    topLeft = Offset(w * 0.76f, h * 0.49f),
                    size = Size(w * 0.15f, h * 0.26f)
                )
            }

            // Main Storybook Body
            drawOval(
                color = mainBodyColor,
                topLeft = Offset(w * 0.18f, h * 0.22f),
                size = Size(w * 0.64f, h * 0.67f)
            )
            if (petSpecies == PetSpecies.RABBIT) {
                drawOval(
                    color = Color(0xFFCBD5E1),
                    topLeft = Offset(w * 0.18f, h * 0.22f),
                    size = Size(w * 0.64f, h * 0.67f),
                    style = Stroke(width = 2.5f)
                )
            }

            // Belly / Face Patch
            drawOval(
                color = bellyColor,
                topLeft = Offset(w * 0.25f, h * 0.34f),
                size = Size(w * 0.50f, h * 0.50f)
            )

            // Owl Eye Rings
            if (petSpecies == PetSpecies.OWL) {
                drawCircle(Color(0xFFFEF9C3), radius = w * 0.13f, center = Offset(w * 0.36f, h * 0.44f))
                drawCircle(Color(0xFFFEF9C3), radius = w * 0.13f, center = Offset(w * 0.64f, h * 0.44f))
            }

            // Gentle Rosy Cheeks
            drawOval(
                color = Color(0xB3FDA4AF),
                topLeft = Offset(w * 0.24f, h * 0.50f),
                size = Size(w * 0.10f, h * 0.055f)
            )
            drawOval(
                color = Color(0xB3FDA4AF),
                topLeft = Offset(w * 0.66f, h * 0.50f),
                size = Size(w * 0.10f, h * 0.055f)
            )

            // Blinking Eyes
            val eyeH = (h * 0.12f * eyeScaleY).coerceAtLeast(2f)
            val eyeTop = h * 0.44f - eyeH / 2f
            drawOval(
                color = Color(0xFF0F172A),
                topLeft = Offset(w * 0.31f, eyeTop),
                size = Size(w * 0.11f, eyeH)
            )
            drawOval(
                color = Color(0xFF0F172A),
                topLeft = Offset(w * 0.58f, eyeTop),
                size = Size(w * 0.11f, eyeH)
            )
            if (eyeScaleY > 0.45f) {
                drawCircle(Color.White, radius = w * 0.022f, center = Offset(w * 0.35f, h * 0.42f))
                drawCircle(Color.White, radius = w * 0.022f, center = Offset(w * 0.62f, h * 0.42f))
            }

            // Nose / Beak
            val noseColor = when (petSpecies) {
                PetSpecies.PENGUIN, PetSpecies.OWL -> Color(0xFFF97316)
                PetSpecies.FOX -> Color(0xFF0F172A)
                PetSpecies.RABBIT, PetSpecies.CAT -> Color(0xFFF43F5E)
            }
            drawOval(
                color = noseColor,
                topLeft = Offset(w * 0.45f, h * 0.48f),
                size = Size(w * 0.10f, h * 0.06f)
            )

            // Warm Red Scarf (Clean Storybook Collar)
            drawOval(
                color = Color(0xFFEF4444),
                topLeft = Offset(w * 0.30f, h * 0.60f),
                size = Size(w * 0.40f, h * 0.055f)
            )
            if (petLevel >= 2) {
                drawCircle(
                    color = Color(0xFFFBBF24),
                    radius = w * 0.042f,
                    center = Offset(w * 0.50f, h * 0.64f)
                )
            }
        }

        if (hat != PetHat.SNOW) {
            Text(
                text = hat.icon,
                fontSize = (size.value * 0.25f).sp,
                modifier = Modifier.offset(y = (-2).dp)
            )
        }
    }
}
