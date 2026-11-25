package com.pguillen.japanesen5.ui.study

import androidx.lifecycle.ViewModel
import androidx.lifecycle.SavedStateHandle
import com.pguillen.japanesen5.session.CreateStudySession
import com.pguillen.japanesen5.session.StudySessionRunner
import com.pguillen.japanesen5.session.model.CheckAnswerResult
import com.pguillen.japanesen5.session.model.StudySessionConfig
import com.pguillen.japanesen5.session.model.JapaneseMode
import com.pguillen.japanesen5.session.model.QuestionCount
import com.pguillen.japanesen5.session.model.StudyDirection
import com.pguillen.japanesen5.session.model.QuestionDirection
import com.pguillen.japanesen5.ui.navigation.AndroidRoutes
import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class StudyViewModel(
    savedStateHandle: SavedStateHandle,
) : ViewModel() {
    private val category = VocabularyCategory.valueOf(
        checkNotNull(savedStateHandle.get<String>(AndroidRoutes.CATEGORY)),
    )
    private val questionCount = QuestionCount.valueOf(
        checkNotNull(savedStateHandle.get<String>(AndroidRoutes.QUESTION_COUNT)),
    )
    private val japaneseMode = JapaneseMode.valueOf(
        checkNotNull(savedStateHandle.get<String>(AndroidRoutes.JAPANESE_MODE)),
    )
    private val direction = StudyDirection.valueOf(
        checkNotNull(savedStateHandle.get<String>(AndroidRoutes.DIRECTION)),
    )
    private val config = StudySessionConfig(
        questionCount = questionCount,
        japaneseMode = japaneseMode,
        direction = direction,
    )

    private val runner = StudySessionRunner(
        session = CreateStudySession()(category = category, config = config),
    )

    private val _uiState = MutableStateFlow(
        StudyUiState(
            category = category,
            japaneseMode = config.japaneseMode,
            currentQuestion = runner.currentQuestion,
            currentQuestionNumber = runner.progress,
            totalQuestions = runner.totalQuestions,
        ),
    )
    val uiState = _uiState.asStateFlow()

    fun onAnswerChange(answer: String) {
        _uiState.update { it.copy(answer = answer, isAnswerError = false) }
    }

    fun checkAnswer() {
        val answer = _uiState.value.answer
        if (answer.isBlank()) return

        when (val result = runner.checkAnswer(answer)) {
            CheckAnswerResult.Incorrect -> _uiState.update {
                it.copy(isAnswerError = true, showAnswer = true)
            }
            CheckAnswerResult.Correct -> _uiState.update {
                it.copy(
                    currentQuestion = runner.currentQuestion,
                    currentQuestionNumber = runner.progress,
                    answer = "",
                    isAnswerError = false,
                    showAnswer = false,
                )
            }
            is CheckAnswerResult.Finished -> _uiState.update {
                it.copy(
                    answer = "",
                    isAnswerError = false,
                    showAnswer = false,
                    result = result.result,
                )
            }
        }
    }

    fun revealAnswer() {
        val question = _uiState.value.currentQuestion
        val answer = when (question.direction) {
            QuestionDirection.SPANISH_TO_JAPANESE ->
                if (japaneseMode == JapaneseMode.KANJI) {
                    question.vocabulary.kanji ?: question.vocabulary.kana
                } else {
                    question.vocabulary.kana
                }
            QuestionDirection.JAPANESE_TO_SPANISH -> question.vocabulary.meanings.first()
        }

        _uiState.update { it.copy(answer = answer, isAnswerError = false) }
    }
}
