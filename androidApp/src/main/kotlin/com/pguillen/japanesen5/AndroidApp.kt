package com.pguillen.japanesen5

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.pguillen.japanesen5.ui.home.HomeScreen
import com.pguillen.japanesen5.ui.navigation.AndroidRoutes
import com.pguillen.japanesen5.ui.vocabulary.home.VocabularyHomeScreen
import com.pguillen.japanesen5.ui.vocabulary.study.VocabularyStudyScreen
import com.pguillen.japanesen5.ui.vocabulary.study.VocabularyStudyViewModel
import com.pguillen.japanesen5.ui.theme.AppTheme

@Composable
fun AndroidApp() {
    AppTheme {
        val navController = rememberNavController()

        NavHost(
            navController = navController,
            startDestination = AndroidRoutes.HOME,
        ) {
            composable(AndroidRoutes.HOME) {
                HomeScreen(
                ) {
                    VocabularyHomeScreen(
                        onStartVocabularyStudy = { category, questionCount, japaneseMode, direction ->
                        navController.navigate(
                            AndroidRoutes.vocabularyStudy(category, questionCount, japaneseMode, direction),
                        )
                        },
                    )
                }
            }
            composable(
                route = AndroidRoutes.VOCABULARY_STUDY,
                arguments = listOf(
                    navArgument(AndroidRoutes.VOCABULARY_CATEGORY) { type = NavType.StringType },
                    navArgument(AndroidRoutes.VOCABULARY_QUESTION_COUNT) { type = NavType.StringType },
                    navArgument(AndroidRoutes.VOCABULARY_JAPANESE_MODE) { type = NavType.StringType },
                    navArgument(AndroidRoutes.VOCABULARY_STUDY_DIRECTION) { type = NavType.StringType },
                ),
            ) { backStackEntry ->
                val viewModel = viewModel<VocabularyStudyViewModel> {
                    VocabularyStudyViewModel(backStackEntry.savedStateHandle)
                }
                val uiState by viewModel.uiState.collectAsStateWithLifecycle()

                VocabularyStudyScreen(
                    uiState = uiState,
                    onAnswerChange = viewModel::onAnswerChange,
                    onCheckAnswer = viewModel::checkAnswer,
                    onRevealAnswer = viewModel::revealAnswer,
                    onBack = { navController.popBackStack() },
                )
            }
        }
    }
}
