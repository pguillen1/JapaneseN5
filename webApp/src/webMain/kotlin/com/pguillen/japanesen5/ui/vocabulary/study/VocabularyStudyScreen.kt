package com.pguillen.japanesen5.ui.vocabulary.study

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
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.pguillen.japanesen5.vocabulary.study.model.VocabularyStudyJapaneseMode
import com.pguillen.japanesen5.vocabulary.study.model.VocabularyStudyQuestion
import com.pguillen.japanesen5.vocabulary.study.model.VocabularyStudyQuestionDirection
import com.pguillen.japanesen5.vocabulary.study.model.VocabularyStudySessionResult
import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory

@Composable
fun VocabularyStudyScreen(
	uiState: VocabularyStudyUiState,
	onAnswerChange: (String) -> Unit,
	onCheckAnswer: () -> Unit,
	onRevealAnswer: () -> Unit,
	onBack: () -> Unit,
) {
	if (uiState.result != null) {
		StudyFinishedContent(
			result = uiState.result,
			onBack = onBack,
		)

		return
	}

	Box(
		modifier = Modifier.fillMaxSize(),
		contentAlignment = Alignment.TopCenter,
	) {
		Column(
			modifier = Modifier
				.widthIn(max = 700.dp)
				.fillMaxWidth()
				.padding(32.dp),
		) {
			StudyHeader(
				category = uiState.category,
				currentQuestion = uiState.currentQuestionNumber,
				totalQuestions = uiState.totalQuestions,
				onBack = onBack,
			)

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

@Composable
private fun StudyHeader(
	category: VocabularyCategory,
	currentQuestion: Int,
	totalQuestions: Int,
	onBack: () -> Unit,
) {
	Column {
		Row(
			modifier = Modifier.fillMaxWidth(),
			horizontalArrangement = Arrangement.SpaceBetween,
			verticalAlignment = Alignment.CenterVertically,
		) {
			TextButton(
				onClick = onBack,
			) {
				Text("← Salir")
			}

			Text(
				text = "$currentQuestion / $totalQuestions",
				style = MaterialTheme.typography.titleMedium,
			)
		}

		Spacer(Modifier.height(8.dp))

		Text(
			text = category.title,
			style = MaterialTheme.typography.headlineSmall,
		)

		Spacer(Modifier.height(12.dp))

		LinearProgressIndicator(
			progress = {
				currentQuestion.toFloat() / totalQuestions
			},
			modifier = Modifier.fillMaxWidth(),
		)
	}
}

@Composable
private fun StudyQuestionContent(
	question: VocabularyStudyQuestion,
	japaneseMode: VocabularyStudyJapaneseMode,
	answer: String,
	isAnswerError: Boolean,
	showAnswer: Boolean,
	onAnswerChange: (String) -> Unit,
	onCheckAnswer: () -> Unit,
	onRevealAnswer: () -> Unit,
) {
	Column(
		modifier = Modifier.fillMaxWidth(),
		horizontalAlignment = Alignment.CenterHorizontally,
	) {
		Text(
			text = question.getPrompt(japaneseMode),
			style = MaterialTheme.typography.headlineLarge,
		)

		if (
			question.direction == VocabularyStudyQuestionDirection.SPANISH_TO_JAPANESE &&
			question.vocabulary.context != null
		) {
			Spacer(Modifier.height(8.dp))

			Text(
				text = question.vocabulary.context ?: "",
				style = MaterialTheme.typography.bodyMedium,
				color = MaterialTheme.colorScheme.onSurfaceVariant,
				textAlign = TextAlign.Center,
			)
		}

		Spacer(Modifier.height(32.dp))

		OutlinedTextField(
			value = answer,
			onValueChange = onAnswerChange,
			modifier = Modifier.fillMaxWidth(),
			singleLine = true,
			isError = isAnswerError,
			label = {
				Text("Respuesta")
			},
			supportingText = {
				if (isAnswerError) {
					Text("Respuesta incorrecta")
				}
			},
		)

		Spacer(Modifier.height(16.dp))

		Button(
			onClick = onCheckAnswer,
			enabled = answer.isNotBlank(),
			modifier = Modifier.fillMaxWidth(),
		) {
			Text("Comprobar")
		}

		if (showAnswer) {
			TextButton(onClick = onRevealAnswer) {
				Text("Ver respuesta")
			}
		}
	}
}

@Composable
private fun StudyFinishedContent(
	result: VocabularyStudySessionResult,
	onBack: () -> Unit,
) {
	Box(
		modifier = Modifier.fillMaxSize(),
		contentAlignment = Alignment.Center,
	) {
		Column(
			horizontalAlignment = Alignment.CenterHorizontally,
		) {
			Text(
				text = "Sesión terminada",
				style = MaterialTheme.typography.headlineLarge,
			)

			Spacer(Modifier.height(16.dp))

			Text(
				text = "${result.correctAnswers} / ${result.questions.size}",
				style = MaterialTheme.typography.headlineSmall,
			)

			Spacer(Modifier.height(24.dp))

			Button(
				onClick = onBack,
			) {
				Text("Volver")
			}
		}
	}
}

private fun VocabularyStudyQuestion.getPrompt(
	japaneseMode: VocabularyStudyJapaneseMode,
): String {
	return when (direction) {
		VocabularyStudyQuestionDirection.SPANISH_TO_JAPANESE ->
			vocabulary.meanings.first()

		VocabularyStudyQuestionDirection.JAPANESE_TO_SPANISH ->
			when (japaneseMode) {
				VocabularyStudyJapaneseMode.KANA_ONLY ->
					vocabulary.kana

				VocabularyStudyJapaneseMode.KANJI ->
					vocabulary.kanji ?: vocabulary.kana
			}
	}
}
