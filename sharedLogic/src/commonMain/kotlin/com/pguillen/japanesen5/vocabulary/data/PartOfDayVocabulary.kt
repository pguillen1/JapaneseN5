package com.pguillen.japanesen5.vocabulary.data

import com.pguillen.japanesen5.vocabulary.model.Vocabulary
import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory

val partsOfDayVocabulary = listOf(
	Vocabulary(
		id = "morning",
		category = VocabularyCategory.PARTS_OF_DAY,
		meanings = listOf("mañana"),
		kana = "あさ",
		kanji = "朝",
		context = "La parte del día, no 'mañana' como día siguiente.",
	),
	Vocabulary(
		id = "daytime",
		category = VocabularyCategory.PARTS_OF_DAY,
		meanings = listOf("mediodía", "día"),
		kana = "ひる",
		kanji = "昼",
		context = "Se refiere a las horas centrales o diurnas del día.",
	),
	Vocabulary(
		id = "evening",
		category = VocabularyCategory.PARTS_OF_DAY,
		meanings = listOf("tarde", "atardecer"),
		kana = "ゆうがた",
		kanji = "夕方",
		context = "La parte final de la tarde, hacia el atardecer.",
	),
	Vocabulary(
		id = "night",
		category = VocabularyCategory.PARTS_OF_DAY,
		meanings = listOf("noche"),
		kana = "よる",
		kanji = "夜",
	),
	Vocabulary(
		id = "this_morning",
		category = VocabularyCategory.PARTS_OF_DAY,
		meanings = listOf("esta mañana"),
		kana = "けさ",
		kanji = "今朝",
	),
	Vocabulary(
		id = "tonight",
		category = VocabularyCategory.PARTS_OF_DAY,
		meanings = listOf("esta noche"),
		kana = "こんばん",
		kanji = "今晩",
	),
	Vocabulary(
		id = "every_morning",
		category = VocabularyCategory.PARTS_OF_DAY,
		meanings = listOf("todas las mañanas", "cada mañana"),
		kana = "まいあさ",
		kanji = "毎朝",
	),
	Vocabulary(
		id = "every_night",
		category = VocabularyCategory.PARTS_OF_DAY,
		meanings = listOf("todas las noches", "cada noche"),
		kana = "まいばん",
		kanji = "毎晩",
	),
)