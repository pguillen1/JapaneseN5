package com.pguillen.japanesen5.session

import com.pguillen.japanesen5.session.model.CheckAnswerResult
import com.pguillen.japanesen5.session.model.StudyQuestion
import com.pguillen.japanesen5.session.model.StudyQuestionResult
import com.pguillen.japanesen5.session.model.StudyRunnerState
import com.pguillen.japanesen5.session.model.StudySession
import com.pguillen.japanesen5.session.model.StudySessionResult
import com.pguillen.japanesen5.session.model.isValidAnswer

class StudySessionRunner(
	val session: StudySession,
) {

	var state = StudyRunnerState(
		currentQuestionIndex = 0,
		currentAttempts = 0,
		results = emptyList(),
	)
		private set

	val currentQuestion: StudyQuestion
		get() = session.questions[state.currentQuestionIndex]

	val progress: Int
		get() = state.currentQuestionIndex + 1

	val totalQuestions: Int
		get() = session.questions.size

	fun checkAnswer(answer: String): CheckAnswerResult {
		val attempts = state.currentAttempts + 1

		if (!currentQuestion.isValidAnswer(answer)) {
			state = state.copy(
				currentAttempts = attempts,
			)

			return CheckAnswerResult.Incorrect
		}

		val questionResult = StudyQuestionResult(
			question = currentQuestion,
			attempts = attempts,
		)

		val updatedResults = state.results + questionResult

		if (state.currentQuestionIndex == session.questions.lastIndex) {
			state = state.copy(
				currentAttempts = attempts,
				results = updatedResults,
			)

			return CheckAnswerResult.Finished(
				result = StudySessionResult(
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

		return CheckAnswerResult.Correct
	}
}