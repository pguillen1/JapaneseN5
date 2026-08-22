package com.pguillen.japanesen5.vocabulary.data

import com.pguillen.japanesen5.vocabulary.model.Vocabulary
import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory

val positionsVocabulary = listOf(
	Vocabulary(
		id = "above",
		category = VocabularyCategory.POSITIONS,
		meanings = listOf("encima", "arriba"),
		kana = "うえ",
		kanji = "上",
	),
	Vocabulary(
		id = "below",
		category = VocabularyCategory.POSITIONS,
		meanings = listOf("debajo", "abajo"),
		kana = "した",
		kanji = "下",
	),
	Vocabulary(
		id = "front",
		category = VocabularyCategory.POSITIONS,
		meanings = listOf("delante"),
		kana = "まえ",
		kanji = "前",
	),
	Vocabulary(
		id = "behind",
		category = VocabularyCategory.POSITIONS,
		meanings = listOf("detrás"),
		kana = "うしろ",
		kanji = "後ろ",
	),
	Vocabulary(
		id = "inside",
		category = VocabularyCategory.POSITIONS,
		meanings = listOf("dentro"),
		kana = "なか",
		kanji = "中",
	),
	Vocabulary(
		id = "outside",
		category = VocabularyCategory.POSITIONS,
		meanings = listOf("fuera"),
		kana = "そと",
		kanji = "外",
	),
	Vocabulary(
		id = "next_to",
		category = VocabularyCategory.POSITIONS,
		meanings = listOf("al lado"),
		kana = "となり",
		kanji = "隣",
		context = "Normalmente indica algo inmediatamente contiguo.",
	),
	Vocabulary(
		id = "near",
		category = VocabularyCategory.POSITIONS,
		meanings = listOf("cerca"),
		kana = "ちかく",
		kanji = "近く",
	),
	Vocabulary(
		id = "between",
		category = VocabularyCategory.POSITIONS,
		meanings = listOf("entre"),
		kana = "あいだ",
		kanji = "間",
	),
)