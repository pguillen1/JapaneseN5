package com.pguillen.japanesen5.vocabulary.data

import com.pguillen.japanesen5.vocabulary.model.Vocabulary
import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory

val demonstrativesVocabulary = listOf(
	Vocabulary(
		id = "this",
		category = VocabularyCategory.DEMONSTRATIVES,
		meanings = listOf("esto"),
		kana = "これ",
	),
	Vocabulary(
		id = "that_near_listener",
		category = VocabularyCategory.DEMONSTRATIVES,
		meanings = listOf("eso"),
		kana = "それ",
	),
	Vocabulary(
		id = "that_over_there",
		category = VocabularyCategory.DEMONSTRATIVES,
		meanings = listOf("aquello"),
		kana = "あれ",
	),
	Vocabulary(
		id = "which",
		category = VocabularyCategory.DEMONSTRATIVES,
		meanings = listOf("cuál"),
		kana = "どれ",
	),
	Vocabulary(
		id = "this_noun",
		category = VocabularyCategory.DEMONSTRATIVES,
		meanings = listOf("este", "esta"),
		kana = "この",
		context = "Va delante de un sustantivo: この本, 'este libro'.",
	),
	Vocabulary(
		id = "that_noun_near_listener",
		category = VocabularyCategory.DEMONSTRATIVES,
		meanings = listOf("ese", "esa"),
		kana = "その",
		context = "Va delante de un sustantivo.",
	),
	Vocabulary(
		id = "that_noun_over_there",
		category = VocabularyCategory.DEMONSTRATIVES,
		meanings = listOf("aquel", "aquella"),
		kana = "あの",
		context = "Va delante de un sustantivo.",
	),
	Vocabulary(
		id = "which_noun",
		category = VocabularyCategory.DEMONSTRATIVES,
		meanings = listOf("qué", "cuál"),
		kana = "どの",
		context = "Va delante de un sustantivo: どの本, 'qué/cuál libro'.",
	),
	Vocabulary(
		id = "here",
		category = VocabularyCategory.DEMONSTRATIVES,
		meanings = listOf("aquí"),
		kana = "ここ",
	),
	Vocabulary(
		id = "there",
		category = VocabularyCategory.DEMONSTRATIVES,
		meanings = listOf("ahí"),
		kana = "そこ",
	),
	Vocabulary(
		id = "over_there",
		category = VocabularyCategory.DEMONSTRATIVES,
		meanings = listOf("allí", "allá"),
		kana = "あそこ",
	),
	Vocabulary(
		id = "where",
		category = VocabularyCategory.DEMONSTRATIVES,
		meanings = listOf("dónde"),
		kana = "どこ",
	),
	Vocabulary(
		id = "what",
		category = VocabularyCategory.DEMONSTRATIVES,
		meanings = listOf("qué"),
		kana = "なに",
		alternativeKana = listOf("なん"),
		kanji = "何",
	),
	Vocabulary(
		id = "who",
		category = VocabularyCategory.DEMONSTRATIVES,
		meanings = listOf("quién"),
		kana = "だれ",
		kanji = "誰",
	),
	Vocabulary(
		id = "when",
		category = VocabularyCategory.DEMONSTRATIVES,
		meanings = listOf("cuándo"),
		kana = "いつ",
	),
	Vocabulary(
		id = "how",
		category = VocabularyCategory.DEMONSTRATIVES,
		meanings = listOf("cómo"),
		kana = "どう",
	),
	Vocabulary(
		id = "why",
		category = VocabularyCategory.DEMONSTRATIVES,
		meanings = listOf("por qué"),
		kana = "どうして",
	),
	Vocabulary(
		id = "what_kind",
		category = VocabularyCategory.DEMONSTRATIVES,
		meanings = listOf("qué tipo de", "qué clase de"),
		kana = "どんな",
		context = "Va delante de un sustantivo.",
	),
	Vocabulary(
		id = "how_many",
		category = VocabularyCategory.DEMONSTRATIVES,
		meanings = listOf("cuántos", "cuántas"),
		kana = "いくつ",
		context = "Se usa para preguntar cantidad con el contador general 〜つ y también, de forma básica, la edad.",
	),
	Vocabulary(
		id = "how_much",
		category = VocabularyCategory.DEMONSTRATIVES,
		meanings = listOf("cuánto", "cuánto cuesta"),
		kana = "いくら",
	),
)