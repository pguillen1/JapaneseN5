package com.pguillen.japanesen5.vocabulary.study.model

data class VocabularyStudyQuestionResult(
	val question: VocabularyStudyQuestion,
	val attempts: Int,
)
val VocabularyStudyQuestionResult.isFirstTryCorrect: Boolean
	get() = attempts == 1
