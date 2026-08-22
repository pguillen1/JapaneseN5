package com.pguillen.japanesen5.ui.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.pguillen.japanesen5.ui.components.VocabularyCategoryCard
import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory

@Composable
fun HomeScreen(
	categories: List<VocabularyCategoryUi>,
	onViewVocabulary: (VocabularyCategory) -> Unit,
	onStudy: (VocabularyCategory) -> Unit,
) {
	Box(
		modifier = Modifier.fillMaxSize(),
		contentAlignment = Alignment.TopCenter,
	) {
		Column(
			modifier = Modifier
				.fillMaxWidth()
				.widthIn(max = 900.dp)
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
			)

			Spacer(Modifier.height(24.dp))

			categories.forEach { category ->
				VocabularyCategoryCard(
					title = category.title,
					japaneseTitle = category.japaneseTitle,
					wordCount = category.wordCount,
					onViewVocabulary = {
						onViewVocabulary(category.category)
					},
					onStudy = {
						onStudy(category.category)
					},
				)

				Spacer(Modifier.height(12.dp))
			}
		}
	}
}