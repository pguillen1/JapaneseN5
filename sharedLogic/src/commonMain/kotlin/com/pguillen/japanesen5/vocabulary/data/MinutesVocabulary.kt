package com.pguillen.japanesen5.vocabulary.data

import com.pguillen.japanesen5.vocabulary.model.Vocabulary
import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory

val minutesVocabulary = listOf(
	Vocabulary(
		id = "one_minute",
		category = VocabularyCategory.MINUTES,
		meanings = listOf("1 minuto"),
		kana = "いっぷん",
		kanji = "一分",
	),
	Vocabulary(
		id = "two_minutes",
		category = VocabularyCategory.MINUTES,
		meanings = listOf("2 minutos"),
		kana = "にふん",
		kanji = "二分",
	),
	Vocabulary(
		id = "three_minutes",
		category = VocabularyCategory.MINUTES,
		meanings = listOf("3 minutos"),
		kana = "さんぷん",
		kanji = "三分",
	),
	Vocabulary(
		id = "four_minutes",
		category = VocabularyCategory.MINUTES,
		meanings = listOf("4 minutos"),
		kana = "よんぷん",
		kanji = "四分",
	),
	Vocabulary(
		id = "five_minutes",
		category = VocabularyCategory.MINUTES,
		meanings = listOf("5 minutos"),
		kana = "ごふん",
		kanji = "五分",
	),
	Vocabulary(
		id = "six_minutes",
		category = VocabularyCategory.MINUTES,
		meanings = listOf("6 minutos"),
		kana = "ろっぷん",
		kanji = "六分",
	),
	Vocabulary(
		id = "seven_minutes",
		category = VocabularyCategory.MINUTES,
		meanings = listOf("7 minutos"),
		kana = "ななふん",
		kanji = "七分",
	),
	Vocabulary(
		id = "eight_minutes",
		category = VocabularyCategory.MINUTES,
		meanings = listOf("8 minutos"),
		kana = "はっぷん",
		kanji = "八分",
	),
	Vocabulary(
		id = "nine_minutes",
		category = VocabularyCategory.MINUTES,
		meanings = listOf("9 minutos"),
		kana = "きゅうふん",
		kanji = "九分",
	),
	Vocabulary(
		id = "ten_minutes",
		category = VocabularyCategory.MINUTES,
		meanings = listOf("10 minutos"),
		kana = "じゅっぷん",
		alternativeKana = listOf("じっぷん"),
		kanji = "十分",
	),
	Vocabulary(
		id = "half_hour",
		category = VocabularyCategory.MINUTES,
		meanings = listOf("media hora", "y media"),
		kana = "はん",
		kanji = "半",
		context = "Con horas se usa, por ejemplo, 三時半 = las tres y media.",
	),
	Vocabulary(
		id = "how_many_minutes",
		category = VocabularyCategory.MINUTES,
		meanings = listOf("cuántos minutos"),
		kana = "なんぷん",
		kanji = "何分",
	),
)