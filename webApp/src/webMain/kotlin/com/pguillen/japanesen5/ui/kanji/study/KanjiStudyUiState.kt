package com.pguillen.japanesen5.ui.kanji.study

import com.pguillen.japanesen5.kanji.model.Kanji
import com.pguillen.japanesen5.kanji.model.KanjiCategory
import com.pguillen.japanesen5.kanji.stroke.DrawingStroke
import com.pguillen.japanesen5.kanji.stroke.KanjiStrokeData
import com.pguillen.japanesen5.kanji.validation.KanjiEvaluation

enum class KanjiSolutionMode { OVERLAY, STROKE_ORDER }

data class KanjiStudyUiState(
	val category: KanjiCategory,
	val currentKanji: Kanji?,
	val completedStrokes: List<DrawingStroke> = emptyList(),
	val referenceData: KanjiStrokeData? = null,
	val isHintVisible: Boolean = false,
	val evaluation: KanjiEvaluation? = null,
	val feedback: String? = null,
	val solutionMode: KanjiSolutionMode = KanjiSolutionMode.OVERLAY,
) {
	val referenceStrokes: List<DrawingStroke>? get() = referenceData?.strokes
	val isCorrect: Boolean get() = evaluation?.isCorrect == true
}
