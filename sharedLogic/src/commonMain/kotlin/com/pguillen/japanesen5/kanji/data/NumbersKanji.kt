package com.pguillen.japanesen5.kanji.data

import com.pguillen.japanesen5.kanji.model.Kanji
import com.pguillen.japanesen5.kanji.model.KanjiCategory
import com.pguillen.japanesen5.kanji.model.KanjiExample

val numbersKanji = listOf(
	Kanji(
		character = "一",
		category = KanjiCategory.NUMBERS,
		meanings = listOf("uno"),
		onyomi = listOf("イチ", "イツ"),
		kunyomi = listOf("ひと-", "ひと.つ"),
		examples = listOf(
			KanjiExample("一人", "ひとり", "una persona"),
			KanjiExample("一月", "いちがつ", "enero"),
		),
	),
	Kanji(
		character = "二",
		category = KanjiCategory.NUMBERS,
		meanings = listOf("dos"),
		onyomi = listOf("ニ"),
		kunyomi = listOf("ふた-", "ふた.つ"),
		examples = listOf(
			KanjiExample("二人", "ふたり", "dos personas"),
			KanjiExample("二月", "にがつ", "febrero"),
		),
	),
	Kanji(
		character = "三",
		category = KanjiCategory.NUMBERS,
		meanings = listOf("tres"),
		onyomi = listOf("サン"),
		kunyomi = listOf("み", "みっ.つ"),
		examples = listOf(
			KanjiExample("三日", "みっか", "día tres"),
			KanjiExample("三人", "さんにん", "tres personas"),
		),
	),
)
