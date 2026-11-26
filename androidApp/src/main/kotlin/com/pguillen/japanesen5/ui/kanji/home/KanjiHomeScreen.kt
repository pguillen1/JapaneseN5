package com.pguillen.japanesen5.ui.kanji.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.pguillen.japanesen5.kanji.data.KanjiData
import com.pguillen.japanesen5.kanji.model.Kanji
import com.pguillen.japanesen5.kanji.model.KanjiCategory

@Composable
fun KanjiHomeScreen(
    modifier: Modifier = Modifier,
    onStartKanjiStudy: (KanjiCategory) -> Unit = {},
) {
    val categories = remember {
        KanjiCategory.entries.filter { KanjiData.getByCategory(it).isNotEmpty() }
    }
    var selectedCategory by remember { mutableStateOf<KanjiCategory?>(null) }

    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background,
    ) {
        BoxWithConstraints(Modifier.fillMaxSize()) {
            if (maxWidth >= 900.dp) {
                WideKanjiContent(
                    categories = categories,
                    selectedCategory = selectedCategory,
                    onCategorySelected = { selectedCategory = it },
                    onCloseCategory = { selectedCategory = null },
                    onStartKanjiStudy = onStartKanjiStudy,
                )
            } else {
                CompactKanjiContent(
                    categories = categories,
                    selectedCategory = selectedCategory,
                    onCategorySelected = { selectedCategory = it },
                    onCloseCategory = { selectedCategory = null },
                    onStartKanjiStudy = onStartKanjiStudy,
                )
            }
        }
    }
}

@Composable
private fun WideKanjiContent(
    categories: List<KanjiCategory>,
    selectedCategory: KanjiCategory?,
    onCategorySelected: (KanjiCategory) -> Unit,
    onCloseCategory: () -> Unit,
    onStartKanjiStudy: (KanjiCategory) -> Unit,
) {
    Column(Modifier.fillMaxSize().padding(32.dp)) {
        KanjiHeading()
        Spacer(Modifier.height(24.dp))
        Row(
            modifier = Modifier.fillMaxSize().widthIn(max = 1400.dp),
            horizontalArrangement = Arrangement.spacedBy(24.dp),
        ) {
            KanjiCategoriesPanel(
                categories = categories,
                selectedCategory = selectedCategory,
                onCategorySelected = onCategorySelected,
                onStartKanjiStudy = onStartKanjiStudy,
                modifier = Modifier.weight(0.4f),
            )
            Box(Modifier.weight(0.6f)) {
                if (selectedCategory == null) {
                    EmptyKanjiPanel()
                } else {
                    KanjiPanel(
                        category = selectedCategory,
                        onClose = onCloseCategory,
                        onStartKanjiStudy = onStartKanjiStudy,
                        modifier = Modifier.fillMaxSize(),
                    )
                }
            }
        }
    }
}

@Composable
private fun CompactKanjiContent(
    categories: List<KanjiCategory>,
    selectedCategory: KanjiCategory?,
    onCategorySelected: (KanjiCategory) -> Unit,
    onCloseCategory: () -> Unit,
    onStartKanjiStudy: (KanjiCategory) -> Unit,
) {
    if (selectedCategory != null) {
        KanjiPanel(
            category = selectedCategory,
            onClose = onCloseCategory,
            onStartKanjiStudy = onStartKanjiStudy,
            modifier = Modifier.fillMaxSize().padding(16.dp),
        )
    } else {
        Column(Modifier.fillMaxSize().padding(16.dp)) {
            KanjiHeading()
            Spacer(Modifier.height(24.dp))
            KanjiCategoriesPanel(
                categories = categories,
                selectedCategory = null,
                onCategorySelected = onCategorySelected,
                onStartKanjiStudy = onStartKanjiStudy,
                modifier = Modifier.fillMaxSize(),
            )
        }
    }
}

@Composable
private fun KanjiHeading() {
    Text("Japanese Kanji", style = MaterialTheme.typography.headlineLarge)
    Spacer(Modifier.height(8.dp))
    Text(
        "Elige una categoría",
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
}

@Composable
private fun KanjiCategoriesPanel(
    categories: List<KanjiCategory>,
    selectedCategory: KanjiCategory?,
    onCategorySelected: (KanjiCategory) -> Unit,
    onStartKanjiStudy: (KanjiCategory) -> Unit,
    modifier: Modifier,
) {
    LazyColumn(
        modifier = modifier.fillMaxHeight(),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        items(categories, key = { it.name }) { category ->
            KanjiCategoryCard(
                category = category,
                isSelected = category == selectedCategory,
                kanjiCount = KanjiData.getByCategory(category).size,
                onClick = { onCategorySelected(category) },
                onStudy = { onStartKanjiStudy(category) },
            )
        }
    }
}

@Composable
private fun KanjiCategoryCard(
    category: KanjiCategory,
    isSelected: Boolean,
    kanjiCount: Int,
    onClick: () -> Unit,
    onStudy: () -> Unit,
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) {
                MaterialTheme.colorScheme.secondaryContainer
            } else {
                MaterialTheme.colorScheme.surfaceContainer
            },
        ),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top,
        ) {
            Column(Modifier.weight(1f)) {
                Text(category.title, style = MaterialTheme.typography.titleLarge)
                Text(
                    category.japaneseTitle,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    "$kanjiCount kanji",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Button(onClick = onStudy, enabled = false) { Text("Estudiar") }
        }
    }
}

@Composable
private fun KanjiPanel(
    category: KanjiCategory,
    onClose: () -> Unit,
    onStartKanjiStudy: (KanjiCategory) -> Unit,
    modifier: Modifier,
) {
    val kanji = remember(category) { KanjiData.getByCategory(category) }

    Card(modifier = modifier) {
        Column(Modifier.fillMaxSize()) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(20.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top,
            ) {
                Column(Modifier.weight(1f)) {
                    Text(category.title, style = MaterialTheme.typography.headlineSmall)
                    Text(
                        category.japaneseTitle,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Text(
                        "${kanji.size} kanji",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                IconButton(onClick = onClose) {
                    Text("×", style = MaterialTheme.typography.headlineSmall)
                }
            }
            Button(
                onClick = { onStartKanjiStudy(category) },
                enabled = false,
                modifier = Modifier.align(Alignment.End).padding(end = 20.dp, bottom = 12.dp),
            ) {
                Text("Estudiar")
            }
            HorizontalDivider()
            LazyColumn(Modifier.fillMaxWidth().weight(1f)) {
                items(kanji, key = { it.character }) { item ->
                    KanjiRow(item)
                    HorizontalDivider()
                }
            }
        }
    }
}

@Composable
private fun KanjiRow(kanji: Kanji) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 14.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text(kanji.character, style = MaterialTheme.typography.displaySmall)
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Text(kanji.meanings.joinToString(), style = MaterialTheme.typography.titleMedium)
            Text("On: ${kanji.onyomi.joinToString("・")}", style = MaterialTheme.typography.bodyMedium)
            Text("Kun: ${kanji.kunyomi.joinToString("・")}", style = MaterialTheme.typography.bodyMedium)
            kanji.examples.forEach { example ->
                Text(
                    "${example.word}（${example.kana}）— ${example.meaning}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
private fun EmptyKanjiPanel() {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(
            "Selecciona una categoría para ver sus kanji",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
    }
}
