package com.pguillen.japanesen5.session

import com.pguillen.japanesen5.session.model.QuestionDirection
import com.pguillen.japanesen5.session.model.StudyDirection
import com.pguillen.japanesen5.session.model.StudyQuestion
import com.pguillen.japanesen5.session.model.StudySession
import com.pguillen.japanesen5.session.model.StudySessionConfig
import com.pguillen.japanesen5.vocabulary.data.VocabularyData
import com.pguillen.japanesen5.vocabulary.model.Vocabulary
import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory

class CreateStudySession {

	operator fun invoke(
		category: VocabularyCategory,
		config: StudySessionConfig,
	): StudySession {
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

		return StudySession(
			category = category,
			questions = questions,
			config = config,
		)
	}

	private fun createQuestions(
		vocabulary: List<Vocabulary>,
		direction: StudyDirection,
	): List<StudyQuestion> {
		return when (direction) {
			StudyDirection.JAPANESE_TO_SPANISH ->
				vocabulary.map {
					StudyQuestion(
						vocabulary = it,
						direction = QuestionDirection.JAPANESE_TO_SPANISH,
					)
				}

			StudyDirection.SPANISH_TO_JAPANESE ->
				vocabulary.map {
					StudyQuestion(
						vocabulary = it,
						direction = QuestionDirection.SPANISH_TO_JAPANESE,
					)
				}

			StudyDirection.MIXED ->
				createMixedQuestions(vocabulary)
		}
	}

	private fun createMixedQuestions(
		vocabulary: List<Vocabulary>,
	): List<StudyQuestion> {
		return vocabulary.mapIndexed { index, vocabulary ->
			StudyQuestion(
				vocabulary = vocabulary,
				direction = if (index % 2 == 0) {
					QuestionDirection.JAPANESE_TO_SPANISH
				}
				else {
					QuestionDirection.SPANISH_TO_JAPANESE
				},
			)
		}.shuffled()
	}
}