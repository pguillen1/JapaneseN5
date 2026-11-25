package com.pguillen.japanesen5.vocabulary.study.model

sealed interface VocabularyStudyAnswerResult {

	data object Incorrect : VocabularyStudyAnswerResult

	data object Correct : VocabularyStudyAnswerResult

	data class Finished(
		val result: VocabularyStudySessionResult,
	) : VocabularyStudyAnswerResult
}
