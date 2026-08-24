package com.pguillen.japanesen5.ui.navigation

import com.pguillen.japanesen5.session.model.JapaneseMode
import com.pguillen.japanesen5.session.model.QuestionCount
import com.pguillen.japanesen5.session.model.StudyDirection
import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory

object WebRoutes {
	const val HOME = "home"

	const val CATEGORY = "category"
	const val QUESTION_COUNT = "questionCount"
	const val JAPANESE_MODE = "japaneseMode"
	const val DIRECTION = "direction"

	const val STUDY =
		"study/{$CATEGORY}/{$QUESTION_COUNT}/{$JAPANESE_MODE}/{$DIRECTION}"

	fun study(
		category: VocabularyCategory,
		questionCount: QuestionCount,
		japaneseMode: JapaneseMode,
		direction: StudyDirection,
	): String {
		return "study/" +
				"${category.name}/" +
				"${questionCount.name}/" +
				"${japaneseMode.name}/" +
				direction.name
	}
}