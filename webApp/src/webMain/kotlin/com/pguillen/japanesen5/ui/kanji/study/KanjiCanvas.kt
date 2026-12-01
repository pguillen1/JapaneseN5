package com.pguillen.japanesen5.ui.kanji.study

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.PointerInputChange
import androidx.compose.ui.input.pointer.changedToUpIgnoreConsumed
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.IntSize
import com.pguillen.japanesen5.kanji.stroke.DrawingPoint
import com.pguillen.japanesen5.kanji.stroke.DrawingStroke

@Composable
fun KanjiCanvas(
	completedStrokes: List<DrawingStroke>,
	referenceStrokes: List<DrawingStroke>,
	exerciseKey: String?,
	drawingEnabled: Boolean = true,
	onStrokeCompleted: (DrawingStroke) -> Unit,
	modifier: Modifier = Modifier.fillMaxWidth().aspectRatio(1f),
) {
	var activeStroke by remember(exerciseKey) { mutableStateOf(emptyList<DrawingPoint>()) }
	val guideColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)
	val borderColor = MaterialTheme.colorScheme.outline
	val referenceColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.28f)

	Canvas(
		modifier = modifier.pointerInput(exerciseKey, drawingEnabled) {
			if (!drawingEnabled) return@pointerInput
				awaitEachGesture {
					val down = awaitFirstDown(requireUnconsumed = false)
					val pointerId = down.id
					val points = mutableListOf(down.toNormalizedPoint(size))
					activeStroke = points.toList()
					down.consume()

					try {
						while (true) {
							val event = awaitPointerEvent()
							val change = event.changes.firstOrNull { it.id == pointerId }
							if (change == null) break

							points.addIfNew(change.toNormalizedPoint(size))
							activeStroke = points.toList()
							event.changes.forEach(PointerInputChange::consume)

							if (change.changedToUpIgnoreConsumed()) {
								onStrokeCompleted(DrawingStroke(points.toList()))
								break
							}
						}
					} finally {
						activeStroke = emptyList()
					}
				}
		},
	) {
		drawGuides(guideColor)
		drawRect(
			color = borderColor,
			style = Stroke(width = 1.5f),
		)
		referenceStrokes.forEach { drawStroke(it.points, referenceColor) }
		completedStrokes.forEach { drawStroke(it.points, Color.Black) }
		drawStroke(activeStroke, Color.Black)
	}
}

private fun MutableList<DrawingPoint>.addIfNew(point: DrawingPoint) {
	if (lastOrNull() != point) add(point)
}

private fun PointerInputChange.toNormalizedPoint(size: IntSize): DrawingPoint =
	DrawingPoint(
		x = (position.x / size.width).coerceIn(0f, 1f),
		y = (position.y / size.height).coerceIn(0f, 1f),
	)

private fun DrawScope.drawGuides(guideColor: Color) {
	val width = size.width
	val height = size.height
	val strokeWidth = 1.5f
	val pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 8f), 0f)

	drawLine(guideColor, Offset(width / 2f, 0f), Offset(width / 2f, height), strokeWidth, pathEffect = pathEffect)
	drawLine(guideColor, Offset(0f, height / 2f), Offset(width, height / 2f), strokeWidth, pathEffect = pathEffect)
	drawLine(guideColor, Offset(0f, 0f), Offset(width, height), strokeWidth, pathEffect = pathEffect)
	drawLine(guideColor, Offset(width, 0f), Offset(0f, height), strokeWidth, pathEffect = pathEffect)
}

private fun DrawScope.drawStroke(points: List<DrawingPoint>, color: Color) {
	if (points.isEmpty()) return

	fun DrawingPoint.toOffset() = Offset(x * size.width, y * size.height)
	val strokeWidth = size.minDimension * 0.018f

	if (points.size == 1) {
		drawCircle(color = color, radius = strokeWidth / 2f, center = points.first().toOffset())
		return
	}

	val path = Path().apply {
		moveTo(points.first().toOffset().x, points.first().toOffset().y)
		points.drop(1).forEach { point -> lineTo(point.toOffset().x, point.toOffset().y) }
	}
	drawPath(
		path = path,
		color = color,
		style = Stroke(
			width = strokeWidth,
			cap = StrokeCap.Round,
			join = StrokeJoin.Round,
		),
	)
}
