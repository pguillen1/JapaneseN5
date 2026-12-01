package com.pguillen.japanesen5.ui.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

private enum class HomeSection {
	VOCABULARY,
	KANJI,
}

@Composable
fun HomeScreen(
	vocabularyContent: @Composable (Modifier) -> Unit,
	kanjiContent: @Composable (Modifier) -> Unit,
) {
	var selectedSectionName by rememberSaveable { mutableStateOf(HomeSection.VOCABULARY.name) }
	val selectedSection = HomeSection.entries.firstOrNull { it.name == selectedSectionName }
		?: HomeSection.VOCABULARY

	Column(Modifier.fillMaxSize()) {
		SingleChoiceSegmentedButtonRow(
			modifier = Modifier
				.fillMaxWidth()
				.padding(horizontal = 16.dp, vertical = 12.dp),
		) {
			HomeSection.entries.forEachIndexed { index, section ->
				SegmentedButton(
					selected = selectedSection == section,
					onClick = { selectedSectionName = section.name },
					shape = SegmentedButtonDefaults.itemShape(index, HomeSection.entries.size),
					label = { Text(if (section == HomeSection.VOCABULARY) "Vocabulario" else "Kanji") },
				)
			}
		}

		when (selectedSection) {
			HomeSection.VOCABULARY -> vocabularyContent(Modifier.weight(1f))
			HomeSection.KANJI -> kanjiContent(Modifier.weight(1f))
		}
	}
}
