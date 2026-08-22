package com.pguillen.japanesen5.vocabulary.data

import com.pguillen.japanesen5.vocabulary.model.Vocabulary
import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory

val shoppingVocabulary = listOf(
	Vocabulary(
		id = "money",
		category = VocabularyCategory.SHOPPING,
		meanings = listOf("dinero"),
		kana = "おかね",
		kanji = "お金",
	),
	Vocabulary(
		id = "yen",
		category = VocabularyCategory.SHOPPING,
		meanings = listOf("yen"),
		kana = "えん",
		kanji = "円",
	),
	Vocabulary(
		id = "shopping",
		category = VocabularyCategory.SHOPPING,
		meanings = listOf("compras", "ir de compras"),
		kana = "かいもの",
		kanji = "買い物",
	),
	Vocabulary(
		id = "wallet",
		category = VocabularyCategory.SHOPPING,
		meanings = listOf("cartera", "monedero"),
		kana = "さいふ",
		kanji = "財布",
	),
	Vocabulary(
		id = "price",
		category = VocabularyCategory.SHOPPING,
		meanings = listOf("precio"),
		kana = "ねだん",
		kanji = "値段",
	),
)