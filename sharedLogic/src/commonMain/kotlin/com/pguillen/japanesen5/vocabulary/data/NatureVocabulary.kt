package com.pguillen.japanesen5.vocabulary.data

import com.pguillen.japanesen5.vocabulary.model.Vocabulary
import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory

val natureVocabulary = listOf(
	Vocabulary(
		id = "mountain",
		category = VocabularyCategory.NATURE,
		meanings = listOf("montaña"),
		kana = "やま",
		kanji = "山",
	),
	Vocabulary(
		id = "river",
		category = VocabularyCategory.NATURE,
		meanings = listOf("río"),
		kana = "かわ",
		kanji = "川",
	),
	Vocabulary(
		id = "sea",
		category = VocabularyCategory.NATURE,
		meanings = listOf("mar"),
		kana = "うみ",
		kanji = "海",
	),
	Vocabulary(
		id = "tree",
		category = VocabularyCategory.NATURE,
		meanings = listOf("árbol"),
		kana = "き",
		kanji = "木",
	),
	Vocabulary(
		id = "flower",
		category = VocabularyCategory.NATURE,
		meanings = listOf("flor"),
		kana = "はな",
		kanji = "花",
	),
	Vocabulary(
		id = "pond",
		category = VocabularyCategory.NATURE,
		meanings = listOf("estanque"),
		kana = "いけ",
		kanji = "池",
	),
)