package com.pguillen.japanesen5.ui.kanji.study

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.pguillen.japanesen5.kanji.data.KanjiData
import com.pguillen.japanesen5.kanji.model.KanjiCategory
import com.pguillen.japanesen5.kanji.stroke.DrawingStroke
import com.pguillen.japanesen5.kanji.stroke.KanjiStrokeRepository
import com.pguillen.japanesen5.kanji.study.KanjiStudyRunner
import com.pguillen.japanesen5.kanji.validation.KanjiValidator
import com.pguillen.japanesen5.ui.navigation.WebRoutes
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class KanjiStudyViewModel(
	savedStateHandle: SavedStateHandle,
) : ViewModel() {
	private val category = KanjiCategory.valueOf(
		checkNotNull(savedStateHandle.get<String>(WebRoutes.KANJI_CATEGORY)),
	)
	private val runner = KanjiStudyRunner(KanjiData.getByCategory(category))

	private val _uiState = MutableStateFlow(
		KanjiStudyUiState(
			category = category,
			currentKanji = runner.currentKanji,
			referenceData = runner.currentKanji?.let { KanjiStrokeRepository.get(it.character) },
		),
	)

	val uiState = _uiState.asStateFlow()

	fun completeStroke(stroke: DrawingStroke) {
		_uiState.update { state ->
			if (state.isCorrect) state
			else state.copy(completedStrokes = state.completedStrokes + stroke, evaluation = null, feedback = null)
		}
	}

	fun undoStroke() {
		_uiState.update { state ->
			if (state.isCorrect || state.completedStrokes.isEmpty()) state
			else state.copy(completedStrokes = state.completedStrokes.dropLast(1), evaluation = null, feedback = null)
		}
	}

	fun clearDrawing() {
		_uiState.update { state ->
			if (state.isCorrect) state else state.copy(completedStrokes = emptyList(), evaluation = null, feedback = null)
		}
	}

	fun toggleHint() {
		_uiState.update { state ->
			if (state.referenceStrokes == null || state.isCorrect) state
			else state.copy(isHintVisible = !state.isHintVisible)
		}
	}

	fun checkAnswer() {
		_uiState.update { state ->
			if (state.completedStrokes.isEmpty() || state.referenceData == null || state.isCorrect) return@update state
			val evaluation = KanjiValidator.validate(state.completedStrokes, state.referenceData)
			state.copy(
				evaluation = evaluation,
				feedback = if (evaluation.isCorrect) "¡Muy bien!" else "Aún no coincide. Inténtalo de nuevo.",
				solutionMode = KanjiSolutionMode.OVERLAY,
			)
		}
	}

	fun nextSolutionMode() {
		_uiState.update { state ->
			if (!state.isCorrect) state
			else state.copy(solutionMode = when (state.solutionMode) {
				KanjiSolutionMode.OVERLAY -> KanjiSolutionMode.STROKE_ORDER
				KanjiSolutionMode.STROKE_ORDER -> KanjiSolutionMode.OVERLAY
			})
		}
	}

	fun skipKanji() {
		runner.nextKanji()
		val nextKanji = runner.currentKanji
		_uiState.update {
			it.copy(
				currentKanji = nextKanji,
				completedStrokes = emptyList(),
				referenceData = nextKanji?.let { kanji -> KanjiStrokeRepository.get(kanji.character) },
				isHintVisible = false,
				evaluation = null,
				feedback = null,
				solutionMode = KanjiSolutionMode.OVERLAY,
			)
		}
	}
}
