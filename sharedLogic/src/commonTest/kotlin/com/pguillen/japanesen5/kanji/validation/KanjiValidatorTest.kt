package com.pguillen.japanesen5.kanji.validation

import com.pguillen.japanesen5.kanji.stroke.DrawingPoint
import com.pguillen.japanesen5.kanji.stroke.DrawingStroke
import com.pguillen.japanesen5.kanji.stroke.KanjiStrokeData
import com.pguillen.japanesen5.kanji.stroke.KanjiStrokeRepository
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class KanjiValidatorTest {
	private val reference = KanjiStrokeData(
		character = "test",
		strokes = listOf(
			stroke(0.2f, 0.2f, 0.8f, 0.2f),
			stroke(0.5f, 0.2f, 0.5f, 0.8f),
		),
	)

	@Test fun exactDrawingIsAccepted() = assertTrue(validate(reference.strokes).isCorrect)
	@Test fun imperfectDrawingIsAccepted() = assertTrue(validate(listOf(stroke(0.21f, 0.21f, 0.79f, 0.19f), stroke(0.49f, 0.21f, 0.51f, 0.79f))).isCorrect)
	@Test fun translatedAndScaledDrawingIsAccepted() = assertTrue(validate(listOf(stroke(0.28f, 0.28f, 0.72f, 0.28f), stroke(0.5f, 0.28f, 0.5f, 0.72f))).isCorrect)
	@Test fun reversedOrderAndDirectionAreAccepted() = assertTrue(validate(listOf(stroke(0.5f, 0.8f, 0.5f, 0.2f), stroke(0.8f, 0.2f, 0.2f, 0.2f))).isCorrect)
	@Test fun equivalentGeometrySplitIntoMultipleStrokesIsAccepted() = assertTrue(validate(listOf(
		stroke(0.2f, 0.2f, 0.5f, 0.2f), stroke(0.5f, 0.2f, 0.8f, 0.2f),
		stroke(0.5f, 0.2f, 0.5f, 0.5f), stroke(0.5f, 0.5f, 0.5f, 0.8f),
	)).isCorrect)
	@Test fun sparseAndDenseInputSamplingAreAccepted() = assertTrue(validate(listOf(
		DrawingStroke(listOf(DrawingPoint(0.2f, 0.2f), DrawingPoint(0.35f, 0.2f), DrawingPoint(0.5f, 0.2f), DrawingPoint(0.65f, 0.2f), DrawingPoint(0.8f, 0.2f))),
		DrawingStroke(List(31) { index -> DrawingPoint(0.5f, 0.2f + index * 0.02f) }),
	)).isCorrect)
	@Test fun incompleteDrawingIsRejected() = assertFalse(validate(listOf(stroke(0.2f, 0.2f, 0.5f, 0.2f))).isCorrect)
	@Test fun extraGeometryIsRejected() = assertFalse(validate(reference.strokes + stroke(0.1f, 0.9f, 0.9f, 0.9f)).isCorrect)
	@Test fun clearlyDifferentShapeIsRejected() = assertFalse(validate(listOf(stroke(0.2f, 0.8f, 0.8f, 0.8f), stroke(0.2f, 0.2f, 0.2f, 0.8f))).isCorrect)
	@Test fun emptyDrawingIsRejected() = assertFalse(validate(emptyList()).isCorrect)
	@Test fun degenerateDrawingIsRejected() = assertFalse(validate(listOf(DrawingStroke(listOf(DrawingPoint(0.4f, 0.4f))))).isCorrect)
	@Test fun missingReferenceIsRejected() = assertFalse(KanjiValidator.validate(reference.strokes, null).isCorrect)
	@Test fun representativeDatasetCharacterCanBeValidated() {
		val data = KanjiStrokeRepository.get("一")
		assertTrue(data != null && KanjiValidator.validate(data.strokes, data).isCorrect)
	}

	private fun validate(strokes: List<DrawingStroke>) = KanjiValidator.validate(strokes, reference)
	private fun stroke(x1: Float, y1: Float, x2: Float, y2: Float) = DrawingStroke(listOf(DrawingPoint(x1, y1), DrawingPoint(x2, y2)))
}
