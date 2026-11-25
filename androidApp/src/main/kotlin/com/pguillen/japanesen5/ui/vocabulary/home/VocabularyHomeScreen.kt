package com.pguillen.japanesen5.ui.vocabulary.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.clickable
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
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.pguillen.japanesen5.audio.JapaneseSpeech
import com.pguillen.japanesen5.vocabulary.study.model.VocabularyStudyJapaneseMode as JapaneseMode
import com.pguillen.japanesen5.vocabulary.study.model.VocabularyStudyQuestionCount as QuestionCount
import com.pguillen.japanesen5.vocabulary.study.model.VocabularyStudyDirection as StudyDirection
import com.pguillen.japanesen5.vocabulary.data.VocabularyData
import com.pguillen.japanesen5.vocabulary.model.Vocabulary
import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory

@Composable
fun VocabularyHomeScreen(
	onStartVocabularyStudy: (VocabularyCategory, QuestionCount, JapaneseMode, StudyDirection) -> Unit = { _, _, _, _ -> },
) {
	val categories = remember { VocabularyCategory.entries.toList() }
	var selectedCategory by remember { mutableStateOf<VocabularyCategory?>(null) }
	var studyCategory by remember { mutableStateOf<VocabularyCategory?>(null) }
	val context = LocalContext.current
	val speech = remember(context) { JapaneseSpeech(context) }

	DisposableEffect(speech) {
		onDispose { speech.shutdown() }
	}

	Scaffold { paddingValues ->
		Surface(Modifier.fillMaxSize().padding(paddingValues), color = MaterialTheme.colorScheme.background) {
			BoxWithConstraints(Modifier.fillMaxSize()) {
				val isWideScreen = maxWidth >= 900.dp
				if (isWideScreen) {
					WideHomeContent(
						categories,
						selectedCategory,
						{ selectedCategory = it },
						{ selectedCategory = null },
						{ studyCategory = it },
						speech::speak)
				}
				else if (selectedCategory == null) {
					CategoryList(
						categories,
						null,
						{ selectedCategory = it },
						{ studyCategory = it },
						Modifier
							.fillMaxSize()
							.padding(horizontal = 16.dp, vertical = 24.dp),
						true
					)
				}
				else {
					VocabularyDetail(
						selectedCategory!!,
						{ selectedCategory = null },
						{ studyCategory = selectedCategory },
						Modifier.fillMaxSize().padding(16.dp),
						speech::speak
					)
				}

				studyCategory?.let { category ->
					VocabularyStudyConfigDialog(
						category,
						{ studyCategory = null }) { count, mode, direction ->
						studyCategory = null
						onStartVocabularyStudy(category, count, mode, direction)
					}
				}
			}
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
	onSpeakJapanese: (String) -> Unit,
) {
	Column(Modifier
		.fillMaxSize()
		.padding(32.dp)) {
		Text("Japanese Vocabulary", style = MaterialTheme.typography.headlineLarge)
		Spacer(Modifier.height(8.dp))
		Text(
			"Elige un tema",
			style = MaterialTheme.typography.titleMedium,
			color = MaterialTheme.colorScheme.onSurfaceVariant
		)
		Spacer(Modifier.height(24.dp))
		Row(
			Modifier
				.fillMaxSize()
				.widthIn(max = 1400.dp),
			horizontalArrangement = Arrangement.spacedBy(24.dp)
		) {
					CategoryList(
						categories = categories,
						selectedCategory = selectedCategory,
						onCategorySelected = onCategorySelected,
						onStudy = onStudy,
						modifier = Modifier.weight(0.4f).fillMaxHeight()
			)
			Box(Modifier.weight(0.6f)) {
				if (selectedCategory == null) {
					Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
						Text(
							"Selecciona un tema para ver su vocabulario",
							color = MaterialTheme.colorScheme.onSurfaceVariant
						)
					}
				}
				else {
					VocabularyDetail(
						selectedCategory,
						onCloseVocabulary,
						{ onStudy(selectedCategory) },
						Modifier.fillMaxSize(),
						onSpeakJapanese,
					)
				}
			}
		}
	}
}

@Composable
private fun CategoryList(
	categories: List<VocabularyCategory>,
	selectedCategory: VocabularyCategory?,
	onCategorySelected: (VocabularyCategory) -> Unit,
	onStudy: (VocabularyCategory) -> Unit,
	modifier: Modifier = Modifier,
	showHeader: Boolean = false
) {
	Column(modifier) {
		if (showHeader) {
			Text("Japanese Vocabulary", style = MaterialTheme.typography.headlineLarge)
			Text(
				"Elige un tema",
				style = MaterialTheme.typography.titleMedium,
				color = MaterialTheme.colorScheme.onSurfaceVariant,
				modifier = Modifier.padding(top = 8.dp, bottom = 24.dp)
			)
		}
		LazyColumn(Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
			items(categories, key = { it.name }) { category ->
				CategoryCard(
					category,
					category == selectedCategory,
					{ onCategorySelected(category) },
					{ onStudy(category) }
				)
			}
		}
	}
}

@Composable
private fun CategoryCard(
	category: VocabularyCategory,
	isSelected: Boolean,
	onClick: () -> Unit,
	onStudy: () -> Unit,
) {
	Card(
		onClick = onClick,
		modifier = Modifier.fillMaxWidth(),
		colors = CardDefaults.cardColors(containerColor = if (isSelected) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surfaceContainer),
	) {
		Row(
			Modifier
				.fillMaxWidth()
				.padding(20.dp),
			horizontalArrangement = Arrangement.SpaceBetween,
			verticalAlignment = Alignment.CenterVertically,
		) {
			Column(Modifier.weight(1f)) {
				Text(category.title, style = MaterialTheme.typography.titleLarge)
				Text(
					category.japaneseTitle,
					style = MaterialTheme.typography.titleMedium,
					color = MaterialTheme.colorScheme.onSurfaceVariant
				)
				Text(
					"${VocabularyData.getByCategory(category).size} palabras",
					style = MaterialTheme.typography.bodyMedium,
					color = MaterialTheme.colorScheme.onSurfaceVariant
				)
			}
			Button(onClick = onStudy) { Text("Estudiar") }
		}
	}
}

@Composable
private fun VocabularyDetail(
	category: VocabularyCategory,
	onClose: () -> Unit,
	onStudy: () -> Unit,
	modifier: Modifier = Modifier,
	onSpeakJapanese: (String) -> Unit,
) {
	val vocabulary = remember(category) { VocabularyData.getByCategory(category) }
	Card(modifier) {
		Column(Modifier.fillMaxSize()) {
			Row(
				Modifier
					.fillMaxWidth()
					.padding(horizontal = 20.dp, vertical = 16.dp),
				horizontalArrangement = Arrangement.SpaceBetween,
				verticalAlignment = Alignment.Top
			) {
				Column(Modifier.weight(1f)) {
					Text(category.title, style = MaterialTheme.typography.headlineSmall)
					Text(category.japaneseTitle, style = MaterialTheme.typography.titleLarge)
					Text(
						"${vocabulary.size} palabras",
						style = MaterialTheme.typography.bodyMedium,
						color = MaterialTheme.colorScheme.onSurfaceVariant
					)
				}
				IconButton(onClick = onClose) { Text("×") }
			}
			Button(
				onClick = onStudy,
				modifier = Modifier
					.align(Alignment.End)
					.padding(horizontal = 20.dp)
			) { Text("Estudiar") }
			HorizontalDivider(Modifier.padding(top = 16.dp))
			LazyColumn {
				items(vocabulary, key = { it.id }) { word ->
					VocabularyRow(word, onSpeakJapanese)
					HorizontalDivider()
				}
			}
		}
	}
}

@Composable
private fun VocabularyRow(vocabulary: Vocabulary, onSpeakJapanese: (String) -> Unit) {
	Column(
		Modifier
			.fillMaxWidth()
			.padding(horizontal = 20.dp, vertical = 14.dp)
			.clickable { onSpeakJapanese(vocabulary.kana) },
	) {
		Text(vocabulary.meanings.first(), style = MaterialTheme.typography.titleMedium)
		Spacer(Modifier.height(4.dp))
		Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
			Text(vocabulary.kana, style = MaterialTheme.typography.bodyLarge)
			vocabulary.kanji?.let {
				Text(
					it,
					style = MaterialTheme.typography.bodyLarge,
					color = MaterialTheme.colorScheme.onSurfaceVariant
				)
			}
		}
		vocabulary.context?.let {
			Text(
				it,
				style = MaterialTheme.typography.bodySmall,
				color = MaterialTheme.colorScheme.onSurfaceVariant
			)
		}
	}
}

@Composable
private fun VocabularyStudyConfigDialog(
	category: VocabularyCategory,
	onDismiss: () -> Unit,
	onStartVocabularyStudy: (QuestionCount, JapaneseMode, StudyDirection) -> Unit
) {
	val vocabularyCount = remember(category) { VocabularyData.getByCategory(category).size }
	var questionCount by remember(category) { mutableStateOf(if (vocabularyCount >= 10) QuestionCount.TEN else QuestionCount.ALL) }
	var japaneseMode by remember(category) { mutableStateOf(JapaneseMode.KANJI) }
	var direction by remember(category) { mutableStateOf(StudyDirection.MIXED) }

	Dialog(onDismissRequest = onDismiss) {
		Surface(Modifier.fillMaxWidth(), shape = RoundedCornerShape(20.dp), tonalElevation = 6.dp) {
			Column(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(20.dp)) {
				Text("Estudiar ${category.title}", style = MaterialTheme.typography.headlineSmall)
				Text(
					"${category.japaneseTitle} · $vocabularyCount palabras",
					color = MaterialTheme.colorScheme.onSurfaceVariant
				)
				ConfigSection("Número de preguntas") {
					QuestionCount.entries.forEach { option ->
						val optionValue = option.value
						FilterChip(
							selected = questionCount == option,
							enabled = optionValue == null || optionValue <= vocabularyCount,
							onClick = { questionCount = option },
							label = { Text(option.label(vocabularyCount)) })
					}
				}
				ConfigSection("Escritura japonesa") {
					FilterChip(
						selected = japaneseMode == JapaneseMode.KANA_ONLY,
						onClick = { japaneseMode = JapaneseMode.KANA_ONLY },
						label = { Text("Solo kana") })
					FilterChip(
						selected = japaneseMode == JapaneseMode.KANJI,
						onClick = { japaneseMode = JapaneseMode.KANJI },
						label = { Text("Incluir kanji") })
				}
				ConfigSection("Dirección") {
					FilterChip(
						selected = direction == StudyDirection.SPANISH_TO_JAPANESE,
						onClick = { direction = StudyDirection.SPANISH_TO_JAPANESE },
						label = { Text("Español → Japonés") })
					FilterChip(
						selected = direction == StudyDirection.JAPANESE_TO_SPANISH,
						onClick = { direction = StudyDirection.JAPANESE_TO_SPANISH },
						label = { Text("Japonés → Español") })
					FilterChip(
						selected = direction == StudyDirection.MIXED,
						onClick = { direction = StudyDirection.MIXED },
						label = { Text("Mixto") })
				}
				Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
					TextButton(onClick = onDismiss) { Text("Cancelar") }
					Button(onClick = {
						onStartVocabularyStudy(
							questionCount,
							japaneseMode,
							direction
						)
					}) { Text("Empezar") }
				}
			}
		}
	}
}

@Composable
private fun ConfigSection(title: String, content: @Composable RowScope.() -> Unit) {
	Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
		Text(title, style = MaterialTheme.typography.titleMedium)
		Row(horizontalArrangement = Arrangement.spacedBy(8.dp), content = content)
	}
}

private fun QuestionCount.label(vocabularyCount: Int): String = when (this) {
	QuestionCount.TEN -> "10"
	QuestionCount.TWENTY -> "20"
	QuestionCount.THIRTY -> "30"
	QuestionCount.ALL -> "Todas ($vocabularyCount)"
}
