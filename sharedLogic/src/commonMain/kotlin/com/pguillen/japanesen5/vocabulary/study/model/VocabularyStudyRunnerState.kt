package com.pguillen.japanesen5.vocabulary.study.model

data class VocabularyStudyRunnerState(
	val currentQuestionIndex: Int,
	val currentAttempts: Int,
	val results: List<VocabularyStudyQuestionResult>,
)
