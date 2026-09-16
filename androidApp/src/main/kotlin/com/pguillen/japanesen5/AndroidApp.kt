package com.pguillen.japanesen5

import androidx.activity.compose.BackHandler
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.Composable
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.pguillen.japanesen5.ui.home.HomeScreen
import com.pguillen.japanesen5.ui.study.StudyScreen
import com.pguillen.japanesen5.ui.study.StudyViewModel
import com.pguillen.japanesen5.ui.theme.AppTheme
import com.pguillen.japanesen5.session.model.JapaneseMode
import com.pguillen.japanesen5.session.model.QuestionCount
import com.pguillen.japanesen5.session.model.StudyDirection
import com.pguillen.japanesen5.session.model.StudySessionConfig
import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory

@Composable
fun AndroidApp() {
    var isStudying by rememberSaveable { mutableStateOf(false) }
    var categoryName by rememberSaveable { mutableStateOf("") }
    var questionCountName by rememberSaveable { mutableStateOf("") }
    var japaneseModeName by rememberSaveable { mutableStateOf("") }
    var directionName by rememberSaveable { mutableStateOf("") }

    AppTheme {
        if (!isStudying) {
            HomeScreen(
                onStartStudy = { category, questionCount, japaneseMode, direction ->
                    categoryName = category.name
                    questionCountName = questionCount.name
                    japaneseModeName = japaneseMode.name
                    directionName = direction.name
                    isStudying = true
                },
            )
        } else {
            val category = VocabularyCategory.valueOf(categoryName)
            val config = StudySessionConfig(
                questionCount = QuestionCount.valueOf(questionCountName),
                japaneseMode = JapaneseMode.valueOf(japaneseModeName),
                direction = StudyDirection.valueOf(directionName),
            )
            val studyViewModel: StudyViewModel = viewModel(
                key = "study-${category.name}-${questionCountName}-${japaneseModeName}-${directionName}",
            ) {
                StudyViewModel(category, config)
            }
            val uiState by studyViewModel.uiState.collectAsStateWithLifecycle()

            BackHandler { isStudying = false }
            StudyScreen(
                uiState = uiState,
                onAnswerChange = studyViewModel::onAnswerChange,
                onCheckAnswer = studyViewModel::checkAnswer,
                onBack = { isStudying = false },
            )
        }
    }
}
