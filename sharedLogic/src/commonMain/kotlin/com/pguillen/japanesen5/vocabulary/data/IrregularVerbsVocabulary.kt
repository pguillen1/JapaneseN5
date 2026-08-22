package com.pguillen.japanesen5.vocabulary.data

import com.pguillen.japanesen5.vocabulary.model.Vocabulary
import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory

val irregularVerbsVocabulary = listOf(
	Vocabulary(
		id = "verb_do",
		category = VocabularyCategory.VERBS,
		meanings = listOf("hacer"),
		kana = "する",
		kanji = null,
	),
	Vocabulary(
		id = "verb_come",
		category = VocabularyCategory.VERBS,
		meanings = listOf("venir"),
		kana = "くる",
		kanji = "来る",
	),
	Vocabulary(
		id = "verb_study",
		category = VocabularyCategory.VERBS,
		meanings = listOf("estudiar"),
		kana = "べんきょうする",
		kanji = "勉強する",
	),
	Vocabulary(
		id = "verb_call_phone",
		category = VocabularyCategory.VERBS,
		meanings = listOf("llamar por teléfono", "telefonear"),
		kana = "でんわする",
		kanji = "電話する",
	),
	Vocabulary(
		id = "verb_marry",
		category = VocabularyCategory.VERBS,
		meanings = listOf("casarse"),
		kana = "けっこんする",
		kanji = "結婚する",
	),
	Vocabulary(
		id = "verb_copy",
		category = VocabularyCategory.VERBS,
		meanings = listOf("copiar", "hacer una copia"),
		kana = "コピーする",
		kanji = null,
	),
	Vocabulary(
		id = "verb_practice",
		category = VocabularyCategory.VERBS,
		meanings = listOf("practicar"),
		kana = "れんしゅうする",
		kanji = "練習する",
	),
	Vocabulary(
		id = "verb_travel",
		category = VocabularyCategory.VERBS,
		meanings = listOf("viajar"),
		kana = "りょこうする",
		kanji = "旅行する",
	),
	Vocabulary(
		id = "verb_cook",
		category = VocabularyCategory.VERBS,
		meanings = listOf("cocinar"),
		kana = "りょうりする",
		kanji = "料理する",
	),
	Vocabulary(
		id = "verb_take_walk",
		category = VocabularyCategory.VERBS,
		meanings = listOf("pasear", "dar un paseo"),
		kana = "さんぽする",
		kanji = "散歩する",
	),
	Vocabulary(
		id = "verb_do_laundry",
		category = VocabularyCategory.VERBS,
		meanings = listOf("hacer la colada", "lavar la ropa"),
		kana = "せんたくする",
		kanji = "洗濯する",
	),
	Vocabulary(
		id = "verb_ask_question",
		category = VocabularyCategory.VERBS,
		meanings = listOf("preguntar", "hacer una pregunta"),
		kana = "しつもんする",
		kanji = "質問する",
	),
	Vocabulary(
		id = "verb_clean",
		category = VocabularyCategory.VERBS,
		meanings = listOf("limpiar"),
		kana = "そうじする",
		kanji = "掃除する",
	),
)