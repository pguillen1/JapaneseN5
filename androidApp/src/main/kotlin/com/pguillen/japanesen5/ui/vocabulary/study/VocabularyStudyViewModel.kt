package com.pguillen.japanesen5.ui.vocabulary.study

import androidx.lifecycle.ViewModel
import androidx.lifecycle.SavedStateHandle
import com.pguillen.japanesen5.vocabulary.study.CreateVocabularyStudySession
import com.pguillen.japanesen5.vocabulary.study.VocabularyStudySessionRunner
import com.pguillen.japanesen5.vocabulary.study.model.VocabularyStudyAnswerResult
import com.pguillen.japanesen5.vocabulary.study.model.VocabularyStudyJapaneseMode
import com.pguillen.japanesen5.vocabulary.study.model.VocabularyStudyQuestionCount
import com.pguillen.japanesen5.vocabulary.study.model.VocabularyStudyDirection
import com.pguillen.japanesen5.vocabulary.study.model.VocabularyStudyQuestionDirection
import com.pguillen.japanesen5.vocabulary.study.model.VocabularyStudySessionConfig
import com.pguillen.japanesen5.ui.navigation.AndroidRoutes
import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class VocabularyStudyViewModel(
    savedStateHandle: SavedStateHandle,
) : ViewModel() {
    private val category = VocabularyCategory.valueOf(
        checkNotNull(savedStateHandle.get<String>(AndroidRoutes.VOCABULARY_CATEGORY)),
    )
    private val questionCount = VocabularyStudyQuestionCount.valueOf(
        checkNotNull(savedStateHandle.get<String>(AndroidRoutes.VOCABULARY_QUESTION_COUNT)),
    )
    private val japaneseMode = VocabularyStudyJapaneseMode.valueOf(
        checkNotNull(savedStateHandle.get<String>(AndroidRoutes.VOCABULARY_JAPANESE_MODE)),
    )
    private val direction = VocabularyStudyDirection.valueOf(
        checkNotNull(savedStateHandle.get<String>(AndroidRoutes.VOCABULARY_STUDY_DIRECTION)),
    )
    private val config = VocabularyStudySessionConfig(
        questionCount = questionCount,
        japaneseMode = japaneseMode,
        direction = direction,
    )

    private val runner = VocabularyStudySessionRunner(
        session = CreateVocabularyStudySession()(category = category, config = config),
    )

    private val _uiState = MutableStateFlow(
		VocabularyStudyUiState(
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
            VocabularyStudyAnswerResult.Incorrect -> _uiState.update {
                it.copy(isAnswerError = true, showAnswer = true)
            }
            VocabularyStudyAnswerResult.Correct -> _uiState.update {
                it.copy(
                    currentQuestion = runner.currentQuestion,
                    currentQuestionNumber = runner.progress,
                    answer = "",
                    isAnswerError = false,
                    showAnswer = false,
                )
            }
            is VocabularyStudyAnswerResult.Finished -> _uiState.update {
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
            VocabularyStudyQuestionDirection.SPANISH_TO_JAPANESE ->
                if (japaneseMode == VocabularyStudyJapaneseMode.KANJI) {
                    question.vocabulary.kanji ?: question.vocabulary.kana
                } else {
                    question.vocabulary.kana
                }
            VocabularyStudyQuestionDirection.JAPANESE_TO_SPANISH -> question.vocabulary.meanings.first()
        }

        _uiState.update { it.copy(answer = answer, isAnswerError = false) }
    }
}
