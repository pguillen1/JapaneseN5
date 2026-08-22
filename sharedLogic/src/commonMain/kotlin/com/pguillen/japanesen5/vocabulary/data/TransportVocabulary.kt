package com.pguillen.japanesen5.vocabulary.data

import com.pguillen.japanesen5.vocabulary.model.Vocabulary
import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory

val transportVocabulary = listOf(
	Vocabulary(
		id = "train",
		category = VocabularyCategory.TRANSPORT,
		meanings = listOf("tren"),
		kana = "でんしゃ",
		kanji = "電車",
	),
	Vocabulary(
		id = "subway",
		category = VocabularyCategory.TRANSPORT,
		meanings = listOf("metro"),
		kana = "ちかてつ",
		kanji = "地下鉄",
	),
	Vocabulary(
		id = "bus",
		category = VocabularyCategory.TRANSPORT,
		meanings = listOf("autobús", "bus"),
		kana = "バス",
		kanji = null,
	),
	Vocabulary(
		id = "taxi",
		category = VocabularyCategory.TRANSPORT,
		meanings = listOf("taxi"),
		kana = "タクシー",
		kanji = null,
	),
	Vocabulary(
		id = "car",
		category = VocabularyCategory.TRANSPORT,
		meanings = listOf("coche", "automóvil"),
		kana = "くるま",
		kanji = "車",
	),
	Vocabulary(
		id = "bicycle",
		category = VocabularyCategory.TRANSPORT,
		meanings = listOf("bicicleta"),
		kana = "じてんしゃ",
		kanji = "自転車",
	),
	Vocabulary(
		id = "airplane",
		category = VocabularyCategory.TRANSPORT,
		meanings = listOf("avión"),
		kana = "ひこうき",
		kanji = "飛行機",
	),
	Vocabulary(
		id = "ship",
		category = VocabularyCategory.TRANSPORT,
		meanings = listOf("barco", "buque"),
		kana = "ふね",
		kanji = "船",
	),
	Vocabulary(
		id = "ticket",
		category = VocabularyCategory.TRANSPORT,
		meanings = listOf("billete", "ticket"),
		kana = "きっぷ",
		kanji = "切符",
	),
)