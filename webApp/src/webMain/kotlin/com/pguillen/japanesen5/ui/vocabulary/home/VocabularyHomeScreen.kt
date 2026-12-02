package com.pguillen.japanesen5.ui.vocabulary.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.pguillen.japanesen5.audio.speakJapanese
import com.pguillen.japanesen5.vocabulary.study.model.VocabularyStudyJapaneseMode as JapaneseMode
import com.pguillen.japanesen5.vocabulary.study.model.VocabularyStudyQuestionCount as QuestionCount
import com.pguillen.japanesen5.vocabulary.study.model.VocabularyStudyDirection as StudyDirection
import com.pguillen.japanesen5.vocabulary.data.VocabularyData
import com.pguillen.japanesen5.vocabulary.model.Vocabulary
import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory

@Composable
fun VocabularyHomeScreen(
	onStartVocabularyStudy: (VocabularyCategory, QuestionCount, JapaneseMode, StudyDirection) -> Unit,
	modifier: Modifier = Modifier,
) {
	var selectedCategory by remember {
		mutableStateOf<VocabularyCategory?>(null)
	}

	val categories = remember {
		VocabularyCategory.entries.toList()
	}

	var studyCategory by remember {
		mutableStateOf<VocabularyCategory?>(null)
	}

	BoxWithConstraints(
		modifier = modifier.fillMaxSize(),
	) {
		val isWideScreen = maxWidth >= 900.dp

		if (isWideScreen) {
			WideHomeContent(
				categories = categories,
				selectedCategory = selectedCategory,
				onCategorySelected = {
					selectedCategory = it
				},
				onCloseVocabulary = {
					selectedCategory = null
				},
				onStudy = { studyCategory = it },
			)
		}
		else {
			CompactHomeContent(
				categories = categories,
				selectedCategory = selectedCategory,
				onCategorySelected = {
					selectedCategory = it
				},
				onCloseVocabulary = {
					selectedCategory = null
				},
				onStudy = { studyCategory = it },
			)
		}
		studyCategory?.let { category ->
			VocabularyStudyConfigDialog(
				category = category,
				onDismiss = {
					studyCategory = null
				},
				onStartVocabularyStudy = { questionCount, japaneseMode, studyDirection ->
					onStartVocabularyStudy(category, questionCount, japaneseMode, studyDirection)
					studyCategory = null
				},
			)
		}
	}
}

@Composable
private fun WideHomeContent(
	categories: List<VocabularyCategory>,
	selectedCategory: VocabularyCategory?,
	onCategorySelected: (VocabularyCategory) -> Unit,
	onCloseVocabulary: () -> Unit,
	onStudy: (VocabularyCategory) -> Unit,
) {
	Column(
		modifier = Modifier
			.fillMaxSize()
			.padding(32.dp),
	) {
		Text(
			text = "Japanese Vocabulary",
			style = MaterialTheme.typography.headlineLarge,
		)

		Spacer(Modifier.height(8.dp))

		Text(
			text = "Elige un tema",
			style = MaterialTheme.typography.titleMedium,
			color = MaterialTheme.colorScheme.onSurfaceVariant,
		)

		Spacer(Modifier.height(24.dp))

		Row(
			modifier = Modifier
				.fillMaxSize()
				.widthIn(max = 1400.dp),
			horizontalArrangement = Arrangement.spacedBy(24.dp),
		) {
			CategoriesPanel(
				categories = categories,
				selectedCategory = selectedCategory,
				onCategorySelected = onCategorySelected,
				onStudy = onStudy,
				modifier = Modifier.weight(0.4f),
			)

			Box(
				modifier = Modifier.weight(0.6f),
			) {
				if (selectedCategory == null) {
					EmptyVocabularyPanel()
				}
				else {
					VocabularyPanel(
						category = selectedCategory,
						onClose = onCloseVocabulary,
						onStudy = {
							onStudy(selectedCategory)
						},
						modifier = Modifier.fillMaxSize(),
					)
				}
			}
		}
	}
}

@Composable
fun CategoriesPanel(
	categories: List<VocabularyCategory>,
	selectedCategory: VocabularyCategory?,
	onCategorySelected: (VocabularyCategory) -> Unit,
	onStudy: (VocabularyCategory) -> Unit,
	modifier: Modifier = Modifier,
) {
	LazyColumn(
		modifier = modifier.fillMaxHeight(),
		verticalArrangement = Arrangement.spacedBy(12.dp),
	) {
		items(
			items = categories,
			key = { it.name },
		) { category ->
			CategoryCard(
				category = category,
				isSelected = category == selectedCategory,
				wordCount = VocabularyData.getByCategory(category).size,
				onClick = {
					onCategorySelected(category)
				},
				onStudy = {
					onStudy(category)
				},
			)
		}
	}
}

@Composable
fun CategoryCard(
	category: VocabularyCategory,
	isSelected: Boolean,
	wordCount: Int,
	onClick: () -> Unit,
	onStudy: () -> Unit,
) {
	Card(
		onClick = onClick,
		modifier = Modifier.fillMaxWidth(),
		colors = CardDefaults.cardColors(
			containerColor = if (isSelected) {
				MaterialTheme.colorScheme.secondaryContainer
			}
			else {
				MaterialTheme.colorScheme.surfaceContainer
			},
		),
	) {
		Column(
			modifier = Modifier.padding(20.dp),
		) {
			Row(
				modifier = Modifier.fillMaxWidth(),
				horizontalArrangement = Arrangement.SpaceBetween,
				verticalAlignment = Alignment.Top,
			) {
				Column(
					modifier = Modifier
						.weight(1f)
						.padding(end = 12.dp),
				) {
					Text(
						text = category.title,
						style = MaterialTheme.typography.titleLarge,
					)

					Text(
						text = category.japaneseTitle,
						style = MaterialTheme.typography.titleMedium,
						color = MaterialTheme.colorScheme.onSurfaceVariant,
					)

					Spacer(Modifier.height(4.dp))

					Text(
						text = "$wordCount palabras",
						style = MaterialTheme.typography.bodyMedium,
						color = MaterialTheme.colorScheme.onSurfaceVariant,
					)
				}

				Button(
					onClick = onStudy,
				) {
					Text("Estudiar")
				}
			}
		}
	}
}

@Composable
fun VocabularyPanel(
	category: VocabularyCategory,
	onClose: () -> Unit,
	onStudy: () -> Unit,
	modifier: Modifier = Modifier,
) {
	val vocabulary = remember(category) {
		VocabularyData.getByCategory(category)
	}

	Card(
		modifier = modifier,
	) {
		Column(
			modifier = Modifier.fillMaxSize(),
		) {
			VocabularyPanelHeader(
				category = category,
				wordCount = vocabulary.size,
				onClose = onClose,
				onStudy = onStudy,
			)

			HorizontalDivider()

			LazyColumn(
				modifier = Modifier
					.fillMaxWidth()
					.weight(1f),
			) {
				items(
					items = vocabulary,
					key = { it.id },
				) { word ->
					VocabularyRow(
						vocabulary = word,
					)

					HorizontalDivider()
				}
			}
		}
	}
}

@Composable
private fun VocabularyPanelHeader(
	category: VocabularyCategory,
	wordCount: Int,
	onClose: () -> Unit,
	onStudy: () -> Unit,
) {
	Column(
		modifier = Modifier
			.fillMaxWidth()
			.padding(20.dp),
	) {
		Row(
			modifier = Modifier.fillMaxWidth(),
			horizontalArrangement = Arrangement.SpaceBetween,
			verticalAlignment = Alignment.Top,
		) {
			Column(
				modifier = Modifier
					.weight(1f)
					.padding(end = 12.dp),
			) {
				Text(
					text = category.title,
					style = MaterialTheme.typography.headlineSmall,
				)

				Text(
					text = category.japaneseTitle,
					style = MaterialTheme.typography.titleLarge,
					color = MaterialTheme.colorScheme.onSurfaceVariant,
				)

				Text(
					text = "$wordCount palabras",
					style = MaterialTheme.typography.bodyMedium,
					color = MaterialTheme.colorScheme.onSurfaceVariant,
				)
			}

			IconButton(
				onClick = onClose,
			) {
				Text(
					text = "×",
					style = MaterialTheme.typography.headlineSmall,
				)
			}
		}

		Spacer(Modifier.height(12.dp))

		Button(
			onClick = onStudy,
			modifier = Modifier.align(Alignment.End),
		) {
			Text("Estudiar")
		}
	}
}

@Composable
fun VocabularyRow(
	vocabulary: Vocabulary,
) {
	Column(
		modifier = Modifier
			.fillMaxWidth()
			.padding(
				horizontal = 20.dp,
				vertical = 14.dp,
			)
			.clickable { speakJapanese(vocabulary.kana) },
	) {
		Text(
			text = vocabulary.meanings.first(),
			style = MaterialTheme.typography.titleMedium,
		)

		Spacer(Modifier.height(4.dp))

		Row(
			horizontalArrangement = Arrangement.spacedBy(16.dp),
		) {
			Text(
				text = vocabulary.kana,
				style = MaterialTheme.typography.bodyLarge,
			)

			vocabulary.kanji?.let { kanji ->
				Text(
					text = kanji,
					style = MaterialTheme.typography.bodyLarge,
					color = MaterialTheme.colorScheme.onSurfaceVariant,
				)
			}
		}

		vocabulary.context?.let { context ->
			Spacer(Modifier.height(4.dp))

			Text(
				text = context,
				style = MaterialTheme.typography.bodySmall,
				color = MaterialTheme.colorScheme.onSurfaceVariant,
			)
		}
	}
}

@Composable
private fun EmptyVocabularyPanel() {
	Box(
		modifier = Modifier.fillMaxSize(),
		contentAlignment = Alignment.Center,
	) {
		Text(
			text = "Selecciona un tema para ver su vocabulario",
			style = MaterialTheme.typography.bodyLarge,
			color = MaterialTheme.colorScheme.onSurfaceVariant,
		)
	}
}

@Composable
private fun CompactHomeContent(
	categories: List<VocabularyCategory>,
	selectedCategory: VocabularyCategory?,
	onCategorySelected: (VocabularyCategory) -> Unit,
	onCloseVocabulary: () -> Unit,
	onStudy: (VocabularyCategory) -> Unit,
) {
	if (selectedCategory != null) {
		VocabularyPanel(
			category = selectedCategory,
			onClose = onCloseVocabulary,
			onStudy = {
				onStudy(selectedCategory)
			},
			modifier = Modifier
				.fillMaxSize()
				.padding(16.dp),
		)
	}
	else {
		Column(
			modifier = Modifier
				.fillMaxSize()
				.padding(16.dp),
		) {
			Text(
				text = "Japanese Vocabulary",
				style = MaterialTheme.typography.headlineLarge,
			)

			Spacer(Modifier.height(8.dp))

			Text(
				text = "Elige un tema",
				style = MaterialTheme.typography.titleMedium,
			)

			Spacer(Modifier.height(24.dp))

			CategoriesPanel(
				categories = categories,
				selectedCategory = null,
				onCategorySelected = onCategorySelected,
				onStudy = onStudy,
				modifier = Modifier.fillMaxSize(),
			)
		}
	}
}

@Composable
fun VocabularyStudyConfigDialog(
	category: VocabularyCategory,
	onDismiss: () -> Unit,
	onStartVocabularyStudy: (QuestionCount, JapaneseMode, StudyDirection) -> Unit,
) {
	val vocabularyCount = remember(category) {
		VocabularyData.getByCategory(category).size
	}

	var questionCount by remember(category) {
		mutableStateOf(
			if (vocabularyCount >= 10) {
				QuestionCount.TEN
			}
			else {
				QuestionCount.ALL
			}
		)
	}

	var japaneseMode by remember(category) {
		mutableStateOf(JapaneseMode.KANJI)
	}

	var direction by remember(category) {
		mutableStateOf(StudyDirection.MIXED)
	}

	Dialog(
		onDismissRequest = onDismiss,
	) {
		Surface(
			modifier = Modifier
				.widthIn(max = 520.dp)
				.fillMaxWidth(),
			shape = RoundedCornerShape(20.dp),
			tonalElevation = 6.dp,
		) {
			Column(
				modifier = Modifier.padding(24.dp),
				verticalArrangement = Arrangement.spacedBy(24.dp),
			) {
				Column {
					Text(
						text = "Estudiar ${category.title}",
						style = MaterialTheme.typography.headlineSmall,
					)

					Text(
						text = "${category.japaneseTitle} · $vocabularyCount palabras",
						style = MaterialTheme.typography.bodyMedium,
						color = MaterialTheme.colorScheme.onSurfaceVariant,
					)
				}

				QuestionCountConfig(
					vocabularyCount = vocabularyCount,
					selected = questionCount,
					onSelected = {
						questionCount = it
					},
				)

				JapaneseModeConfig(
					selected = japaneseMode,
					onSelected = {
						japaneseMode = it
					},
				)

				StudyDirectionConfig(
					selected = direction,
					onSelected = {
						direction = it
					},
				)

				Row(
					modifier = Modifier.fillMaxWidth(),
					horizontalArrangement = Arrangement.End,
				) {
					TextButton(
						onClick = onDismiss,
					) {
						Text("Cancelar")
					}

					Spacer(Modifier.width(8.dp))

					Button(
						onClick = {
							onStartVocabularyStudy(
								questionCount, japaneseMode, direction
							)
						},
					) {
						Text("Empezar")
					}
				}
			}
		}
	}
}

@Composable
private fun QuestionCountConfig(
	vocabularyCount: Int,
	selected: QuestionCount,
	onSelected: (QuestionCount) -> Unit,
) {
	Column(
		verticalArrangement = Arrangement.spacedBy(8.dp),
	) {
		Text(
			text = "Número de preguntas",
			style = MaterialTheme.typography.titleMedium,
		)

		FlowRow(
			horizontalArrangement = Arrangement.spacedBy(8.dp),
			verticalArrangement = Arrangement.spacedBy(8.dp),
		) {
			QuestionCount.entries.forEach { option ->
				val enabled =
					option.value == null ||
							option.value!! <= vocabularyCount

				FilterChip(
					selected = selected == option,
					enabled = enabled,
					onClick = {
						onSelected(option)
					},
					label = {
						Text(
							when (option) {
								QuestionCount.TEN -> "10"
								QuestionCount.TWENTY -> "20"
								QuestionCount.THIRTY -> "30"
								QuestionCount.ALL -> "Todas ($vocabularyCount)"
							}
						)
					},
				)
			}
		}
	}
}

@Composable
private fun JapaneseModeConfig(
	selected: JapaneseMode,
	onSelected: (JapaneseMode) -> Unit,
) {
	Column(
		verticalArrangement = Arrangement.spacedBy(8.dp),
	) {
		Text(
			text = "Escritura japonesa",
			style = MaterialTheme.typography.titleMedium,
		)

		FlowRow(
			horizontalArrangement = Arrangement.spacedBy(8.dp),
			verticalArrangement = Arrangement.spacedBy(8.dp),
		) {
			FilterChip(
				selected = selected == JapaneseMode.KANA_ONLY,
				onClick = {
					onSelected(JapaneseMode.KANA_ONLY)
				},
				label = {
					Text("Solo kana")
				},
			)

			FilterChip(
				selected = selected == JapaneseMode.KANJI,
				onClick = {
					onSelected(JapaneseMode.KANJI)
				},
				label = {
					Text("Incluir kanji")
				},
			)
		}
	}
}

@Composable
private fun StudyDirectionConfig(
	selected: StudyDirection,
	onSelected: (StudyDirection) -> Unit,
) {
	Column(
		verticalArrangement = Arrangement.spacedBy(8.dp),
	) {
		Text(
			text = "Dirección",
			style = MaterialTheme.typography.titleMedium,
		)

		FlowRow(
			horizontalArrangement = Arrangement.spacedBy(8.dp),
			verticalArrangement = Arrangement.spacedBy(8.dp),
		) {
			FilterChip(
				selected = selected == StudyDirection.SPANISH_TO_JAPANESE,
				onClick = {
					onSelected(StudyDirection.SPANISH_TO_JAPANESE)
				},
				label = {
					Text("Español → Japonés")
				},
			)

			FilterChip(
				selected = selected == StudyDirection.JAPANESE_TO_SPANISH,
				onClick = {
					onSelected(StudyDirection.JAPANESE_TO_SPANISH)
				},
				label = {
					Text("Japonés → Español")
				},
			)

			FilterChip(
				selected = selected == StudyDirection.MIXED,
				onClick = {
					onSelected(StudyDirection.MIXED)
				},
				label = {
					Text("Mixto")
				},
			)
		}
	}
}
