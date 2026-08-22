package com.pguillen.japanesen5.vocabulary.data

import com.pguillen.japanesen5.vocabulary.model.Vocabulary
import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory

val workVocabulary = listOf(
	Vocabulary(
		id = "work",
		category = VocabularyCategory.WORK,
		meanings = listOf("trabajo"),
		kana = "しごと",
		kanji = "仕事",
	),
	Vocabulary(
		id = "company",
		category = VocabularyCategory.WORK,
		meanings = listOf("empresa", "compañía"),
		kana = "かいしゃ",
		kanji = "会社",
	),
	Vocabulary(
		id = "company_employee",
		category = VocabularyCategory.WORK,
		meanings = listOf("empleado de empresa", "oficinista"),
		kana = "かいしゃいん",
		kanji = "会社員",
	),
	Vocabulary(
		id = "office",
		category = VocabularyCategory.WORK,
		meanings = listOf("oficina"),
		kana = "じむしょ",
		kanji = "事務所",
	),
	Vocabulary(
		id = "doctor",
		category = VocabularyCategory.WORK,
		meanings = listOf("médico", "doctor"),
		kana = "いしゃ",
		kanji = "医者",
	),
)