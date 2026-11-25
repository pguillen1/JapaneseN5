package com.pguillen.japanesen5.ui.study

import com.pguillen.japanesen5.session.model.JapaneseMode
import com.pguillen.japanesen5.session.model.StudyQuestion
import com.pguillen.japanesen5.session.model.StudySessionResult
import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory

data class StudyUiState(
    val category: VocabularyCategory,
    val japaneseMode: JapaneseMode,
    val currentQuestion: StudyQuestion,
    val currentQuestionNumber: Int,
    val totalQuestions: Int,
    val answer: String = "",
    val isAnswerError: Boolean = false,
    val showAnswer: Boolean = false,
    val result: StudySessionResult? = null,
)
