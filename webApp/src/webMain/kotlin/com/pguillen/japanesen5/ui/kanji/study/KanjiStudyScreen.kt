package com.pguillen.japanesen5.ui.kanji.study

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.pguillen.japanesen5.kanji.stroke.DrawingStroke
import com.pguillen.japanesen5.ui.components.KanjiStrokeDiagram

@Composable
fun KanjiStudyScreen(
	uiState: KanjiStudyUiState,
	onUndo: () -> Unit,
	onClear: () -> Unit,
	onToggleHint: () -> Unit,
	onCheck: () -> Unit,
	onNextSolutionMode: () -> Unit,
	onSkip: () -> Unit,
	onStrokeCompleted: (DrawingStroke) -> Unit,
	onExit: () -> Unit,
) {
	Box(
		modifier = Modifier.fillMaxSize(),
		contentAlignment = Alignment.TopCenter,
	) {
		Column(
			modifier = Modifier
				.widthIn(max = 640.dp)
				.fillMaxSize()
				.padding(16.dp),
		) {
			StudyHeader(uiState.category.title, onExit)
			Spacer(Modifier.height(8.dp))

			val kanji = uiState.currentKanji
			if (kanji == null) {
				EmptyStudyContent(onExit)
				return@Column
			}

			Text(
				text = kanji.meanings.joinToString(", "),
				style = MaterialTheme.typography.headlineSmall,
				fontWeight = FontWeight.Bold,
				modifier = Modifier.fillMaxWidth(),
				textAlign = TextAlign.Center,
			)
			Spacer(Modifier.height(8.dp))
			Text(
				text = "On: ${kanji.onyomi.joinToString("・").ifEmpty { "—" }}",
				style = MaterialTheme.typography.bodyLarge,
				modifier = Modifier.fillMaxWidth(),
				textAlign = TextAlign.Center,
			)
			Text(
				text = "Kun: ${kanji.kunyomi.joinToString("・").ifEmpty { "—" }}",
				style = MaterialTheme.typography.bodyLarge,
				modifier = Modifier.fillMaxWidth(),
				textAlign = TextAlign.Center,
			)
			Spacer(Modifier.height(8.dp))

			Box(
				modifier = Modifier
					.fillMaxWidth()
					.weight(1f),
				contentAlignment = Alignment.Center,
			) {
				if (uiState.solutionMode == KanjiSolutionMode.STROKE_ORDER && uiState.isCorrect) {
					KanjiStrokeDiagram(uiState.referenceData, Modifier.fillMaxHeight().aspectRatio(1f, matchHeightConstraintsFirst = true))
				} else {
					KanjiCanvas(
						completedStrokes = uiState.completedStrokes,
						referenceStrokes = if (uiState.isHintVisible || (uiState.isCorrect && uiState.solutionMode == KanjiSolutionMode.OVERLAY)) uiState.referenceStrokes.orEmpty() else emptyList(),
						exerciseKey = kanji.character,
						drawingEnabled = !uiState.isCorrect,
						onStrokeCompleted = onStrokeCompleted,
						modifier = Modifier.fillMaxHeight().aspectRatio(1f, matchHeightConstraintsFirst = true),
					)
				}
			}
			Spacer(Modifier.height(4.dp))
			Box(
				modifier = Modifier.fillMaxWidth().height(24.dp),
				contentAlignment = Alignment.Center,
			) {
				uiState.feedback?.let { feedback ->
					Text(
						text = feedback,
						color = if (uiState.isCorrect) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
						style = MaterialTheme.typography.bodyMedium,
						modifier = Modifier.fillMaxWidth(),
						textAlign = TextAlign.Center,
					)
				}
			}

			Row(
				modifier = Modifier.fillMaxWidth(),
				horizontalArrangement = Arrangement.spacedBy(8.dp),
			) {
				TextButton(
					onClick = onUndo,
					enabled = uiState.completedStrokes.isNotEmpty() && !uiState.isCorrect,
					modifier = Modifier.weight(1f),
				) { Text("Deshacer") }
				TextButton(
					onClick = onClear,
					enabled = uiState.completedStrokes.isNotEmpty() && !uiState.isCorrect,
					modifier = Modifier.weight(1f),
				) { Text("Borrar") }
				TextButton(
					onClick = onToggleHint,
					enabled = uiState.referenceStrokes != null && !uiState.isCorrect,
					modifier = Modifier.weight(1f),
				) {
					Text(
						when {
							uiState.referenceStrokes == null -> "Pista no disponible"
							uiState.isHintVisible -> "Ocultar pista"
							else -> "Mostrar pista"
						},
					)
				}
			}
			Spacer(Modifier.height(4.dp))
			Button(
				onClick = if (uiState.isCorrect) onSkip else onCheck,
				enabled = uiState.isCorrect || (uiState.completedStrokes.isNotEmpty() && uiState.referenceData != null),
				modifier = Modifier.fillMaxWidth(),
			) { Text(if (uiState.isCorrect) "Siguiente" else "Comprobar") }
			if (uiState.isCorrect) {
				TextButton(onClick = onNextSolutionMode, modifier = Modifier.align(Alignment.CenterHorizontally)) {
					Text(
						when (uiState.solutionMode) {
							KanjiSolutionMode.OVERLAY -> "Ver orden de trazos"
							KanjiSolutionMode.STROKE_ORDER -> "Ver superposición"
						},
					)
				}
			} else {
				TextButton(
				onClick = onSkip,
				modifier = Modifier.align(Alignment.CenterHorizontally),
				) { Text("Saltar kanji") }
			}
		}
	}
}

@Composable
private fun StudyHeader(category: String, onExit: () -> Unit) {
	Row(
		modifier = Modifier.fillMaxWidth(),
		horizontalArrangement = Arrangement.SpaceBetween,
		verticalAlignment = Alignment.CenterVertically,
	) {
		TextButton(onClick = onExit) { Text("← Salir") }
		Text(category, style = MaterialTheme.typography.titleMedium)
	}
}

@Composable
private fun EmptyStudyContent(onExit: () -> Unit) {
	Column(
		modifier = Modifier.fillMaxWidth(),
		horizontalAlignment = Alignment.CenterHorizontally,
	) {
		Text(
			text = "No hay kanji disponibles en esta categoría.",
			style = MaterialTheme.typography.bodyLarge,
			textAlign = TextAlign.Center,
		)
		Spacer(Modifier.height(16.dp))
		Button(onClick = onExit) { Text("Volver") }
	}
}
