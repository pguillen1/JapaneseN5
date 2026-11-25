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
import com.pguillen.japanesen5.ui.navigation.WebRoutes
import com.pguillen.japanesen5.ui.study.StudyScreen
import com.pguillen.japanesen5.ui.study.StudyViewModel
import com.pguillen.japanesen5.ui.theme.AppTheme

@Composable
fun App() {
	AppTheme {
		val navController = rememberNavController()

		NavHost(
			navController = navController,
			startDestination = WebRoutes.HOME,
		) {
			composable(WebRoutes.HOME) {
				HomeScreen(
					onStartStudy = {
							category,
							questionCount,
							japaneseMode,
							direction,
						->

						navController.navigate(
							WebRoutes.study(
								category = category,
								questionCount = questionCount,
								japaneseMode = japaneseMode,
								direction = direction,
							)
						)
					},
				)
			}

			composable(
				route = WebRoutes.STUDY,
				arguments = listOf(
					navArgument(WebRoutes.CATEGORY) {
						type = NavType.StringType
					},
					navArgument(WebRoutes.QUESTION_COUNT) {
						type = NavType.StringType
					},
					navArgument(WebRoutes.JAPANESE_MODE) {
						type = NavType.StringType
					},
					navArgument(WebRoutes.DIRECTION) {
						type = NavType.StringType
					},
				),
			) { backStackEntry ->

				val viewModel = viewModel {
					StudyViewModel(
						savedStateHandle = backStackEntry.savedStateHandle,
					)
				}

				val uiState by viewModel.uiState.collectAsStateWithLifecycle()

				StudyScreen(
					uiState = uiState,
					onAnswerChange = viewModel::onAnswerChange,
					onCheckAnswer = viewModel::checkAnswer,
					onRevealAnswer = viewModel::revealAnswer,
					onBack = {
						navController.popBackStack()
					},
				)
			}
		}
	}
}
