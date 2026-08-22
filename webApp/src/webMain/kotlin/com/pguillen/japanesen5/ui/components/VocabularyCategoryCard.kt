package com.pguillen.japanesen5.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun VocabularyCategoryCard(
	title: String,
	japaneseTitle: String,
	wordCount: Int,
	onViewVocabulary: () -> Unit,
	onStudy: () -> Unit,
) {
	Card(
		modifier = Modifier.fillMaxWidth(),
	) {
		Column(
			modifier = Modifier.padding(20.dp),
		) {
			Text(
				text = title,
				style = MaterialTheme.typography.titleLarge,
			)

			Text(
				text = japaneseTitle,
				style = MaterialTheme.typography.titleMedium,
			)

			Text(
				text = "$wordCount palabras",
				style = MaterialTheme.typography.bodyMedium,
			)

			Spacer(Modifier.height(16.dp))

			Row(
				modifier = Modifier.fillMaxWidth(),
				horizontalArrangement = Arrangement.End,
			) {
				TextButton(
					onClick = onViewVocabulary,
				) {
					Text("Ver vocabulario")
				}

				Spacer(Modifier.width(8.dp))

				Button(
					onClick = onStudy,
				) {
					Text("Estudiar")
				}
			}
		}
	}
}