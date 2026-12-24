package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Restore
import androidx.compose.material.icons.rounded.Upload
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.R
import com.example.data.DifficultyLevel
import com.example.data.FlashcardOption
import com.example.data.FlashcardQuestion
import com.example.data.QuestionTheme
import com.example.data.ThemeSelection
import com.example.ui.ListeningUiState
import com.example.ui.ParentGateChallenge
import com.example.ui.theme.InkPrimary
import com.example.ui.theme.InkSecondary
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SoftOutline
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenBg
import com.example.ui.theme.SuccessGreenDark
import com.example.ui.theme.SunnyOrange
import com.example.ui.theme.SunnyOrangeContainer
import com.example.ui.theme.TealLightContainer
import com.example.ui.theme.TealPrimary
import com.example.ui.theme.TryAgainCoral
import com.example.ui.theme.TryAgainCoralBg
import com.example.ui.theme.WarmCream

@Composable
fun ParentGateDialog(
    challenge: ParentGateChallenge,
    errorText: String?,
    onDismiss: () -> Unit,
    onVerify: (String) -> Unit
) {
    var input by remember(challenge) { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = PureWhite,
        shape = RoundedCornerShape(26.dp),
        icon = {
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(CircleShape)
                    .background(TealLightContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.Lock,
                    contentDescription = null,
                    tint = TealPrimary
                )
            }
        },
        title = {
            Text(
                text = stringResource(R.string.parent_gate_title),
                style = MaterialTheme.typography.headlineSmall,
                color = InkPrimary
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = stringResource(R.string.parent_gate_subtitle),
                    style = MaterialTheme.typography.bodyMedium,
                    color = InkSecondary
                )
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = SunnyOrangeContainer,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "${challenge.a} + ${challenge.b} = ?",
                        style = MaterialTheme.typography.headlineLarge,
                        color = InkPrimary,
                        modifier = Modifier.padding(vertical = 12.dp, horizontal = 16.dp)
                    )
                }
                OutlinedTextField(
                    value = input,
                    onValueChange = { value ->
                        if (value.all { it.isDigit() } && value.length <= 3) input = value
                    },
                    label = { Text("Jawaban angka") },
                    singleLine = true,
                    isError = errorText != null,
                    supportingText = errorText?.let { err -> { Text(err) } },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("parent_gate_input")
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onVerify(input) },
                colors = ButtonDefaults.buttonColors(containerColor = TealPrimary),
                modifier = Modifier.testTag("parent_gate_confirm")
            ) {
                Text("Masuk")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Batal", color = InkSecondary)
            }
        }
    )
}

@Composable
fun ParentPanelScreen(
    uiState: ListeningUiState,
    onBackHome: () -> Unit,
    onSelectFilterTheme: (ThemeSelection) -> Unit,
    onSaveQuestion: (FlashcardQuestion) -> Unit,
    onDeleteQuestion: (Long) -> Unit,
    onExportJsonClick: () -> Unit,
    onImportJsonClick: () -> Unit,
    onResetDefaults: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBackHome() }

    var editingQuestion by remember { mutableStateOf<FlashcardQuestion?>(null) }
    var showEditorDialog by remember { mutableStateOf(false) }
    var questionToDelete by remember { mutableStateOf<FlashcardQuestion?>(null) }
    var showResetConfirm by remember { mutableStateOf(false) }

    val filteredList = remember(uiState.allQuestions, uiState.parentFilterTheme) {
        val theme = uiState.parentFilterTheme.theme
        if (theme == null) uiState.allQuestions else uiState.allQuestions.filter { it.theme == theme }
    }

    Box(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 820.dp)
                    .fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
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
                                modifier = Modifier.testTag("parent_back_button")
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                    contentDescription = "Kembali",
                                    tint = InkPrimary
                                )
                            }
                        }
                        Column {
                            Text(
                                text = "Panel Orang Tua",
                                style = MaterialTheme.typography.headlineSmall,
                                color = InkPrimary
                            )
                            Text(
                                text = "Kelola ${uiState.allQuestions.size} kartu soal lokal",
                                style = MaterialTheme.typography.bodySmall,
                                color = InkSecondary
                            )
                        }
                    }

                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = TealLightContainer
                    ) {
                        Text(
                            text = "Tersimpan Otomatis",
                            style = MaterialTheme.typography.labelSmall,
                            color = TealPrimary,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }
                }

                // Export / Import / Reset Tools
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = onExportJsonClick,
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.5.dp, TealPrimary),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("export_json_button")
                    ) {
                        Icon(Icons.Rounded.Upload, contentDescription = null, modifier = Modifier.size(18.dp), tint = TealPrimary)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Ekspor", maxLines = 1, color = TealPrimary)
                    }
                    OutlinedButton(
                        onClick = onImportJsonClick,
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.5.dp, SunnyOrange),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("import_json_button")
                    ) {
                        Icon(Icons.Rounded.Download, contentDescription = null, modifier = Modifier.size(18.dp), tint = SunnyOrange)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Impor", maxLines = 1, color = SunnyOrange)
                    }
                    OutlinedButton(
                        onClick = { showResetConfirm = true },
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.5.dp, SoftOutline),
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("reset_bank_button")
                    ) {
                        Icon(Icons.Rounded.Restore, contentDescription = "Reset 28 soal awal", modifier = Modifier.size(18.dp), tint = InkSecondary)
                    }
                }

                // Theme Filter Row
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    ThemeSelection.entries.forEach { selection ->
                        val selected = uiState.parentFilterTheme == selection
                        FilterChip(
                            selected = selected,
                            onClick = { onSelectFilterTheme(selection) },
                            label = {
                                Text(
                                    text = "${selection.emoji} ${selection.label}",
                                    maxLines = 1
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = selection.containerColor,
                                selectedLabelColor = selection.darkAccentColor
                            ),
                            modifier = Modifier.height(48.dp)
                        )
                    }
                }

                // Question List
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (filteredList.isEmpty()) {
                        item {
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 24.dp),
                                shape = RoundedCornerShape(20.dp),
                                color = PureWhite,
                                border = BorderStroke(1.5.dp, SoftOutline)
                            ) {
                                Column(
                                    modifier = Modifier.padding(24.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text("📭", fontSize = 36.sp)
                                    Text(
                                        text = "Belum ada soal pada tema ini",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = InkPrimary
                                    )
                                    Text(
                                        text = "Tekan tombol + Tambah untuk membuat kartu soal baru.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = InkSecondary
                                    )
                                }
                            }
                        }
                    } else {
                        items(filteredList, key = { it.id }) { q ->
                            ParentQuestionCard(
                                question = q,
                                onEdit = {
                                    editingQuestion = q
                                    showEditorDialog = true
                                },
                                onDelete = { questionToDelete = q }
                            )
                        }
                        item { Spacer(modifier = Modifier.height(84.dp)) }
                    }
                }
            }
        }

        // FAB Add Question
        FloatingActionButton(
            onClick = {
                editingQuestion = null
                showEditorDialog = true
            },
            containerColor = TealPrimary,
            contentColor = PureWhite,
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(20.dp)
                .testTag("add_question_fab")
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 18.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(Icons.Rounded.Add, contentDescription = null)
                Text("Tambah Soal", style = MaterialTheme.typography.labelLarge)
            }
        }
    }

    // Add / Edit Question Dialog
    if (showEditorDialog) {
        QuestionEditorDialog(
            initialQuestion = editingQuestion,
            onDismiss = { showEditorDialog = false },
            onSave = { saved ->
                onSaveQuestion(saved)
                showEditorDialog = false
            }
        )
    }

    // Delete Confirmation
    questionToDelete?.let { target ->
        AlertDialog(
            onDismissRequest = { questionToDelete = null },
            containerColor = PureWhite,
            title = { Text("Hapus Kartu Soal?") },
            text = {
                Text(
                    text = target.question,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        onDeleteQuestion(target.id)
                        questionToDelete = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = TryAgainCoral)
                ) {
                    Text("Hapus")
                }
            },
            dismissButton = {
                TextButton(onClick = { questionToDelete = null }) {
                    Text("Batal", color = InkSecondary)
                }
            }
        )
    }

    // Reset Bank Confirmation
    if (showResetConfirm) {
        AlertDialog(
            onDismissRequest = { showResetConfirm = false },
            containerColor = PureWhite,
            title = { Text("Reset Bank Soal?") },
            text = { Text("Semua kartu saat ini akan diganti dengan 28 kartu soal bawaan awal.") },
            confirmButton = {
                Button(
                    onClick = {
                        onResetDefaults()
                        showResetConfirm = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SunnyOrange)
                ) {
                    Text("Reset")
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetConfirm = false }) {
                    Text("Batal", color = InkSecondary)
                }
            }
        )
    }
}

@Composable
private fun ParentQuestionCard(
    question: FlashcardQuestion,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = PureWhite,
        border = BorderStroke(1.5.dp, SoftOutline)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = question.theme.containerColor
                    ) {
                        Text(
                            text = "${question.theme.emoji} ${question.theme.shortLabel}",
                            style = MaterialTheme.typography.labelSmall,
                            color = question.theme.darkAccentColor,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = WarmCream
                    ) {
                        Text(
                            text = question.level.label,
                            style = MaterialTheme.typography.labelSmall,
                            color = InkSecondary,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
                Row {
                    IconButton(onClick = onEdit) {
                        Icon(
                            imageVector = Icons.Rounded.Edit,
                            contentDescription = "Edit soal",
                            tint = TealPrimary,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    IconButton(onClick = onDelete) {
                        Icon(
                            imageVector = Icons.Rounded.Delete,
                            contentDescription = "Hapus soal",
                            tint = TryAgainCoral,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            Text(
                text = "${question.promptEmoji} ${question.question}",
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                color = InkPrimary
            )

            val correctOption = question.options.getOrNull(question.correctIndex)
            if (correctOption != null) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = SuccessGreenBg
                ) {
                    Text(
                        text = "✓ Benar: ${correctOption.emoji} ${correctOption.label}",
                        style = MaterialTheme.typography.labelMedium,
                        color = SuccessGreenDark,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun QuestionEditorDialog(
    initialQuestion: FlashcardQuestion?,
    onDismiss: () -> Unit,
    onSave: (FlashcardQuestion) -> Unit
) {
    val quickEmojis = remember {
        listOf("🎧", "🐱", "🐶", "🍎", "🍌", "🚗", "🏠", "📚", "🌧️", "☀️", "🌙", "🧸", "⚽", "🍦", "⭐", "🔵", "🟢", "🔴", "🟡", "👧", "👦", "🚌", "🛏️", "🪑")
    }

    var selectedTheme by remember { mutableStateOf(initialQuestion?.theme ?: QuestionTheme.POSISI) }
    var selectedLevel by remember { mutableStateOf(initialQuestion?.level ?: DifficultyLevel.MUDAH) }
    var questionText by remember { mutableStateOf(initialQuestion?.question ?: "") }
    var promptEmoji by remember { mutableStateOf(initialQuestion?.promptEmoji ?: "🎧") }
    var hintText by remember { mutableStateOf(initialQuestion?.hint ?: "") }
    var correctIndex by remember { mutableIntStateOf(initialQuestion?.correctIndex ?: 0) }
    var errorMsg by remember { mutableStateOf<String?>(null) }

    val optionLabels = remember {
        val base = initialQuestion?.options?.map { it.label } ?: listOf("", "", "")
        mutableStateListOf<String>().apply {
            addAll(base)
            while (size < 4) add("")
        }
    }
    val optionEmojis = remember {
        val base = initialQuestion?.options?.map { it.emoji } ?: listOf("🔵", "🟢", "🟡", "🟠")
        mutableStateListOf<String>().apply {
            addAll(base)
            while (size < 4) add("⭐")
        }
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .padding(16.dp)
                .widthIn(max = 560.dp)
                .fillMaxWidth(),
            shape = RoundedCornerShape(26.dp),
            color = PureWhite
        ) {
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = if (initialQuestion == null) "Tambah Kartu Soal" else "Edit Kartu Soal",
                    style = MaterialTheme.typography.headlineSmall,
                    color = InkPrimary
                )

                // Theme selector
                Text("Tema", style = MaterialTheme.typography.labelMedium, color = InkSecondary)
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    QuestionTheme.entries.forEach { t ->
                        FilterChip(
                            selected = selectedTheme == t,
                            onClick = { selectedTheme = t },
                            label = { Text("${t.emoji} ${t.shortLabel}") },
                            modifier = Modifier.height(48.dp)
                        )
                    }
                }

                // Level selector
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    DifficultyLevel.entries.forEach { l ->
                        FilterChip(
                            selected = selectedLevel == l,
                            onClick = { selectedLevel = l },
                            label = { Text("${l.emoji} ${l.label}") },
                            modifier = Modifier.height(48.dp)
                        )
                    }
                }

                // Prompt Emoji Picker
                Text("Ikon Kartu", style = MaterialTheme.typography.labelMedium, color = InkSecondary)
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    quickEmojis.forEach { emo ->
                        Surface(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .clickable { promptEmoji = emo },
                            shape = RoundedCornerShape(12.dp),
                            color = if (promptEmoji == emo) TealLightContainer else WarmCream,
                            border = BorderStroke(
                                width = if (promptEmoji == emo) 2.dp else 1.dp,
                                color = if (promptEmoji == emo) TealPrimary else SoftOutline
                            )
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(emo, fontSize = 22.sp)
                            }
                        }
                    }
                }

                OutlinedTextField(
                    value = questionText,
                    onValueChange = { questionText = it },
                    label = { Text("Teks Pertanyaan / Cerita") },
                    minLines = 2,
                    maxLines = 4,
                    modifier = Modifier.fillMaxWidth().testTag("editor_question_input")
                )

                OutlinedTextField(
                    value = hintText,
                    onValueChange = { hintText = it },
                    label = { Text("Petunjuk (opsional)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Text(
                    text = "Pilihan Jawaban (pilih tombol bulat untuk jawaban benar, minimal 2 opsi)",
                    style = MaterialTheme.typography.labelMedium,
                    color = InkSecondary
                )

                for (i in 0 until 4) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        RadioButton(
                            selected = correctIndex == i,
                            onClick = { correctIndex = i }
                        )
                        Surface(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .clickable {
                                    val nextIdx = (quickEmojis.indexOf(optionEmojis[i]) + 1) % quickEmojis.size
                                    optionEmojis[i] = quickEmojis[nextIdx]
                                },
                            shape = RoundedCornerShape(12.dp),
                            color = WarmCream,
                            border = BorderStroke(1.dp, SoftOutline)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(optionEmojis[i], fontSize = 20.sp)
                            }
                        }
                        OutlinedTextField(
                            value = optionLabels[i],
                            onValueChange = { optionLabels[i] = it },
                            label = { Text("Opsi ${i + 1}") },
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                errorMsg?.let { msg ->
                    Text(
                        text = msg,
                        style = MaterialTheme.typography.bodySmall,
                        color = TryAgainCoral
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(onClick = onDismiss) {
                        Text("Batal", color = InkSecondary)
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(
                        onClick = {
                            if (questionText.isBlank()) {
                                errorMsg = "Pertanyaan tidak boleh kosong."
                                return@Button
                            }
                            val builtOptions = mutableListOf<FlashcardOption>()
                            var mappedCorrect = 0
                            for (i in 0 until 4) {
                                val lbl = optionLabels[i].trim()
                                if (lbl.isNotEmpty()) {
                                    if (i == correctIndex) mappedCorrect = builtOptions.size
                                    builtOptions.add(FlashcardOption(label = lbl, emoji = optionEmojis[i]))
                                }
                            }
                            if (builtOptions.size < 2) {
                                errorMsg = "Isi minimal 2 pilihan jawaban."
                                return@Button
                            }
                            onSave(
                                FlashcardQuestion(
                                    id = initialQuestion?.id ?: 0L,
                                    theme = selectedTheme,
                                    level = selectedLevel,
                                    question = questionText.trim(),
                                    promptEmoji = promptEmoji,
                                    options = builtOptions,
                                    correctIndex = mappedCorrect.coerceIn(0, builtOptions.lastIndex),
                                    hint = hintText.trim()
                                )
                            )
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen),
                        modifier = Modifier.testTag("editor_save_button")
                    ) {
                        Text("Simpan")
                    }
                }
            }
        }
    }
}
