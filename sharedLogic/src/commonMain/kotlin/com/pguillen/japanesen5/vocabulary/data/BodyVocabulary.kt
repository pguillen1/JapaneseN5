package com.pguillen.japanesen5.vocabulary.data

import com.pguillen.japanesen5.vocabulary.model.Vocabulary
import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory

val bodyVocabulary = listOf(
	Vocabulary(
		id = "body",
		category = VocabularyCategory.BODY,
		meanings = listOf("cuerpo"),
		kana = "からだ",
		kanji = "体",
	),
	Vocabulary(
		id = "head",
		category = VocabularyCategory.BODY,
		meanings = listOf("cabeza"),
		kana = "あたま",
		kanji = "頭",
	),
	Vocabulary(
		id = "face",
		category = VocabularyCategory.BODY,
		meanings = listOf("cara", "rostro"),
		kana = "かお",
		kanji = "顔",
	),
	Vocabulary(
		id = "eye",
		category = VocabularyCategory.BODY,
		meanings = listOf("ojo"),
		kana = "め",
		kanji = "目",
	),
	Vocabulary(
		id = "ear",
		category = VocabularyCategory.BODY,
		meanings = listOf("oreja", "oído"),
		kana = "みみ",
		kanji = "耳",
	),
	Vocabulary(
		id = "nose",
		category = VocabularyCategory.BODY,
		meanings = listOf("nariz"),
		kana = "はな",
		kanji = "鼻",
	),
	Vocabulary(
		id = "mouth",
		category = VocabularyCategory.BODY,
		meanings = listOf("boca"),
		kana = "くち",
		kanji = "口",
	),
	Vocabulary(
		id = "tooth",
		category = VocabularyCategory.BODY,
		meanings = listOf("diente"),
		kana = "は",
		kanji = "歯",
	),
	Vocabulary(
		id = "hand",
		category = VocabularyCategory.BODY,
		meanings = listOf("mano"),
		kana = "て",
		kanji = "手",
	),
	Vocabulary(
		id = "foot_leg",
		category = VocabularyCategory.BODY,
		meanings = listOf("pie", "pierna"),
		kana = "あし",
		kanji = "足",
		context = "足 puede referirse tanto al pie como a la pierna según el contexto.",
	),
	Vocabulary(
		id = "stomach",
		category = VocabularyCategory.BODY,
		meanings = listOf("vientre", "estómago", "barriga"),
		kana = "おなか",
		kanji = "お腹",
	),
)