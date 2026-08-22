package com.pguillen.japanesen5.session.model

import com.pguillen.japanesen5.vocabulary.model.Vocabulary
import com.pguillen.japanesen5.vocabulary.model.isValidJapaneseAnswer
import com.pguillen.japanesen5.vocabulary.model.isValidSpanishAnswer

data class StudyQuestion(
	val vocabulary: Vocabulary,
	val direction: QuestionDirection,
)
	fun StudyQuestion.isValidAnswer(answer: String): Boolean {
		return when (direction) {
			QuestionDirection.JAPANESE_TO_SPANISH ->
				vocabulary.isValidSpanishAnswer(answer)

			QuestionDirection.SPANISH_TO_JAPANESE ->
				vocabulary.isValidJapaneseAnswer(answer)
		}
	}
