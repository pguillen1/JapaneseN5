package com.pguillen.japanesen5.ui.vocabulary.study

import com.pguillen.japanesen5.vocabulary.study.model.VocabularyStudyJapaneseMode
import com.pguillen.japanesen5.vocabulary.study.model.VocabularyStudyQuestion
import com.pguillen.japanesen5.vocabulary.study.model.VocabularyStudySessionResult
import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory

data class VocabularyStudyUiState(
    val category: VocabularyCategory,
    val japaneseMode: VocabularyStudyJapaneseMode,
    val currentQuestion: VocabularyStudyQuestion,
    val currentQuestionNumber: Int,
    val totalQuestions: Int,
    val answer: String = "",
    val isAnswerError: Boolean = false,
    val showAnswer: Boolean = false,
    val result: VocabularyStudySessionResult? = null,
)
