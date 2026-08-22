package com.pguillen.japanesen5.ui.home

import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory

data class VocabularyCategoryUi(
	val category: VocabularyCategory,
	val title: String,
	val japaneseTitle: String,
	val wordCount: Int,
)
