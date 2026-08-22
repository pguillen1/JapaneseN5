package com.pguillen.japanesen5.vocabulary.data

import com.pguillen.japanesen5.vocabulary.model.Vocabulary
import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory

val peopleVocabulary = listOf(
	Vocabulary(
		id = "person",
		category = VocabularyCategory.PEOPLE,
		meanings = listOf("persona"),
		kana = "ひと",
		kanji = "人",
	),
	Vocabulary(
		id = "man",
		category = VocabularyCategory.PEOPLE,
		meanings = listOf("hombre"),
		kana = "おとこ",
		kanji = "男",
	),
	Vocabulary(
		id = "woman",
		category = VocabularyCategory.PEOPLE,
		meanings = listOf("mujer"),
		kana = "おんな",
		kanji = "女",
	),
	Vocabulary(
		id = "boy",
		category = VocabularyCategory.PEOPLE,
		meanings = listOf("niño", "chico"),
		kana = "おとこのこ",
		kanji = "男の子",
	),
	Vocabulary(
		id = "girl",
		category = VocabularyCategory.PEOPLE,
		meanings = listOf("niña", "chica"),
		kana = "おんなのこ",
		kanji = "女の子",
	),
	Vocabulary(
		id = "friend",
		category = VocabularyCategory.PEOPLE,
		meanings = listOf("amigo", "amiga"),
		kana = "ともだち",
		kanji = "友達",
	),
	Vocabulary(
		id = "adult",
		category = VocabularyCategory.PEOPLE,
		meanings = listOf("adulto", "adulta"),
		kana = "おとな",
		kanji = "大人",
	),
	Vocabulary(
		id = "foreigner",
		category = VocabularyCategory.PEOPLE,
		meanings = listOf("extranjero", "extranjera"),
		kana = "がいこくじん",
		kanji = "外国人",
	),
)