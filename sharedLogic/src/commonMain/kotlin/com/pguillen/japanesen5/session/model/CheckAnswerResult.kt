package com.pguillen.japanesen5.session.model

sealed interface CheckAnswerResult {

	data object Incorrect : CheckAnswerResult

	data object Correct : CheckAnswerResult

	data class Finished(
		val result: StudySessionResult,
	) : CheckAnswerResult
}