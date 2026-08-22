package com.pguillen.japanesen5.vocabulary.data

import com.pguillen.japanesen5.vocabulary.model.Vocabulary
import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory

val homeVocabulary = listOf(
	Vocabulary(
		id = "house",
		category = VocabularyCategory.HOME,
		meanings = listOf("casa"),
		kana = "いえ",
		kanji = "家",
	),
	Vocabulary(
		id = "room",
		category = VocabularyCategory.HOME,
		meanings = listOf("habitación", "cuarto"),
		kana = "へや",
		kanji = "部屋",
	),
	Vocabulary(
		id = "kitchen",
		category = VocabularyCategory.HOME,
		meanings = listOf("cocina"),
		kana = "だいどころ",
		kanji = "台所",
	),
	Vocabulary(
		id = "entrance_hall",
		category = VocabularyCategory.HOME,
		meanings = listOf("entrada", "recibidor"),
		kana = "げんかん",
		kanji = "玄関",
		context = "La zona de entrada de una casa donde normalmente se dejan los zapatos.",
	),
	Vocabulary(
		id = "bath",
		category = VocabularyCategory.HOME,
		meanings = listOf("baño", "bañera"),
		kana = "おふろ",
		kanji = "お風呂",
		context = "Se refiere principalmente al baño o bañera japonesa, no al aseo; para este suele usarse トイレ.",
	),
	Vocabulary(
		id = "garden",
		category = VocabularyCategory.HOME,
		meanings = listOf("jardín"),
		kana = "にわ",
		kanji = "庭",
	),
	Vocabulary(
		id = "window",
		category = VocabularyCategory.HOME,
		meanings = listOf("ventana"),
		kana = "まど",
		kanji = "窓",
	),
	Vocabulary(
		id = "door",
		category = VocabularyCategory.HOME,
		meanings = listOf("puerta"),
		kana = "ドア",
		kanji = null,
	),
	Vocabulary(
		id = "stairs",
		category = VocabularyCategory.HOME,
		meanings = listOf("escaleras"),
		kana = "かいだん",
		kanji = "階段",
	),
)