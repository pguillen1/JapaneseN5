package com.pguillen.japanesen5.vocabulary.study

import com.pguillen.japanesen5.vocabulary.study.model.VocabularyStudyQuestionDirection
import com.pguillen.japanesen5.vocabulary.study.model.VocabularyStudyDirection
import com.pguillen.japanesen5.vocabulary.study.model.VocabularyStudyQuestion
import com.pguillen.japanesen5.vocabulary.study.model.VocabularyStudySession
import com.pguillen.japanesen5.vocabulary.study.model.VocabularyStudySessionConfig
import com.pguillen.japanesen5.vocabulary.data.VocabularyData
import com.pguillen.japanesen5.vocabulary.model.Vocabulary
import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory

class CreateVocabularyStudySession {

	operator fun invoke(
		category: VocabularyCategory,
		config: VocabularyStudySessionConfig,
	): VocabularyStudySession {
		val vocabulary = VocabularyData
			.getByCategory(category)
			.shuffled()

		val questionAmount = (
				config.questionCount.value ?: vocabulary.size
				).coerceAtMost(vocabulary.size)

		val selectedVocabulary = vocabulary.take(questionAmount)

		val questions = createQuestions(
			vocabulary = selectedVocabulary,
			direction = config.direction,
		)

		return VocabularyStudySession(
			category = category,
			questions = questions,
			config = config,
		)
	}

	private fun createQuestions(
		vocabulary: List<Vocabulary>,
		direction: VocabularyStudyDirection,
	): List<VocabularyStudyQuestion> {
		return when (direction) {
			VocabularyStudyDirection.JAPANESE_TO_SPANISH ->
				vocabulary.map {
					VocabularyStudyQuestion(
						vocabulary = it,
						direction = VocabularyStudyQuestionDirection.JAPANESE_TO_SPANISH,
					)
				}

			VocabularyStudyDirection.SPANISH_TO_JAPANESE ->
				vocabulary.map {
					VocabularyStudyQuestion(
						vocabulary = it,
						direction = VocabularyStudyQuestionDirection.SPANISH_TO_JAPANESE,
					)
				}

			VocabularyStudyDirection.MIXED ->
				createMixedQuestions(vocabulary)
		}
	}

	private fun createMixedQuestions(
		vocabulary: List<Vocabulary>,
	): List<VocabularyStudyQuestion> {
		return vocabulary.mapIndexed { index, vocabulary ->
			VocabularyStudyQuestion(
				vocabulary = vocabulary,
				direction = if (index % 2 == 0) {
					VocabularyStudyQuestionDirection.JAPANESE_TO_SPANISH
				}
				else {
					VocabularyStudyQuestionDirection.SPANISH_TO_JAPANESE
				},
			)
		}.shuffled()
	}
}
