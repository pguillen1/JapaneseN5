package com.pguillen.japanesen5.vocabulary.data

import com.pguillen.japanesen5.vocabulary.model.Vocabulary
import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory

val colorsVocabulary = listOf(
	Vocabulary(
		id = "color_red",
		category = VocabularyCategory.COLORS,
		meanings = listOf("rojo"),
		kana = "あか",
		kanji = "赤",
	),
	Vocabulary(
		id = "color_blue",
		category = VocabularyCategory.COLORS,
		meanings = listOf("azul"),
		kana = "あお",
		kanji = "青",
	),
	Vocabulary(
		id = "color_white",
		category = VocabularyCategory.COLORS,
		meanings = listOf("blanco"),
		kana = "しろ",
		kanji = "白",
	),
	Vocabulary(
		id = "color_black",
		category = VocabularyCategory.COLORS,
		meanings = listOf("negro"),
		kana = "くろ",
		kanji = "黒",
	),
	Vocabulary(
		id = "color_yellow",
		category = VocabularyCategory.COLORS,
		meanings = listOf("amarillo"),
		kana = "きいろ",
		kanji = "黄色",
	),
	Vocabulary(
		id = "color_green",
		category = VocabularyCategory.COLORS,
		meanings = listOf("verde"),
		kana = "みどり",
		kanji = "緑",
	),
	Vocabulary(
		id = "color_brown",
		category = VocabularyCategory.COLORS,
		meanings = listOf("marrón"),
		kana = "ちゃいろ",
		kanji = "茶色",
	),
)