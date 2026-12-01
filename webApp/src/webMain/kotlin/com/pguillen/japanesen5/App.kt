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
import com.pguillen.japanesen5.ui.kanji.home.KanjiHomeScreen
import com.pguillen.japanesen5.ui.kanji.study.KanjiStudyScreen
import com.pguillen.japanesen5.ui.kanji.study.KanjiStudyViewModel
import com.pguillen.japanesen5.ui.vocabulary.home.VocabularyHomeScreen
import com.pguillen.japanesen5.ui.vocabulary.study.VocabularyStudyScreen
import com.pguillen.japanesen5.ui.vocabulary.study.VocabularyStudyViewModel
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
					vocabularyContent = { modifier ->
						VocabularyHomeScreen(
						onStartVocabularyStudy = {
							category,
							questionCount,
							japaneseMode,
							direction,
						->

						navController.navigate(
							WebRoutes.vocabularyStudy(
								category = category,
								questionCount = questionCount,
								japaneseMode = japaneseMode,
								direction = direction,
							)
						)
						},
						modifier = modifier,
					)
					},
					kanjiContent = { modifier ->
						KanjiHomeScreen(
							modifier = modifier,
							onStartKanjiStudy = { category ->
								navController.navigate(WebRoutes.kanjiStudy(category))
							},
						)
					},
				)
			}

			composable(
				route = WebRoutes.VOCABULARY_STUDY,
				arguments = listOf(
					navArgument(WebRoutes.VOCABULARY_CATEGORY) {
						type = NavType.StringType
					},
					navArgument(WebRoutes.VOCABULARY_QUESTION_COUNT) {
						type = NavType.StringType
					},
					navArgument(WebRoutes.VOCABULARY_JAPANESE_MODE) {
						type = NavType.StringType
					},
					navArgument(WebRoutes.VOCABULARY_STUDY_DIRECTION) {
						type = NavType.StringType
					},
				),
			) { backStackEntry ->

				val viewModel = viewModel {
					VocabularyStudyViewModel(
						savedStateHandle = backStackEntry.savedStateHandle,
					)
				}

				val uiState by viewModel.uiState.collectAsStateWithLifecycle()

				VocabularyStudyScreen(
					uiState = uiState,
					onAnswerChange = viewModel::onAnswerChange,
					onCheckAnswer = viewModel::checkAnswer,
					onRevealAnswer = viewModel::revealAnswer,
					onBack = {
						navController.popBackStack()
					},
				)
			}

			composable(
				route = WebRoutes.KANJI_STUDY,
				arguments = listOf(
					navArgument(WebRoutes.KANJI_CATEGORY) { type = NavType.StringType },
				),
			) { backStackEntry ->
				val viewModel = viewModel {
					KanjiStudyViewModel(backStackEntry.savedStateHandle)
				}
				val uiState by viewModel.uiState.collectAsStateWithLifecycle()

				KanjiStudyScreen(
					uiState = uiState,
					onUndo = viewModel::undoStroke,
					onClear = viewModel::clearDrawing,
					onToggleHint = viewModel::toggleHint,
					onCheck = viewModel::checkAnswer,
					onNextSolutionMode = viewModel::nextSolutionMode,
					onSkip = viewModel::skipKanji,
					onStrokeCompleted = viewModel::completeStroke,
					onExit = { navController.popBackStack() },
				)
			}
		}
	}
}
