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
import com.pguillen.japanesen5.ui.study.StudyScreen
import com.pguillen.japanesen5.ui.study.StudyViewModel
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
                    onStartStudy = { category, questionCount, japaneseMode, direction ->
                        navController.navigate(
                            AndroidRoutes.study(category, questionCount, japaneseMode, direction),
                        )
                    },
                )
            }
            composable(
                route = AndroidRoutes.STUDY,
                arguments = listOf(
                    navArgument(AndroidRoutes.CATEGORY) { type = NavType.StringType },
                    navArgument(AndroidRoutes.QUESTION_COUNT) { type = NavType.StringType },
                    navArgument(AndroidRoutes.JAPANESE_MODE) { type = NavType.StringType },
                    navArgument(AndroidRoutes.DIRECTION) { type = NavType.StringType },
                ),
            ) { backStackEntry ->
                val viewModel = viewModel<StudyViewModel> {
                    StudyViewModel(backStackEntry.savedStateHandle)
                }
                val uiState by viewModel.uiState.collectAsStateWithLifecycle()

                StudyScreen(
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
