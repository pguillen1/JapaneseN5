package com.pguillen.japanesen5.vocabulary.data

import com.pguillen.japanesen5.vocabulary.model.Vocabulary
import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory

val adverbsVocabulary = listOf(
	Vocabulary(
		id = "a_little",
		category = VocabularyCategory.ADVERBS,
		meanings = listOf("un poco"),
		kana = "ちょっと",
	),
	Vocabulary(
		id = "exactly",
		category = VocabularyCategory.ADVERBS,
		meanings = listOf("exactamente", "justo"),
		kana = "ちょうど",
		kanji = "丁度",
	),
	Vocabulary(
		id = "gradually",
		category = VocabularyCategory.ADVERBS,
		meanings = listOf("gradualmente", "poco a poco"),
		kana = "だんだん",
	),
	Vocabulary(
		id = "for_first_time",
		category = VocabularyCategory.ADVERBS,
		meanings = listOf("por primera vez"),
		kana = "はじめて",
		kanji = "初めて",
	),
	Vocabulary(
		id = "most",
		category = VocabularyCategory.ADVERBS,
		meanings = listOf("el más", "lo más"),
		kana = "いちばん",
		kanji = "一番",
		context = "Como adverbio indica el grado máximo: 一番大きい = el más grande.",
	),
	Vocabulary(
		id = "together",
		category = VocabularyCategory.ADVERBS,
		meanings = listOf("juntos", "junto"),
		kana = "いっしょに",
		kanji = "一緒に",
	),
	Vocabulary(
		id = "always",
		category = VocabularyCategory.ADVERBS,
		meanings = listOf("siempre", "normalmente"),
		kana = "いつも",
	),
	Vocabulary(
		id = "still",
		category = VocabularyCategory.ADVERBS,
		meanings = listOf("todavía", "aún"),
		kana = "まだ",
		context = "Con una oración negativa también puede significar 'todavía no'.",
	),
	Vocabulary(
		id = "more",
		category = VocabularyCategory.ADVERBS,
		meanings = listOf("más"),
		kana = "もっと",
	),
	Vocabulary(
		id = "already",
		category = VocabularyCategory.ADVERBS,
		meanings = listOf("ya"),
		kana = "もう",
		context = "Dependiendo de la construcción también puede expresar 'ya no' o 'otra vez/más'.",
	),
	Vocabulary(
		id = "immediately",
		category = VocabularyCategory.ADVERBS,
		meanings = listOf("inmediatamente", "enseguida"),
		kana = "すぐに",
	),
	Vocabulary(
		id = "a_little_quantity",
		category = VocabularyCategory.ADVERBS,
		meanings = listOf("un poco", "poca cantidad"),
		kana = "すこし",
		kanji = "少し",
	),
	Vocabulary(
		id = "probably",
		category = VocabularyCategory.ADVERBS,
		meanings = listOf("probablemente", "quizás"),
		kana = "たぶん",
		kanji = "多分",
	),
	Vocabulary(
		id = "sometimes",
		category = VocabularyCategory.ADVERBS,
		meanings = listOf("a veces", "de vez en cuando"),
		kana = "ときどき",
		kanji = "時々",
	),
	Vocabulary(
		id = "very",
		category = VocabularyCategory.ADVERBS,
		meanings = listOf("muy"),
		kana = "とても",
	),
	Vocabulary(
		id = "often",
		category = VocabularyCategory.ADVERBS,
		meanings = listOf("a menudo", "frecuentemente"),
		kana = "よく",
		context = "También puede significar 'bien' según el verbo.",
	),
	Vocabulary(
		id = "slowly",
		category = VocabularyCategory.ADVERBS,
		meanings = listOf("despacio", "lentamente", "con calma"),
		kana = "ゆっくり",
	),
	Vocabulary(
		id = "a_lot",
		category = VocabularyCategory.ADVERBS,
		meanings = listOf("mucho", "muchos"),
		kana = "たくさん",
		context = "Puede expresar tanto cantidad como grado: たくさん食べる = comer mucho.",
	),
)