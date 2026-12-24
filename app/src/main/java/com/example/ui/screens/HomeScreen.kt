package com.example.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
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
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Hearing
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.DifficultyLevel
import com.example.data.SessionLength
import com.example.data.ThemeSelection
import com.example.ui.ListeningUiState
import com.example.ui.components.AudioControlBar
import com.example.ui.components.ChunkyButton
import com.example.ui.theme.InkPrimary
import com.example.ui.theme.InkSecondary
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SoftOutline
import com.example.ui.theme.SunnyOrange
import com.example.ui.theme.SunnyOrangeContainer
import com.example.ui.theme.SunnyOrangeDark
import com.example.ui.theme.TealLightContainer
import com.example.ui.theme.TealPrimary
import com.example.ui.theme.TealPrimaryDark

@Composable
fun HomeScreen(
    uiState: ListeningUiState,
    onSelectTheme: (ThemeSelection) -> Unit,
    onSelectLevel: (DifficultyLevel) -> Unit,
    onSelectSessionLength: (SessionLength) -> Unit,
    onToggleListenFirst: () -> Unit,
    onSelectSpeechRate: (Float) -> Unit,
    onToggleMute: () -> Unit,
    onStartSession: () -> Unit,
    onOpenParentPanel: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(horizontal = 18.dp, vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier.widthIn(max = 720.dp).fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Top Brand Bar + Parent Panel Gate
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = TealPrimary,
                        modifier = Modifier.size(44.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Rounded.Hearing,
                                contentDescription = null,
                                tint = PureWhite,
                                modifier = Modifier.size(26.dp)
                            )
                        }
                    }
                    Column {
                        Text(
                            text = stringResource(R.string.app_name),
                            style = MaterialTheme.typography.titleLarge,
                            color = InkPrimary
                        )
                        Text(
                            text = "${uiState.allQuestions.size} kartu siap dimainkan",
                            style = MaterialTheme.typography.bodySmall,
                            color = InkSecondary
                        )
                    }
                }

                Surface(
                    modifier = Modifier
                        .height(48.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .testTag("parent_panel_button")
                        .clickable { onOpenParentPanel() },
                    shape = RoundedCornerShape(16.dp),
                    color = PureWhite,
                    border = BorderStroke(1.5.dp, SoftOutline)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Lock,
                            contentDescription = "Panel Orang Tua",
                            tint = InkSecondary,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = "Orang Tua",
                            style = MaterialTheme.typography.labelMedium,
                            color = InkPrimary
                        )
                    }
                }
            }

            // Hero Banner Card
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(26.dp),
                color = TealLightContainer,
                border = BorderStroke(2.dp, PureWhite),
                shadowElevation = 4.dp
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(16f / 9f)
                ) {
                    Image(
                        painter = painterResource(R.drawable.img_hero_listening),
                        contentDescription = "Ilustrasi Listening Flashcard",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .align(Alignment.BottomCenter)
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        Color.Transparent,
                                        Color(0xCC0E4D44)
                                    )
                                )
                            )
                            .padding(horizontal = 18.dp, vertical = 14.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.tagline),
                            style = MaterialTheme.typography.headlineSmall.copy(
                                fontSize = 18.sp
                            ),
                            color = PureWhite
                        )
                    }
                }
            }

            // Theme Picker Section
            SectionLabel(text = "Pilih Tema Seru")

            val mixCount = uiState.allQuestions.size
            ThemeCardWide(
                selection = ThemeSelection.CAMPUR,
                count = mixCount,
                isSelected = uiState.selectedTheme == ThemeSelection.CAMPUR,
                onClick = { onSelectTheme(ThemeSelection.CAMPUR) }
            )

            val specificThemes = listOf(
                ThemeSelection.POSISI,
                ThemeSelection.MEMORY,
                ThemeSelection.CERITA,
                ThemeSelection.LOGIKA
            )
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                specificThemes.chunked(2).forEach { rowItems ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        rowItems.forEach { selection ->
                            val count = uiState.allQuestions.count { it.theme == selection.theme }
                            ThemeCardCompact(
                                selection = selection,
                                count = count,
                                isSelected = uiState.selectedTheme == selection,
                                onClick = { onSelectTheme(selection) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }

            // Level & Session Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    SectionLabel(text = "Level")
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        DifficultyLevel.entries.forEach { level ->
                            PillChoice(
                                label = "${level.emoji} ${level.label}",
                                selected = uiState.selectedLevel == level,
                                activeColor = TealPrimary,
                                onClick = { onSelectLevel(level) },
                                testTag = "level_chip_${level.id}",
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }

                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    SectionLabel(text = "Jumlah Kartu")
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        SessionLength.entries.forEach { length ->
                            PillChoice(
                                label = length.label,
                                selected = uiState.selectedSessionLength == length,
                                activeColor = SunnyOrange,
                                onClick = { onSelectSessionLength(length) },
                                testTag = "session_chip_${length.count}",
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }

            // Listen-First Mode Switch
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .testTag("listen_first_toggle")
                    .clickable { onToggleListenFirst() },
                shape = RoundedCornerShape(20.dp),
                color = if (uiState.listenFirstMode) SunnyOrangeContainer.copy(alpha = 0.7f) else PureWhite,
                border = BorderStroke(
                    width = 1.5.dp,
                    color = if (uiState.listenFirstMode) SunnyOrange else SoftOutline
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        modifier = Modifier.weight(1f),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(PureWhite),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = "🎧", fontSize = 22.sp)
                        }
                        Column {
                            Text(
                                text = "Mode Dengarkan Dulu",
                                style = MaterialTheme.typography.titleMedium,
                                color = InkPrimary
                            )
                            Text(
                                text = "Sembunyikan teks soal agar anak fokus mendengar",
                                style = MaterialTheme.typography.bodySmall,
                                color = InkSecondary
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Switch(
                        checked = uiState.listenFirstMode,
                        onCheckedChange = { onToggleListenFirst() },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = PureWhite,
                            checkedTrackColor = SunnyOrange,
                            uncheckedThumbColor = PureWhite,
                            uncheckedTrackColor = SoftOutline
                        )
                    )
                }
            }

            // Audio Speed & Mute Controls
            AudioControlBar(
                speechRate = uiState.speechRate,
                isMuted = uiState.isMuted,
                onSelectRate = onSelectSpeechRate,
                onToggleMute = onToggleMute
            )

            // Big Play CTA Button
            ChunkyButton(
                text = "Mulai Bermain!",
                onClick = onStartSession,
                icon = Icons.Rounded.PlayArrow,
                containerColor = SunnyOrange,
                lipColor = SunnyOrangeDark,
                height = 62.dp,
                cornerRadius = 22.dp,
                enabled = uiState.allQuestions.isNotEmpty(),
                testTag = "start_game_button",
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun SectionLabel(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleLarge.copy(fontSize = 18.sp),
        color = InkPrimary
    )
}

@Composable
private fun ThemeCardWide(
    selection: ThemeSelection,
    count: Int,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val bg by animateColorAsState(
        if (isSelected) selection.containerColor else PureWhite,
        label = "wide_theme_bg"
    )
    val border by animateColorAsState(
        if (isSelected) selection.accentColor else SoftOutline,
        label = "wide_theme_border"
    )
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("theme_card_${selection.id}")
            .clip(RoundedCornerShape(22.dp))
            .background(if (isSelected) selection.darkAccentColor else Color(0xFFDAD0C2))
            .padding(bottom = 4.dp)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(22.dp))
                .clickable(onClick = onClick),
            shape = RoundedCornerShape(22.dp),
            color = bg,
            border = BorderStroke(2.dp, border)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(PureWhite),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = selection.emoji, fontSize = 26.sp)
                    }
                    Column {
                        Text(
                            text = selection.label,
                            style = MaterialTheme.typography.titleLarge.copy(fontSize = 18.sp),
                            color = selection.darkAccentColor
                        )
                        Text(
                            text = "${selection.subtitle} ($count soal)",
                            style = MaterialTheme.typography.bodySmall,
                            color = InkSecondary
                        )
                    }
                }
                if (isSelected) {
                    Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = "Terpilih",
                        tint = selection.accentColor,
                        modifier = Modifier.size(26.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun ThemeCardCompact(
    selection: ThemeSelection,
    count: Int,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val bg by animateColorAsState(
        if (isSelected) selection.containerColor else PureWhite,
        label = "compact_theme_bg"
    )
    val border by animateColorAsState(
        if (isSelected) selection.accentColor else SoftOutline,
        label = "compact_theme_border"
    )
    Box(
        modifier = modifier
            .testTag("theme_card_${selection.id}")
            .clip(RoundedCornerShape(22.dp))
            .background(if (isSelected) selection.darkAccentColor else Color(0xFFDAD0C2))
            .padding(bottom = 4.dp)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(22.dp))
                .clickable(onClick = onClick),
            shape = RoundedCornerShape(22.dp),
            color = bg,
            border = BorderStroke(2.dp, border)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(if (isSelected) PureWhite else selection.containerColor),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = selection.emoji, fontSize = 22.sp)
                    }
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = PureWhite.copy(alpha = 0.85f)
                    ) {
                        Text(
                            text = "$count",
                            style = MaterialTheme.typography.labelMedium,
                            color = selection.darkAccentColor,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }
                Text(
                    text = selection.label,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 15.sp
                    ),
                    color = InkPrimary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun PillChoice(
    label: String,
    selected: Boolean,
    activeColor: Color,
    onClick: () -> Unit,
    testTag: String,
    modifier: Modifier = Modifier
) {
    val bg by animateColorAsState(if (selected) activeColor else PureWhite, label = "pill_bg")
    val fg by animateColorAsState(if (selected) PureWhite else InkPrimary, label = "pill_fg")
    val lip = if (selected) {
        if (activeColor == TealPrimary) TealPrimaryDark else SunnyOrangeDark
    } else {
        Color(0xFFDAD0C2)
    }
    Box(
        modifier = modifier
            .testTag(testTag)
            .clip(RoundedCornerShape(16.dp))
            .background(lip)
            .padding(bottom = 3.dp)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .clip(RoundedCornerShape(16.dp))
                .clickable(onClick = onClick),
            shape = RoundedCornerShape(16.dp),
            color = bg,
            border = BorderStroke(1.5.dp, if (selected) activeColor else SoftOutline)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.padding(horizontal = 6.dp)
            ) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelMedium.copy(fontSize = 13.sp),
                    color = fg,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
