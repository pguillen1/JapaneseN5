package com.pguillen.japanesen5.kanji.validation

import com.pguillen.japanesen5.kanji.stroke.DrawingPoint
import com.pguillen.japanesen5.kanji.stroke.DrawingStroke
import com.pguillen.japanesen5.kanji.stroke.KanjiStrokeData
import kotlin.math.hypot

data class KanjiValidationConfig(
	val sampleSpacing: Float = 0.01f,
	val distanceTolerance: Float = 0.05f,
	val minimumCoverage: Float = 0.90f,
	val maximumTranslation: Float = 0.20f,
	val minimumScale: Float = 0.75f,
	val maximumScale: Float = 1.35f,
)

data class KanjiEvaluation(
	val isCorrect: Boolean,
	val userCoverage: Float,
	val referenceCoverage: Float,
)

object KanjiValidator {
	fun validate(
		userStrokes: List<DrawingStroke>,
		reference: KanjiStrokeData?,
		config: KanjiValidationConfig = KanjiValidationConfig(),
	): KanjiEvaluation {
		if (reference == null || !config.isValid()) return KanjiEvaluation(false, 0f, 0f)
		val user = userStrokes.mapNotNull(::validStroke)
		val expected = reference.strokes.mapNotNull(::validStroke)
		if (user.isEmpty() || expected.isEmpty()) return KanjiEvaluation(false, 0f, 0f)

		val userPoints = user.flatMap { resample(it, config.sampleSpacing) }
		val referencePoints = expected.flatMap { resample(it, config.sampleSpacing) }
		if (userPoints.isEmpty() || referencePoints.isEmpty()) return KanjiEvaluation(false, 0f, 0f)

		val alignedUser = align(userPoints, referencePoints, config)
		val userCoverage = coverage(alignedUser, referencePoints, config.distanceTolerance)
		val referenceCoverage = coverage(referencePoints, alignedUser, config.distanceTolerance)
		return KanjiEvaluation(
			isCorrect = userCoverage >= config.minimumCoverage && referenceCoverage >= config.minimumCoverage,
			userCoverage = userCoverage,
			referenceCoverage = referenceCoverage,
		)
	}

	private fun validStroke(stroke: DrawingStroke): DrawingStroke? {
		val points = stroke.points.filter { it.x.isFinite() && it.y.isFinite() && it.x in 0f..1f && it.y in 0f..1f }
		return DrawingStroke(points).takeIf { it.points.isNotEmpty() }
	}

	private fun resample(stroke: DrawingStroke, spacing: Float): List<DrawingPoint> {
		if (stroke.points.size == 1) return stroke.points
		val result = mutableListOf(stroke.points.first())
		var distanceToNext = spacing
		var previous = stroke.points.first()
		for (target in stroke.points.drop(1)) {
			var segmentStart = previous
			val dx = target.x - segmentStart.x
			val dy = target.y - segmentStart.y
			val segmentLength = hypot(dx.toDouble(), dy.toDouble()).toFloat()
			if (segmentLength > 0f) {
				var travelled = distanceToNext
				while (travelled <= segmentLength) {
					val ratio = travelled / segmentLength
					result += DrawingPoint(segmentStart.x + dx * ratio, segmentStart.y + dy * ratio)
					travelled += spacing
				}
				distanceToNext = travelled - segmentLength
			}
			previous = target
			segmentStart = target
		}
		if (result.last() != stroke.points.last()) result += stroke.points.last()
		return result
	}

	private fun align(
		user: List<DrawingPoint>,
		reference: List<DrawingPoint>,
		config: KanjiValidationConfig,
	): List<DrawingPoint> {
		val userBounds = bounds(user) ?: return user
		val referenceBounds = bounds(reference) ?: return user
		val userWidth = userBounds.width
		val userHeight = userBounds.height
		val referenceWidth = referenceBounds.width
		val referenceHeight = referenceBounds.height
		if (userWidth <= 0f || userHeight <= 0f || referenceWidth <= 0f || referenceHeight <= 0f) return user
		val rawScale = minOf(referenceWidth / userWidth, referenceHeight / userHeight)
		val scale = rawScale.coerceIn(config.minimumScale, config.maximumScale)
		val userCenter = userBounds.center
		val referenceCenter = referenceBounds.center
		val translationX = (referenceCenter.x - userCenter.x * scale)
			.coerceIn(-config.maximumTranslation, config.maximumTranslation)
		val translationY = (referenceCenter.y - userCenter.y * scale)
			.coerceIn(-config.maximumTranslation, config.maximumTranslation)
		return user.map { point ->
			DrawingPoint(point.x * scale + translationX, point.y * scale + translationY)
		}
	}

	private fun coverage(source: List<DrawingPoint>, target: List<DrawingPoint>, tolerance: Float): Float =
		source.count { point -> target.any { distance(point, it) <= tolerance } }.toFloat() / source.size

	private fun distance(first: DrawingPoint, second: DrawingPoint): Float =
		hypot((first.x - second.x).toDouble(), (first.y - second.y).toDouble()).toFloat()

	private data class Bounds(val minX: Float, val maxX: Float, val minY: Float, val maxY: Float) {
		val width get() = maxX - minX
		val height get() = maxY - minY
		val center get() = DrawingPoint((minX + maxX) / 2f, (minY + maxY) / 2f)
	}

	private fun bounds(points: List<DrawingPoint>): Bounds? = points.firstOrNull()?.let { first ->
		points.drop(1).fold(Bounds(first.x, first.x, first.y, first.y)) { current, point ->
			Bounds(minOf(current.minX, point.x), maxOf(current.maxX, point.x), minOf(current.minY, point.y), maxOf(current.maxY, point.y))
		}
	}

	private fun KanjiValidationConfig.isValid(): Boolean =
		sampleSpacing > 0f && distanceTolerance >= 0f && minimumCoverage in 0f..1f &&
		maximumTranslation >= 0f && minimumScale > 0f && maximumScale >= minimumScale
}
