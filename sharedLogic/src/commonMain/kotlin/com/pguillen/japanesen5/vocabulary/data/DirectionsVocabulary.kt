package com.pguillen.japanesen5.vocabulary.data

import com.pguillen.japanesen5.vocabulary.model.Vocabulary
import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory

val directionsVocabulary = listOf(
	Vocabulary(
		id = "direction",
		category = VocabularyCategory.DIRECTIONS,
		meanings = listOf("dirección"),
		kana = "ほう",
		kanji = "方",
	),
	Vocabulary(
		id = "north",
		category = VocabularyCategory.DIRECTIONS,
		meanings = listOf("norte"),
		kana = "きた",
		kanji = "北",
	),
	Vocabulary(
		id = "south",
		category = VocabularyCategory.DIRECTIONS,
		meanings = listOf("sur"),
		kana = "みなみ",
		kanji = "南",
	),
	Vocabulary(
		id = "east",
		category = VocabularyCategory.DIRECTIONS,
		meanings = listOf("este"),
		kana = "ひがし",
		kanji = "東",
	),
	Vocabulary(
		id = "west",
		category = VocabularyCategory.DIRECTIONS,
		meanings = listOf("oeste"),
		kana = "にし",
		kanji = "西",
	),
	Vocabulary(
		id = "right",
		category = VocabularyCategory.DIRECTIONS,
		meanings = listOf("derecha"),
		kana = "みぎ",
		kanji = "右",
	),
	Vocabulary(
		id = "left",
		category = VocabularyCategory.DIRECTIONS,
		meanings = listOf("izquierda"),
		kana = "ひだり",
		kanji = "左",
	),
	Vocabulary(
		id = "straight",
		category = VocabularyCategory.DIRECTIONS,
		meanings = listOf("recto", "todo recto"),
		kana = "まっすぐ",
		kanji = null,
	),
)