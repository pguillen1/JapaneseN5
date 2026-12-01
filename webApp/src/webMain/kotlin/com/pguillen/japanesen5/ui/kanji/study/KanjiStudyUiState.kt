package com.pguillen.japanesen5.ui.kanji.study

import com.pguillen.japanesen5.kanji.model.Kanji
import com.pguillen.japanesen5.kanji.model.KanjiCategory
import com.pguillen.japanesen5.kanji.stroke.DrawingStroke

data class KanjiStudyUiState(
	val category: KanjiCategory,
	val currentKanji: Kanji?,
	val completedStrokes: List<DrawingStroke> = emptyList(),
	val referenceStrokes: List<DrawingStroke>? = null,
	val isHintVisible: Boolean = false,
)
