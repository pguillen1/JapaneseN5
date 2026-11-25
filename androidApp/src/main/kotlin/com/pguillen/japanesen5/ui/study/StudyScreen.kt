package com.pguillen.japanesen5.ui.study

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Button
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.pguillen.japanesen5.session.model.JapaneseMode
import com.pguillen.japanesen5.session.model.QuestionDirection
import com.pguillen.japanesen5.session.model.StudyQuestion
import com.pguillen.japanesen5.session.model.StudySessionResult
import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory

@Composable
fun StudyScreen(
    uiState: StudyUiState,
    onAnswerChange: (String) -> Unit,
    onCheckAnswer: () -> Unit,
    onRevealAnswer: () -> Unit,
    onBack: () -> Unit,
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background,
    ) {
        if (uiState.result != null) {
            StudyFinishedContent(uiState.result, onBack)
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
            ) {
                StudyHeader(uiState.category, uiState.currentQuestionNumber, uiState.totalQuestions, onBack)
                Spacer(Modifier.height(64.dp))
                StudyQuestionContent(
                    question = uiState.currentQuestion,
                    japaneseMode = uiState.japaneseMode,
                    answer = uiState.answer,
                    isAnswerError = uiState.isAnswerError,
                    showAnswer = uiState.showAnswer,
                    onAnswerChange = onAnswerChange,
                    onCheckAnswer = onCheckAnswer,
                    onRevealAnswer = onRevealAnswer,
                )
            }
        }
    }
}

@Composable
private fun StudyHeader(category: VocabularyCategory, current: Int, total: Int, onBack: () -> Unit) {
    Column {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            TextButton(onClick = onBack) { Text("← Salir") }
            Text("$current / $total", style = MaterialTheme.typography.titleMedium)
        }
        Spacer(Modifier.height(8.dp))
        Text(category.title, style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(12.dp))
        LinearProgressIndicator(
            progress = { current.toFloat() / total.toFloat() },
            modifier = Modifier.fillMaxWidth(),
        )
    }
}

@Composable
private fun StudyQuestionContent(
    question: StudyQuestion,
    japaneseMode: JapaneseMode,
    answer: String,
    isAnswerError: Boolean,
    showAnswer: Boolean,
    onAnswerChange: (String) -> Unit,
    onCheckAnswer: () -> Unit,
    onRevealAnswer: () -> Unit,
) {
    Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.TopCenter) {
        Column(Modifier.widthIn(max = 700.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(question.getPrompt(japaneseMode), style = MaterialTheme.typography.headlineLarge, textAlign = TextAlign.Center)
            if (question.direction == QuestionDirection.SPANISH_TO_JAPANESE) {
                question.vocabulary.context?.let {
                    Spacer(Modifier.height(8.dp))
                    Text(it, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, textAlign = TextAlign.Center)
                }
            }
            Spacer(Modifier.height(28.dp))
            OutlinedTextField(
                value = answer,
                onValueChange = onAnswerChange,
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                isError = isAnswerError,
                label = { Text("Respuesta") },
                supportingText = { if (isAnswerError) Text("Respuesta incorrecta") },
                keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(imeAction = ImeAction.Done),
                keyboardActions = androidx.compose.foundation.text.KeyboardActions(onDone = { onCheckAnswer() }),
            )
            Spacer(Modifier.height(16.dp))
            Button(onClick = onCheckAnswer, enabled = answer.isNotBlank(), modifier = Modifier.fillMaxWidth()) { Text("Comprobar") }
            if (showAnswer) {
                TextButton(onClick = onRevealAnswer) { Text("Ver respuesta") }
            }
        }
    }
}

@Composable
private fun StudyFinishedContent(result: StudySessionResult, onBack: () -> Unit) {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Sesión terminada", style = MaterialTheme.typography.headlineLarge)
            Spacer(Modifier.height(16.dp))
            Text("${result.correctAnswers} / ${result.questions.size}", style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.height(24.dp))
            Button(onClick = onBack) { Text("Volver") }
        }
    }
}

private fun StudyQuestion.getPrompt(japaneseMode: JapaneseMode): String = when (direction) {
    QuestionDirection.SPANISH_TO_JAPANESE -> vocabulary.meanings.first()
    QuestionDirection.JAPANESE_TO_SPANISH -> when (japaneseMode) {
        JapaneseMode.KANA_ONLY -> vocabulary.kana
        JapaneseMode.KANJI -> vocabulary.kanji ?: vocabulary.kana
    }
}
