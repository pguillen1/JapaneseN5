package com.pguillen.japanesen5.vocabulary.study.model

import com.pguillen.japanesen5.vocabulary.model.Vocabulary
import com.pguillen.japanesen5.vocabulary.model.isValidJapaneseAnswer
import com.pguillen.japanesen5.vocabulary.model.isValidSpanishAnswer

data class VocabularyStudyQuestion(
	val vocabulary: Vocabulary,
	val direction: VocabularyStudyQuestionDirection,
)
	fun VocabularyStudyQuestion.isValidAnswer(answer: String): Boolean {
		return when (direction) {
			VocabularyStudyQuestionDirection.JAPANESE_TO_SPANISH ->
				vocabulary.isValidSpanishAnswer(answer)

			VocabularyStudyQuestionDirection.SPANISH_TO_JAPANESE ->
				vocabulary.isValidJapaneseAnswer(answer)
		}
	}
