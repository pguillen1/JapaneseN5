package com.pguillen.japanesen5.ui.navigation

import com.pguillen.japanesen5.vocabulary.study.model.VocabularyStudyJapaneseMode
import com.pguillen.japanesen5.vocabulary.study.model.VocabularyStudyQuestionCount
import com.pguillen.japanesen5.vocabulary.study.model.VocabularyStudyDirection
import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory

object WebRoutes {
	const val HOME = "home"

	const val VOCABULARY_CATEGORY = "category"
	const val VOCABULARY_QUESTION_COUNT = "questionCount"
	const val VOCABULARY_JAPANESE_MODE = "japaneseMode"
	const val VOCABULARY_STUDY_DIRECTION = "direction"

	const val VOCABULARY_STUDY =
		"vocabulary-study/{$VOCABULARY_CATEGORY}/{$VOCABULARY_QUESTION_COUNT}/{$VOCABULARY_JAPANESE_MODE}/{$VOCABULARY_STUDY_DIRECTION}"

	fun vocabularyStudy(
		category: VocabularyCategory,
		questionCount: VocabularyStudyQuestionCount,
		japaneseMode: VocabularyStudyJapaneseMode,
		direction: VocabularyStudyDirection,
	): String {
		return "vocabulary-study/" +
				"${category.name}/" +
				"${questionCount.name}/" +
				"${japaneseMode.name}/" +
				direction.name
	}
}
