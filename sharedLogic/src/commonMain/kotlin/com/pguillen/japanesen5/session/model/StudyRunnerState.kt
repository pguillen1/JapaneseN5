package com.pguillen.japanesen5.session.model

data class StudyRunnerState(
	val currentQuestionIndex: Int,
	val currentAttempts: Int,
	val results: List<StudyQuestionResult>,
) {
	val correctAnswers: Int
		get() = results.count { it.isFirstTryCorrect }
}