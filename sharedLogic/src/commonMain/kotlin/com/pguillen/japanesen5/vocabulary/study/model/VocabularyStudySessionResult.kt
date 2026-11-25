package com.pguillen.japanesen5.vocabulary.study.model

import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory

data class VocabularyStudySessionResult(
	val category: VocabularyCategory,
	val questions: List<VocabularyStudyQuestionResult>,
) {
	val correctAnswers: Int
		get() = questions.count { it.isFirstTryCorrect }

}
