package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.VolumeOff
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.FlashcardOption
import com.example.ui.theme.InkPrimary
import com.example.ui.theme.InkSecondary
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SoftOutline
import com.example.ui.theme.StarGold
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenBg
import com.example.ui.theme.SuccessGreenDark
import com.example.ui.theme.SunnyOrange
import com.example.ui.theme.SunnyOrangeContainer
import com.example.ui.theme.TealLightContainer
import com.example.ui.theme.TealPrimary
import com.example.ui.theme.ThemeMemoryBg
import com.example.ui.theme.ThemePositionBg
import com.example.ui.theme.ThemeStoryBg
import com.example.ui.theme.TryAgainCoral
import com.example.ui.theme.TryAgainCoralBg
import com.example.ui.theme.TryAgainCoralDark
import com.example.ui.theme.WarmCream
import kotlin.math.cos
import kotlin.math.sin

/**
 * Warm storybook painted background with gentle floating pastel bubbles.
 */
@Composable
fun StorybookBackground(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(WarmCream)
            .drawBehind {
                drawCircle(
                    color = TealLightContainer.copy(alpha = 0.55f),
                    radius = size.minDimension * 0.42f,
                    center = Offset(size.width * 0.92f, size.height * 0.08f)
                )
                drawCircle(
                    color = SunnyOrangeContainer.copy(alpha = 0.55f),
                    radius = size.minDimension * 0.36f,
                    center = Offset(size.width * 0.05f, size.height * 0.25f)
                )
                drawCircle(
                    color = ThemeStoryBg.copy(alpha = 0.45f),
                    radius = size.minDimension * 0.30f,
                    center = Offset(size.width * 0.90f, size.height * 0.88f)
                )
                drawCircle(
                    color = ThemePositionBg.copy(alpha = 0.48f),
                    radius = size.minDimension * 0.28f,
                    center = Offset(size.width * 0.12f, size.height * 0.92f)
                )
            }
    ) {
        content()
    }
}

/**
 * Tactile chunky button with bottom 3D lip shadow — joyful press animation for children.
 */
@Composable
fun ChunkyButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    containerColor: Color = TealPrimary,
    lipColor: Color = com.example.ui.theme.TealPrimaryDark,
    contentColor: Color = PureWhite,
    icon: ImageVector? = null,
    enabled: Boolean = true,
    height: Dp = 56.dp,
    cornerRadius: Dp = 20.dp,
    testTag: String? = null
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val pressOffset by animateDpAsState(
        targetValue = if (isPressed && enabled) 4.dp else 0.dp,
        animationSpec = spring(stiffness = 700f),
        label = "chunky_press"
    )
    val effectiveBg = if (enabled) containerColor else SoftOutline
    val effectiveLip = if (enabled) lipColor else SoftOutline.copy(alpha = 0.7f)
    val effectiveText = if (enabled) contentColor else InkSecondary

    Box(
        modifier = modifier
            .height(height + 4.dp)
            .then(if (testTag != null) Modifier.testTag(testTag) else Modifier)
            .clip(RoundedCornerShape(cornerRadius))
            .background(effectiveLip)
            .clickable(
                enabled = enabled,
                interactionSource = interactionSource,
                indication = ripple(color = PureWhite.copy(alpha = 0.25f)),
                onClick = onClick
            )
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(height)
                .offset(y = pressOffset)
                .clip(RoundedCornerShape(cornerRadius))
                .background(effectiveBg)
                .padding(horizontal = 20.dp),
            contentAlignment = Alignment.Center
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                if (icon != null) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = effectiveText,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                }
                Text(
                    text = text,
                    style = MaterialTheme.typography.labelLarge.copy(fontSize = 17.sp),
                    color = effectiveText,
                    maxLines = 1
                )
            }
        }
    }
}

/**
 * Compact audio speed & mute bar reused on Home and Play screens.
 */
@Composable
fun AudioControlBar(
    speechRate: Float,
    isMuted: Boolean,
    onSelectRate: (Float) -> Unit,
    onToggleMute: () -> Unit,
    modifier: Modifier = Modifier
) {
    val rates = listOf(0.8f to "0.8x", 1.0f to "1.0x", 1.2f to "1.2x")
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = PureWhite,
        border = BorderStroke(1.5.dp, SoftOutline)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "Kecepatan:",
                    style = MaterialTheme.typography.labelMedium,
                    color = InkSecondary
                )
                rates.forEach { (rate, label) ->
                    val selected = !isMuted && kotlin.math.abs(speechRate - rate) < 0.05f
                    val bg by animateColorAsState(
                        if (selected) SunnyOrange else WarmCream,
                        label = "rate_bg"
                    )
                    val fg by animateColorAsState(
                        if (selected) PureWhite else InkPrimary,
                        label = "rate_fg"
                    )
                    Surface(
                        modifier = Modifier
                            .height(48.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .testTag("speed_chip_$label")
                            .clickable { onSelectRate(rate) },
                        shape = RoundedCornerShape(14.dp),
                        color = bg,
                        border = BorderStroke(
                            width = 1.dp,
                            color = if (selected) SunnyOrange else SoftOutline
                        )
                    ) {
                        Box(
                            modifier = Modifier.padding(horizontal = 12.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = label,
                                style = MaterialTheme.typography.labelMedium,
                                color = fg
                            )
                        }
                    }
                }
            }

            Surface(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .testTag("mute_toggle_button")
                    .clickable { onToggleMute() },
                shape = CircleShape,
                color = if (isMuted) TryAgainCoralBg else TealLightContainer
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = if (isMuted) Icons.Rounded.VolumeOff else Icons.Rounded.VolumeUp,
                        contentDescription = if (isMuted) "Aktifkan suara" else "Bisukan suara",
                        tint = if (isMuted) TryAgainCoral else TealPrimary,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }
    }
}

/**
 * Animated sound equalizer bars shown while TTS reads aloud.
 */
@Composable
fun AnimatedSoundWaves(
    isSpeaking: Boolean,
    color: Color = SunnyOrange,
    modifier: Modifier = Modifier
) {
    val transition = rememberInfiniteTransition(label = "waves")
    val phase by transition.animateFloat(
        initialValue = 0f,
        targetValue = (2 * Math.PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 900, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "wave_phase"
    )
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(5.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        for (i in 0..4) {
            val heightDp = if (isSpeaking) {
                val wave = (sin(phase + i * 0.9f) + 1f) / 2f
                (10f + wave * 20f).dp
            } else {
                when (i) {
                    0, 4 -> 10.dp
                    1, 3 -> 16.dp
                    else -> 22.dp
                }
            }
            Box(
                modifier = Modifier
                    .width(6.dp)
                    .height(heightDp)
                    .clip(RoundedCornerShape(50))
                    .background(if (isSpeaking) color else color.copy(alpha = 0.4f))
            )
        }
    }
}

enum class OptionVisualState {
    DEFAULT,
    CORRECT,
    WRONG_DISABLED,
    REVEALED_CORRECT
}

@Composable
fun AnswerOptionCard(
    option: FlashcardOption,
    state: OptionVisualState,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    index: Int = 0
) {
    val bgColor by animateColorAsState(
        when (state) {
            OptionVisualState.DEFAULT -> PureWhite
            OptionVisualState.CORRECT, OptionVisualState.REVEALED_CORRECT -> SuccessGreenBg
            OptionVisualState.WRONG_DISABLED -> TryAgainCoralBg.copy(alpha = 0.65f)
        },
        label = "opt_bg"
    )
    val borderColor by animateColorAsState(
        when (state) {
            OptionVisualState.DEFAULT -> SoftOutline
            OptionVisualState.CORRECT, OptionVisualState.REVEALED_CORRECT -> SuccessGreen
            OptionVisualState.WRONG_DISABLED -> TryAgainCoral
        },
        label = "opt_border"
    )
    val lipColor by animateColorAsState(
        when (state) {
            OptionVisualState.DEFAULT -> Color(0xFFDAD0C2)
            OptionVisualState.CORRECT, OptionVisualState.REVEALED_CORRECT -> SuccessGreenDark
            OptionVisualState.WRONG_DISABLED -> TryAgainCoralDark.copy(alpha = 0.6f)
        },
        label = "opt_lip"
    )
    val isClickable = state == OptionVisualState.DEFAULT

    Box(
        modifier = modifier
            .fillMaxWidth()
            .testTag("option_card_$index")
            .clip(RoundedCornerShape(22.dp))
            .background(lipColor)
            .padding(bottom = 4.dp)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(22.dp))
                .clickable(enabled = isClickable, onClick = onClick),
            shape = RoundedCornerShape(22.dp),
            color = bgColor,
            border = BorderStroke(2.dp, borderColor)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Box(contentAlignment = Alignment.TopEnd) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .clip(CircleShape)
                            .background(
                                when (state) {
                                    OptionVisualState.CORRECT, OptionVisualState.REVEALED_CORRECT ->
                                        PureWhite.copy(alpha = 0.9f)
                                    OptionVisualState.WRONG_DISABLED ->
                                        PureWhite.copy(alpha = 0.65f)
                                    else -> ThemeMemoryBg.copy(alpha = 0.55f)
                                }
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = option.emoji,
                            fontSize = 30.sp
                        )
                    }
                    when (state) {
                        OptionVisualState.CORRECT, OptionVisualState.REVEALED_CORRECT -> {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = "Benar",
                                tint = SuccessGreen,
                                modifier = Modifier
                                    .offset(x = 8.dp, y = (-4).dp)
                                    .size(22.dp)
                                    .background(PureWhite, CircleShape)
                            )
                        }
                        OptionVisualState.WRONG_DISABLED -> {
                            Icon(
                                imageVector = Icons.Rounded.Close,
                                contentDescription = "Belum tepat",
                                tint = TryAgainCoral,
                                modifier = Modifier
                                    .offset(x = 8.dp, y = (-4).dp)
                                    .size(22.dp)
                                    .background(PureWhite, CircleShape)
                            )
                        }
                        OptionVisualState.DEFAULT -> Unit
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = option.label,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 15.sp
                    ),
                    color = when (state) {
                        OptionVisualState.WRONG_DISABLED -> TryAgainCoralDark.copy(alpha = 0.85f)
                        OptionVisualState.CORRECT, OptionVisualState.REVEALED_CORRECT -> SuccessGreenDark
                        else -> InkPrimary
                    },
                    textAlign = TextAlign.Center,
                    maxLines = 2
                )
            }
        }
    }
}

/**
 * Lightweight celebratory confetti overlay drawn cleanly in Canvas.
 */
@Composable
fun ConfettiOverlay(
    modifier: Modifier = Modifier
) {
    val infinite = rememberInfiniteTransition(label = "confetti")
    val progress by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 3600, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "confetti_fall"
    )

    val colors = remember {
        listOf(
            StarGold,
            SunnyOrange,
            TealPrimary,
            Color(0xFFEC4899),
            Color(0xFF3B82F6),
            Color(0xFF10B981)
        )
    }

    val particles = remember {
        List(28) { idx ->
            Triple(
                (idx * 37 % 100) / 100f, // x fraction
                (idx * 53 % 100) / 100f, // initial y offset
                idx % colors.size        // color index
            )
        }
    }

    Canvas(modifier = modifier.fillMaxSize()) {
        particles.forEachIndexed { idx, (xFrac, yStart, colorIdx) ->
            val yFrac = (yStart + progress * 1.15f) % 1.1f
            val drift = sin((progress * 2 * Math.PI + idx).toDouble()).toFloat() * 18f
            val cx = xFrac * size.width + drift
            val cy = yFrac * size.height
            val radius = (6f + (idx % 4) * 2f)
            if (idx % 2 == 0) {
                drawCircle(
                    color = colors[colorIdx].copy(alpha = 0.85f),
                    radius = radius,
                    center = Offset(cx, cy)
                )
            } else {
                val angle = progress * 360f + idx * 30f
                val dx = cos(Math.toRadians(angle.toDouble())).toFloat() * radius
                val dy = sin(Math.toRadians(angle.toDouble())).toFloat() * radius
                drawLine(
                    color = colors[colorIdx].copy(alpha = 0.85f),
                    start = Offset(cx - dx, cy - dy),
                    end = Offset(cx + dx, cy + dy),
                    strokeWidth = 6f
                )
            }
        }
    }
}
