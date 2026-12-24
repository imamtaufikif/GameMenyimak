package com.example.ui

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.AppScreen
import com.example.ui.components.StorybookBackground
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.ParentGateDialog
import com.example.ui.screens.ParentPanelScreen
import com.example.ui.screens.PlayScreen
import com.example.ui.screens.SummaryScreen
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SunnyOrange
import com.example.ui.theme.TealPrimary

@Composable
fun ListeningFlashcardApp(
    viewModel: ListeningViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }

    var pendingImportJson by remember { mutableStateOf<String?>(null) }

    // Zero-permission Android SAF launcher for JSON export
    val exportLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/json")
    ) { uri: Uri? ->
        if (uri != null) {
            try {
                val jsonContent = viewModel.buildExportJson()
                context.contentResolver.openOutputStream(uri)?.use { stream ->
                    stream.write(jsonContent.toByteArray(Charsets.UTF_8))
                }
                viewModel.showMessage("Bank soal berhasil diekspor ke file JSON!")
            } catch (e: Exception) {
                viewModel.showMessage("Gagal mengekspor JSON: ${e.message ?: "kesalahan file."}")
            }
        }
    }

    // Zero-permission Android SAF launcher for JSON import
    val importLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        if (uri != null) {
            try {
                val content = context.contentResolver.openInputStream(uri)
                    ?.bufferedReader(Charsets.UTF_8)
                    ?.use { it.readText() }
                if (!content.isNullOrBlank()) {
                    pendingImportJson = content
                } else {
                    viewModel.showMessage("File JSON kosong atau tidak terbaca.")
                }
            } catch (e: Exception) {
                viewModel.showMessage("Gagal membuka file JSON: ${e.message ?: "kesalahan file."}")
            }
        }
    }

    LaunchedEffect(uiState.message) {
        uiState.message?.let { msg ->
            snackbarHostState.showSnackbar(msg)
            viewModel.clearMessage()
        }
    }

    StorybookBackground {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = Color.Transparent,
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = { SnackbarHost(snackbarHostState) }
        ) { innerPadding ->
            if (uiState.isLoading) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = TealPrimary)
                }
            } else {
                AnimatedContent(
                    targetState = uiState.currentScreen,
                    transitionSpec = {
                        fadeIn(tween(240)) togetherWith fadeOut(tween(180))
                    },
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    label = "app_screen_transition"
                ) { screen ->
                    when (screen) {
                        AppScreen.HOME -> HomeScreen(
                            uiState = uiState,
                            onSelectTheme = viewModel::selectTheme,
                            onSelectLevel = viewModel::selectLevel,
                            onSelectSessionLength = viewModel::selectSessionLength,
                            onToggleListenFirst = viewModel::toggleListenFirstMode,
                            onSelectSpeechRate = viewModel::setSpeechRate,
                            onToggleMute = viewModel::toggleMute,
                            onStartSession = viewModel::startNewSession,
                            onOpenParentPanel = viewModel::requestParentPanel
                        )

                        AppScreen.PLAY -> PlayScreen(
                            uiState = uiState,
                            onBackHome = viewModel::goHome,
                            onReplayAudio = viewModel::speakCurrentQuestion,
                            onTogglePeekText = viewModel::togglePeekText,
                            onSelectOption = viewModel::selectAnswer,
                            onRetryAfterWrong = viewModel::dismissTryAgainAndReplay,
                            onNextCard = viewModel::nextCard,
                            onSelectSpeechRate = viewModel::setSpeechRate,
                            onToggleMute = viewModel::toggleMute
                        )

                        AppScreen.SUMMARY -> SummaryScreen(
                            uiState = uiState,
                            onRetryWrong = viewModel::retryWrongQuestions,
                            onPlayAgain = viewModel::startNewSession,
                            onGoHome = viewModel::goHome
                        )

                        AppScreen.PARENT_PANEL -> ParentPanelScreen(
                            uiState = uiState,
                            onBackHome = viewModel::goHome,
                            onSelectFilterTheme = viewModel::setParentFilterTheme,
                            onSaveQuestion = viewModel::saveQuestion,
                            onDeleteQuestion = viewModel::deleteQuestion,
                            onExportJsonClick = {
                                exportLauncher.launch("listening_flashcard_soal.json")
                            },
                            onImportJsonClick = {
                                importLauncher.launch(arrayOf("application/json", "text/plain", "*/*"))
                            },
                            onResetDefaults = viewModel::resetQuestionsToDefault
                        )
                    }
                }
            }
        }
    }

    // Parent Math Gate Dialog
    uiState.parentGateChallenge?.let { challenge ->
        ParentGateDialog(
            challenge = challenge,
            errorText = uiState.parentGateError,
            onDismiss = viewModel::dismissParentGate,
            onVerify = viewModel::verifyParentGate
        )
    }

    // Import Mode Choice Dialog (Append vs Replace)
    pendingImportJson?.let { rawJson ->
        AlertDialog(
            onDismissRequest = { pendingImportJson = null },
            containerColor = PureWhite,
            title = { Text("Mode Impor Bank Soal") },
            text = {
                Text("Pilih apakah kartu dari file JSON akan ditambahkan ke bank soal yang ada, atau mengganti seluruh bank soal saat ini.")
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.importQuestionsJson(rawJson, replaceExisting = false)
                        pendingImportJson = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = TealPrimary)
                ) {
                    Text("Tambahkan")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        viewModel.importQuestionsJson(rawJson, replaceExisting = true)
                        pendingImportJson = null
                    }
                ) {
                    Text("Ganti Semua", color = SunnyOrange)
                }
            }
        )
    }
}
