package com.pguillen.japanesen5.kanji.data

import com.pguillen.japanesen5.kanji.model.Kanji
import com.pguillen.japanesen5.kanji.model.KanjiCategory
import com.pguillen.japanesen5.kanji.model.KanjiExample

val natureKanji = listOf(
	Kanji(
		character = "山",
		category = KanjiCategory.NATURE,
		meanings = listOf("montaña"),
		onyomi = listOf("サン"),
		kunyomi = listOf("やま"),
		examples = listOf(
			KanjiExample("富士山", "ふじさん", "monte Fuji"),
			KanjiExample("山道", "やまみち", "camino de montaña"),
		),
	),
	Kanji(
		character = "川",
		category = KanjiCategory.NATURE,
		meanings = listOf("río"),
		onyomi = listOf("セン"),
		kunyomi = listOf("かわ"),
		examples = listOf(
			KanjiExample("川", "かわ", "río"),
			KanjiExample("河川", "かせん", "ríos"),
		),
	),
	Kanji(
		character = "木",
		category = KanjiCategory.NATURE,
		meanings = listOf("árbol", "madera"),
		onyomi = listOf("モク", "ボク"),
		kunyomi = listOf("き", "こ-"),
		examples = listOf(
			KanjiExample("木曜日", "もくようび", "jueves"),
			KanjiExample("木", "き", "árbol"),
		),
	),
	Kanji(
		character = "火",
		category = KanjiCategory.NATURE,
		meanings = listOf("fuego"),
		onyomi = listOf("カ"),
		kunyomi = listOf("ひ", "ほ-"),
		examples = listOf(
			KanjiExample("火曜日", "かようび", "martes"),
			KanjiExample("火山", "かざん", "volcán"),
		),
	),
)
