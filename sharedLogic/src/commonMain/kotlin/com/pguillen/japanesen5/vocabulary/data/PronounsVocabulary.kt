package com.pguillen.japanesen5.vocabulary.data

import com.pguillen.japanesen5.vocabulary.model.Vocabulary
import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory

val pronounsVocabulary = listOf(
	Vocabulary(
		id = "i",
		category = VocabularyCategory.PRONOUNS,
		meanings = listOf("yo"),
		kana = "わたし",
		kanji = "私",
	),
	Vocabulary(
		id = "you",
		category = VocabularyCategory.PRONOUNS,
		meanings = listOf("tú", "usted"),
		kana = "あなた",
		kanji = null,
		context = "En japonés suele omitirse o sustituirse por el nombre de la persona cuando está claro a quién se habla.",
	),
	Vocabulary(
		id = "he",
		category = VocabularyCategory.PRONOUNS,
		meanings = listOf("él"),
		kana = "かれ",
		kanji = "彼",
		context = "También puede significar 'novio' según el contexto.",
	),
	Vocabulary(
		id = "she",
		category = VocabularyCategory.PRONOUNS,
		meanings = listOf("ella"),
		kana = "かのじょ",
		kanji = "彼女",
		context = "También puede significar 'novia' según el contexto.",
	),
	Vocabulary(
		id = "everyone",
		category = VocabularyCategory.PRONOUNS,
		meanings = listOf("todos", "todo el mundo"),
		kana = "みんな",
		kanji = "皆",
	),
	Vocabulary(
		id = "everyone_polite",
		category = VocabularyCategory.PRONOUNS,
		meanings = listOf("todos", "todo el mundo"),
		kana = "みなさん",
		kanji = "皆さん",
		context = "Forma más cortés para dirigirse a un grupo de personas.",
	),
)