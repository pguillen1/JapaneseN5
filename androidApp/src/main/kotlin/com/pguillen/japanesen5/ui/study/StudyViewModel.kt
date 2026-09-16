package com.pguillen.japanesen5.ui.study

import androidx.lifecycle.ViewModel
import com.pguillen.japanesen5.session.CreateStudySession
import com.pguillen.japanesen5.session.StudySessionRunner
import com.pguillen.japanesen5.session.model.CheckAnswerResult
import com.pguillen.japanesen5.session.model.StudySessionConfig
import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class StudyViewModel(
    private val category: VocabularyCategory,
    private val config: StudySessionConfig,
) : ViewModel() {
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
            CheckAnswerResult.Incorrect -> _uiState.update { it.copy(isAnswerError = true) }
            CheckAnswerResult.Correct -> _uiState.update {
                it.copy(
                    currentQuestion = runner.currentQuestion,
                    currentQuestionNumber = runner.progress,
                    answer = "",
                    isAnswerError = false,
                )
            }
            is CheckAnswerResult.Finished -> _uiState.update {
                it.copy(answer = "", isAnswerError = false, result = result.result)
            }
        }
    }
}
