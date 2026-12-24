package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.ThemeStats
import com.example.ui.ListeningUiState
import com.example.ui.components.ChunkyButton
import com.example.ui.components.ConfettiOverlay
import com.example.ui.theme.InkPrimary
import com.example.ui.theme.InkSecondary
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SoftOutline
import com.example.ui.theme.StarGold
import com.example.ui.theme.StarInactive
import com.example.ui.theme.SunnyOrange
import com.example.ui.theme.SunnyOrangeDark
import com.example.ui.theme.TealLightContainer
import com.example.ui.theme.TealPrimary
import com.example.ui.theme.TealPrimaryDark
import com.example.ui.theme.TryAgainCoral
import com.example.ui.theme.TryAgainCoralDark

@Composable
fun SummaryScreen(
    uiState: ListeningUiState,
    onRetryWrong: () -> Unit,
    onPlayAgain: () -> Unit,
    onGoHome: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onGoHome() }

    val stars = uiState.earnedStars
    val praiseTitle = when (stars) {
        3 -> "Luar Biasa!"
        2 -> "Bagus Sekali!"
        else -> "Hebat Sudah Mencoba!"
    }
    val praiseSubtitle = when (stars) {
        3 -> "Fokus mendengarmu sangat hebat hari ini!"
        2 -> "Terus berlatih ya, kamu semakin pintar mendengar!"
        else -> "Ayo coba ulangi soal yang belum tepat agar makin jago!"
    }

    Box(modifier = modifier.fillMaxSize()) {
        if (uiState.showCelebration) {
            ConfettiOverlay(modifier = Modifier.fillMaxSize())
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 18.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 680.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Celebration Art
                Image(
                    painter = painterResource(R.drawable.img_celebration_stars),
                    contentDescription = "Perayaan bintang",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(168.dp)
                        .clip(RoundedCornerShape(32.dp))
                )

                // Star Row
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    for (i in 1..3) {
                        Icon(
                            imageVector = Icons.Rounded.Star,
                            contentDescription = null,
                            tint = if (i <= stars) StarGold else StarInactive,
                            modifier = Modifier.size(if (i == 2) 52.dp else 42.dp)
                        )
                    }
                }

                Text(
                    text = praiseTitle,
                    style = MaterialTheme.typography.displayMedium,
                    color = InkPrimary,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = praiseSubtitle,
                    style = MaterialTheme.typography.bodyLarge,
                    color = InkSecondary,
                    textAlign = TextAlign.Center
                )

                // Score Summary Card
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    color = PureWhite,
                    border = BorderStroke(2.dp, SoftOutline)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 20.dp, horizontal = 16.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        ScoreMetric(
                            label = "Benar",
                            value = "${uiState.totalCorrect} / ${uiState.cardResults.size}",
                            color = TealPrimary
                        )
                        Box(
                            modifier = Modifier
                                .size(width = 1.5.dp, height = 46.dp)
                                .background(SoftOutline)
                        )
                        ScoreMetric(
                            label = "Akurasi",
                            value = "${uiState.accuracyPercent}%",
                            color = SunnyOrange
                        )
                        Box(
                            modifier = Modifier
                                .size(width = 1.5.dp, height = 46.dp)
                                .background(SoftOutline)
                        )
                        ScoreMetric(
                            label = "Perlu Ulang",
                            value = "${uiState.wrongCards.size}",
                            color = if (uiState.wrongCards.isNotEmpty()) TryAgainCoral else TealPrimary
                        )
                    }
                }

                // Per-Theme Accuracy Breakdown
                if (uiState.themeStats.isNotEmpty()) {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(24.dp),
                        color = PureWhite,
                        border = BorderStroke(1.5.dp, SoftOutline)
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Text(
                                text = "Akurasi per Tema",
                                style = MaterialTheme.typography.titleLarge,
                                color = InkPrimary
                            )
                            uiState.themeStats.forEach { stat ->
                                ThemeAccuracyRow(stat = stat)
                            }
                        }
                    }
                }

                // Action Buttons
                if (uiState.wrongCards.isNotEmpty()) {
                    ChunkyButton(
                        text = "Ulangi Soal yang Salah (${uiState.wrongCards.size})",
                        onClick = onRetryWrong,
                        icon = Icons.Rounded.Replay,
                        containerColor = TryAgainCoral,
                        lipColor = TryAgainCoralDark,
                        testTag = "retry_wrong_button",
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                ChunkyButton(
                    text = "Main Lagi",
                    onClick = onPlayAgain,
                    icon = Icons.Rounded.PlayArrow,
                    containerColor = SunnyOrange,
                    lipColor = SunnyOrangeDark,
                    testTag = "play_again_button",
                    modifier = Modifier.fillMaxWidth()
                )

                ChunkyButton(
                    text = "Kembali ke Beranda",
                    onClick = onGoHome,
                    icon = Icons.Rounded.Home,
                    containerColor = TealLightContainer,
                    lipColor = TealPrimary.copy(alpha = 0.35f),
                    contentColor = TealPrimaryDark,
                    testTag = "summary_home_button",
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun ScoreMetric(
    label: String,
    value: String,
    color: androidx.compose.ui.graphics.Color
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            style = MaterialTheme.typography.headlineMedium.copy(
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp
            ),
            color = color
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = InkSecondary
        )
    }
}

@Composable
private fun ThemeAccuracyRow(stat: ThemeStats) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "${stat.theme.emoji} ${stat.theme.label}",
                style = MaterialTheme.typography.titleSmall,
                color = InkPrimary
            )
            Text(
                text = "${stat.correctEventually}/${stat.total} (${stat.accuracyPercent}%)",
                style = MaterialTheme.typography.labelMedium,
                color = stat.theme.darkAccentColor
            )
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(12.dp)
                .clip(RoundedCornerShape(50))
                .background(stat.theme.containerColor)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth((stat.accuracyPercent / 100f).coerceIn(0f, 1f))
                    .height(12.dp)
                    .clip(RoundedCornerShape(50))
                    .background(stat.theme.accentColor)
            )
        }
    }
}
