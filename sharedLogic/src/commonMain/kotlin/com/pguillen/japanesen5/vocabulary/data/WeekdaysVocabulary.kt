package com.pguillen.japanesen5.vocabulary.data

import com.pguillen.japanesen5.vocabulary.model.Vocabulary
import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory

val weekdaysVocabulary = listOf(
	Vocabulary(
		id = "weekday",
		category = VocabularyCategory.WEEKDAYS,
		meanings = listOf("día de la semana"),
		kana = "ようび",
		kanji = "曜日",
	),
	Vocabulary(
		id = "monday",
		category = VocabularyCategory.WEEKDAYS,
		meanings = listOf("lunes"),
		kana = "げつようび",
		kanji = "月曜日",
	),
	Vocabulary(
		id = "tuesday",
		category = VocabularyCategory.WEEKDAYS,
		meanings = listOf("martes"),
		kana = "かようび",
		kanji = "火曜日",
	),
	Vocabulary(
		id = "wednesday",
		category = VocabularyCategory.WEEKDAYS,
		meanings = listOf("miércoles"),
		kana = "すいようび",
		kanji = "水曜日",
	),
	Vocabulary(
		id = "thursday",
		category = VocabularyCategory.WEEKDAYS,
		meanings = listOf("jueves"),
		kana = "もくようび",
		kanji = "木曜日",
	),
	Vocabulary(
		id = "friday",
		category = VocabularyCategory.WEEKDAYS,
		meanings = listOf("viernes"),
		kana = "きんようび",
		kanji = "金曜日",
	),
	Vocabulary(
		id = "saturday",
		category = VocabularyCategory.WEEKDAYS,
		meanings = listOf("sábado"),
		kana = "どようび",
		kanji = "土曜日",
	),
	Vocabulary(
		id = "sunday",
		category = VocabularyCategory.WEEKDAYS,
		meanings = listOf("domingo"),
		kana = "にちようび",
		kanji = "日曜日",
	),
	Vocabulary(
		id = "weekend",
		category = VocabularyCategory.WEEKDAYS,
		meanings = listOf("fin de semana"),
		kana = "しゅうまつ",
		kanji = "週末",
	)
)