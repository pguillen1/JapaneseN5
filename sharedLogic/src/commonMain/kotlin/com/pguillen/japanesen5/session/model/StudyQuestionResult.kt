package com.pguillen.japanesen5.session.model

data class StudyQuestionResult(
	val question: StudyQuestion,
	val attempts: Int,
)
val StudyQuestionResult.isFirstTryCorrect: Boolean
	get() = attempts == 1