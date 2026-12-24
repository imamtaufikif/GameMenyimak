package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material.icons.rounded.VolumeOff
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.FeedbackStatus
import com.example.data.FlashcardQuestion
import com.example.ui.ListeningUiState
import com.example.ui.components.AnimatedSoundWaves
import com.example.ui.components.AnswerOptionCard
import com.example.ui.components.AudioControlBar
import com.example.ui.components.ChunkyButton
import com.example.ui.components.OptionVisualState
import com.example.ui.theme.InkPrimary
import com.example.ui.theme.InkSecondary
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SoftOutline
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenBg
import com.example.ui.theme.SuccessGreenDark
import com.example.ui.theme.SunnyOrange
import com.example.ui.theme.SunnyOrangeContainer
import com.example.ui.theme.SunnyOrangeDark
import com.example.ui.theme.TealLightContainer
import com.example.ui.theme.TealPrimary
import com.example.ui.theme.TealPrimaryDark
import com.example.ui.theme.TryAgainCoral
import com.example.ui.theme.TryAgainCoralBg
import com.example.ui.theme.TryAgainCoralDark
import com.example.ui.theme.WarmCreamSubtle

@Composable
fun PlayScreen(
    uiState: ListeningUiState,
    onBackHome: () -> Unit,
    onReplayAudio: () -> Unit,
    onTogglePeekText: () -> Unit,
    onSelectOption: (Int) -> Unit,
    onRetryAfterWrong: () -> Unit,
    onNextCard: () -> Unit,
    onSelectSpeechRate: (Float) -> Unit,
    onToggleMute: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBackHome() }

    val card = uiState.currentCard
    if (card == null) {
        onBackHome()
        return
    }

    val progressFraction by animateFloatAsState(
        targetValue = (uiState.currentCardIndex + 1).toFloat() / uiState.sessionCards.size.coerceAtLeast(1),
        animationSpec = tween(350),
        label = "quiz_progress"
    )
    val isLastCard = uiState.currentCardIndex == uiState.sessionCards.lastIndex

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 760.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Top Progress Bar & Navigation
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = PureWhite,
                    border = BorderStroke(1.5.dp, SoftOutline)
                ) {
                    IconButton(
                        onClick = onBackHome,
                        modifier = Modifier.testTag("play_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Kembali ke beranda",
                            tint = InkPrimary
                        )
                    }
                }

                Column(modifier = Modifier.weight(1f)) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(14.dp)
                            .clip(RoundedCornerShape(50))
                            .background(SoftOutline)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(progressFraction.coerceIn(0f, 1f))
                                .height(14.dp)
                                .clip(RoundedCornerShape(50))
                                .background(card.theme.accentColor)
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = if (uiState.isRetrySession) "Ulangi Soal" else card.theme.label,
                            style = MaterialTheme.typography.labelMedium,
                            color = card.theme.darkAccentColor
                        )
                        Text(
                            text = "Kartu ${uiState.currentCardIndex + 1} / ${uiState.sessionCards.size}",
                            style = MaterialTheme.typography.labelMedium,
                            color = InkSecondary
                        )
                    }
                }

                Surface(
                    shape = CircleShape,
                    color = if (uiState.isMuted) TryAgainCoralBg else TealLightContainer
                ) {
                    IconButton(
                        onClick = onToggleMute,
                        modifier = Modifier.testTag("play_mute_button")
                    ) {
                        Icon(
                            imageVector = if (uiState.isMuted) Icons.Rounded.VolumeOff else Icons.Rounded.VolumeUp,
                            contentDescription = if (uiState.isMuted) "Nyalakan suara" else "Bisukan suara",
                            tint = if (uiState.isMuted) TryAgainCoral else TealPrimary
                        )
                    }
                }
            }

            // TTS Fallback Banner if unavailable
            AnimatedVisibility(visible = !uiState.isTtsAvailable) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = SunnyOrangeContainer,
                    border = BorderStroke(1.dp, SunnyOrange.copy(alpha = 0.4f))
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Info,
                            contentDescription = null,
                            tint = SunnyOrangeDark
                        )
                        Text(
                            text = stringResource(R.string.tts_fallback_notice),
                            style = MaterialTheme.typography.bodySmall,
                            color = SunnyOrangeDark
                        )
                    }
                }
            }

            // Scrollable Main Play Content
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Smooth animated card transition
                AnimatedContent(
                    targetState = card,
                    transitionSpec = {
                        (slideInHorizontally(tween(300)) { it / 2 } + fadeIn(tween(260))) togetherWith
                            (slideOutHorizontally(tween(260)) { -it / 2 } + fadeOut(tween(200)))
                    },
                    label = "flashcard_transition"
                ) { currentCard ->
                    FlashcardPromptCard(
                        card = currentCard,
                        showQuestionText = uiState.isTextPeeked || !uiState.isTtsAvailable,
                        isSpeaking = uiState.isSpeaking,
                        showHint = uiState.attemptsOnCurrentCard >= 1 &&
                            uiState.feedbackStatus == FeedbackStatus.TRY_AGAIN &&
                            currentCard.hint.isNotBlank(),
                        onReplayAudio = onReplayAudio,
                        onTogglePeekText = onTogglePeekText,
                        listenFirstEnabled = uiState.listenFirstMode && uiState.isTtsAvailable
                    )
                }

                // Answer Options Grid (responsive 2 columns)
                Text(
                    text = "Pilih jawaban yang tepat:",
                    style = MaterialTheme.typography.titleMedium,
                    color = InkSecondary,
                    modifier = Modifier.padding(start = 4.dp)
                )

                val options = card.options
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    options.chunked(2).forEachIndexed { rowIndex, rowOpts ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            rowOpts.forEachIndexed { colIndex, option ->
                                val optIndex = rowIndex * 2 + colIndex
                                val visualState = when {
                                    uiState.feedbackStatus == FeedbackStatus.CORRECT && optIndex == card.correctIndex ->
                                        OptionVisualState.CORRECT
                                    uiState.feedbackStatus == FeedbackStatus.SHOW_ANSWER && optIndex == card.correctIndex ->
                                        OptionVisualState.REVEALED_CORRECT
                                    uiState.disabledOptionIndices.contains(optIndex) ->
                                        OptionVisualState.WRONG_DISABLED
                                    else -> OptionVisualState.DEFAULT
                                }
                                AnswerOptionCard(
                                    option = option,
                                    state = visualState,
                                    onClick = { onSelectOption(optIndex) },
                                    index = optIndex,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            if (rowOpts.size == 1) {
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }

                // Inline Encouraging Feedback Card
                AnimatedVisibility(visible = uiState.feedbackStatus != FeedbackStatus.NONE) {
                    FeedbackBanner(
                        status = uiState.feedbackStatus,
                        correctAnswerText = card.options.getOrNull(card.correctIndex)?.let { "${it.emoji} ${it.label}" } ?: "",
                        isLastCard = isLastCard,
                        onRetry = onRetryAfterWrong,
                        onNext = onNextCard
                    )
                }

                // Audio Speed & Mute Bar
                AudioControlBar(
                    speechRate = uiState.speechRate,
                    isMuted = uiState.isMuted,
                    onSelectRate = onSelectSpeechRate,
                    onToggleMute = onToggleMute
                )

                Spacer(modifier = Modifier.height(6.dp))
            }
        }
    }
}

@Composable
private fun FlashcardPromptCard(
    card: FlashcardQuestion,
    showQuestionText: Boolean,
    isSpeaking: Boolean,
    showHint: Boolean,
    onReplayAudio: () -> Unit,
    onTogglePeekText: () -> Unit,
    listenFirstEnabled: Boolean
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(26.dp))
            .background(card.theme.darkAccentColor.copy(alpha = 0.28f))
            .padding(bottom = 5.dp)
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(26.dp),
            color = PureWhite,
            border = BorderStroke(2.dp, card.theme.accentColor.copy(alpha = 0.45f))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Header chips
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = card.theme.containerColor
                    ) {
                        Text(
                            text = "${card.theme.emoji} ${card.theme.shortLabel}",
                            style = MaterialTheme.typography.labelMedium,
                            color = card.theme.darkAccentColor,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }

                    if (listenFirstEnabled) {
                        Surface(
                            modifier = Modifier
                                .height(48.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .testTag("peek_text_button")
                                .clickable { onTogglePeekText() },
                            shape = RoundedCornerShape(14.dp),
                            color = WarmCreamSubtle,
                            border = BorderStroke(1.dp, SoftOutline)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = if (showQuestionText) Icons.Rounded.VisibilityOff else Icons.Rounded.Visibility,
                                    contentDescription = if (showQuestionText) "Sembunyikan teks" else "Intip teks",
                                    tint = InkSecondary,
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(
                                    text = if (showQuestionText) "Tutup Teks" else "Intip Teks",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = InkPrimary
                                )
                            }
                        }
                    }
                }

                // Mascot / Prompt Visual
                if (!showQuestionText) {
                    Image(
                        painter = painterResource(R.drawable.img_listen_mascot),
                        contentDescription = "Dengarkan baik-baik",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(126.dp)
                            .clip(RoundedCornerShape(24.dp))
                    )
                    Text(
                        text = "Dengarkan baik-baik ya!",
                        style = MaterialTheme.typography.headlineSmall,
                        color = InkPrimary,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "Ketuk tombol Putar Ulang jika ingin mendengar lagi.",
                        style = MaterialTheme.typography.bodySmall,
                        color = InkSecondary,
                        textAlign = TextAlign.Center
                    )
                } else {
                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .clip(CircleShape)
                            .background(card.theme.containerColor),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = card.promptEmoji, fontSize = 36.sp)
                    }
                    Text(
                        text = card.question,
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            lineHeight = 26.sp
                        ),
                        color = InkPrimary,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 6.dp)
                    )
                }

                // Hint pill after first wrong try
                AnimatedVisibility(visible = showHint) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = SunnyOrangeContainer
                    ) {
                        Text(
                            text = "💡 Petunjuk: ${card.hint}",
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                            color = SunnyOrangeDark,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                        )
                    }
                }

                // Animated Sound Waves
                AnimatedSoundWaves(
                    isSpeaking = isSpeaking,
                    color = SunnyOrange,
                    modifier = Modifier.height(30.dp)
                )

                // Big Replay Audio Button
                ChunkyButton(
                    text = if (isSpeaking) "Sedang Membacakan..." else "Putar Ulang Suara",
                    onClick = onReplayAudio,
                    icon = Icons.Rounded.Replay,
                    containerColor = TealPrimary,
                    lipColor = TealPrimaryDark,
                    height = 52.dp,
                    testTag = "replay_audio_button",
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Composable
private fun FeedbackBanner(
    status: FeedbackStatus,
    correctAnswerText: String,
    isLastCard: Boolean,
    onRetry: () -> Unit,
    onNext: () -> Unit
) {
    when (status) {
        FeedbackStatus.CORRECT -> {
            Surface(
                modifier = Modifier.fillMaxWidth().testTag("feedback_correct"),
                shape = RoundedCornerShape(22.dp),
                color = SuccessGreenBg,
                border = BorderStroke(2.dp, SuccessGreen)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text("🎉", fontSize = 28.sp)
                        Column {
                            Text(
                                text = "Hebat Sekali!",
                                style = MaterialTheme.typography.titleLarge,
                                color = SuccessGreenDark
                            )
                            Text(
                                text = "Jawabanmu benar. Pendengaranmu tajam!",
                                style = MaterialTheme.typography.bodyMedium,
                                color = SuccessGreenDark
                            )
                        }
                    }
                    ChunkyButton(
                        text = if (isLastCard) "Lihat Hasil" else "Kartu Berikutnya",
                        onClick = onNext,
                        icon = Icons.AutoMirrored.Rounded.ArrowForward,
                        containerColor = SuccessGreen,
                        lipColor = SuccessGreenDark,
                        testTag = "next_card_button",
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }

        FeedbackStatus.TRY_AGAIN -> {
            Surface(
                modifier = Modifier.fillMaxWidth().testTag("feedback_try_again"),
                shape = RoundedCornerShape(22.dp),
                color = TryAgainCoralBg,
                border = BorderStroke(2.dp, TryAgainCoral)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text("🤗", fontSize = 28.sp)
                        Column {
                            Text(
                                text = "Hampir Tepat!",
                                style = MaterialTheme.typography.titleLarge,
                                color = TryAgainCoralDark
                            )
                            Text(
                                text = "Yuk coba sekali lagi! Kamu bisa dengarkan ulang soalnya dulu.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = TryAgainCoralDark
                            )
                        }
                    }
                    ChunkyButton(
                        text = "Dengar Ulang & Coba Lagi",
                        onClick = onRetry,
                        icon = Icons.Rounded.Replay,
                        containerColor = SunnyOrange,
                        lipColor = SunnyOrangeDark,
                        testTag = "retry_card_button",
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }

        FeedbackStatus.SHOW_ANSWER -> {
            Surface(
                modifier = Modifier.fillMaxWidth().testTag("feedback_show_answer"),
                shape = RoundedCornerShape(22.dp),
                color = SunnyOrangeContainer,
                border = BorderStroke(2.dp, SunnyOrange)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text("🌟", fontSize = 28.sp)
                        Column {
                            Text(
                                text = "Tetap Semangat!",
                                style = MaterialTheme.typography.titleLarge,
                                color = SunnyOrangeDark
                            )
                            Text(
                                text = "Jawaban yang tepat: $correctAnswerText",
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                                color = InkPrimary
                            )
                        }
                    }
                    ChunkyButton(
                        text = if (isLastCard) "Lihat Hasil" else "Lanjut Kartu Berikutnya",
                        onClick = onNext,
                        icon = Icons.AutoMirrored.Rounded.ArrowForward,
                        containerColor = TealPrimary,
                        lipColor = TealPrimaryDark,
                        testTag = "next_card_button",
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }

        FeedbackStatus.NONE -> Unit
    }
}
