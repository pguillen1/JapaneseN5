package com.pguillen.japanesen5.session.model

import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory

data class StudySessionResult(
	val category: VocabularyCategory,
	val questions: List<StudyQuestionResult>,
) {
	val correctAnswers: Int
		get() = questions.count { it.isFirstTryCorrect }

	val wrongAnswers: Int
		get() = questions.size - correctAnswers
}
