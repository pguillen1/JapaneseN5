package com.pguillen.japanesen5.kanji.stroke

import com.pguillen.japanesen5.kanji.stroke.generated.generatedKanjiStrokeData

data class DrawingPoint(
	val x: Float,
	val y: Float,
)

data class DrawingStroke(
	val points: List<DrawingPoint>,
)

data class KanjiStrokeData(
	val character: String,
	val strokes: List<DrawingStroke>,
) {
	val strokeCount: Int get() = strokes.size
}

object KanjiStrokeRepository {
	fun get(character: String): KanjiStrokeData? =
		generatedKanjiStrokeData[character]
}
