package com.pguillen.japanesen5.vocabulary.study

import com.pguillen.japanesen5.vocabulary.study.model.VocabularyStudyAnswerResult
import com.pguillen.japanesen5.vocabulary.study.model.VocabularyStudyQuestion
import com.pguillen.japanesen5.vocabulary.study.model.VocabularyStudyQuestionResult
import com.pguillen.japanesen5.vocabulary.study.model.VocabularyStudyRunnerState
import com.pguillen.japanesen5.vocabulary.study.model.VocabularyStudySession
import com.pguillen.japanesen5.vocabulary.study.model.VocabularyStudySessionResult
import com.pguillen.japanesen5.vocabulary.study.model.isValidAnswer

class VocabularyStudySessionRunner(
	val session: VocabularyStudySession,
) {

	var state = VocabularyStudyRunnerState(
		currentQuestionIndex = 0,
		currentAttempts = 0,
		results = emptyList(),
	)
		private set

	val currentQuestion: VocabularyStudyQuestion
		get() = session.questions[state.currentQuestionIndex]

	val progress: Int
		get() = state.currentQuestionIndex + 1

	val totalQuestions: Int
		get() = session.questions.size

	fun checkAnswer(answer: String): VocabularyStudyAnswerResult {
		val attempts = state.currentAttempts + 1

		if (!currentQuestion.isValidAnswer(answer)) {
			state = state.copy(
				currentAttempts = attempts,
			)

			return VocabularyStudyAnswerResult.Incorrect
		}

		val questionResult = VocabularyStudyQuestionResult(
			question = currentQuestion,
			attempts = attempts,
		)

		val updatedResults = state.results + questionResult

		if (state.currentQuestionIndex == session.questions.lastIndex) {
			state = state.copy(
				currentAttempts = attempts,
				results = updatedResults,
			)

			return VocabularyStudyAnswerResult.Finished(
				result = VocabularyStudySessionResult(
					category = session.category,
					questions = updatedResults,
				),
			)
		}

		state = state.copy(
			currentQuestionIndex = state.currentQuestionIndex + 1,
			currentAttempts = 0,
			results = updatedResults,
		)

		return VocabularyStudyAnswerResult.Correct
	}
}
