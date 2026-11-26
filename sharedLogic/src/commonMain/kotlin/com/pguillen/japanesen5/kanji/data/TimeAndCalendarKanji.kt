package com.pguillen.japanesen5.kanji.data

import com.pguillen.japanesen5.kanji.model.Kanji
import com.pguillen.japanesen5.kanji.model.KanjiCategory
import com.pguillen.japanesen5.kanji.model.KanjiExample

val timeAndCalendarKanji = listOf(
	Kanji(
		character = "日",
		category = KanjiCategory.TIME_AND_CALENDAR,
		meanings = listOf("día", "sol"),
		onyomi = listOf("ニチ", "ジツ"),
		kunyomi = listOf("ひ", "か"),
		examples = listOf(
			KanjiExample("日曜日", "にちようび", "domingo"),
			KanjiExample("毎日", "まいにち", "cada día"),
		),
	),
	Kanji(
		character = "月",
		category = KanjiCategory.TIME_AND_CALENDAR,
		meanings = listOf("mes", "luna"),
		onyomi = listOf("ゲツ", "ガツ"),
		kunyomi = listOf("つき"),
		examples = listOf(
			KanjiExample("月曜日", "げつようび", "lunes"),
			KanjiExample("一月", "いちがつ", "enero"),
		),
	),
	Kanji(
		character = "年",
		category = KanjiCategory.TIME_AND_CALENDAR,
		meanings = listOf("año"),
		onyomi = listOf("ネン"),
		kunyomi = listOf("とし"),
		examples = listOf(
			KanjiExample("来年", "らいねん", "el año que viene"),
			KanjiExample("学年", "がくねん", "curso escolar"),
		),
	),
)
