package com.pguillen.japanesen5.vocabulary.data

import com.pguillen.japanesen5.vocabulary.model.Vocabulary
import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory

val seasonsVocabulary = listOf(
	Vocabulary(
		id = "season",
		category = VocabularyCategory.SEASONS,
		meanings = listOf("estación", "estación del año"),
		kana = "きせつ",
		kanji = "季節",
	),
	Vocabulary(
		id = "spring",
		category = VocabularyCategory.SEASONS,
		meanings = listOf("primavera"),
		kana = "はる",
		kanji = "春",
	),
	Vocabulary(
		id = "summer",
		category = VocabularyCategory.SEASONS,
		meanings = listOf("verano"),
		kana = "なつ",
		kanji = "夏",
	),
	Vocabulary(
		id = "autumn",
		category = VocabularyCategory.SEASONS,
		meanings = listOf("otoño"),
		kana = "あき",
		kanji = "秋",
	),
	Vocabulary(
		id = "winter",
		category = VocabularyCategory.SEASONS,
		meanings = listOf("invierno"),
		kana = "ふゆ",
		kanji = "冬",
	),
)