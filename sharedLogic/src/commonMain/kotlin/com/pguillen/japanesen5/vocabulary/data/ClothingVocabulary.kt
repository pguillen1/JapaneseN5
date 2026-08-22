package com.pguillen.japanesen5.vocabulary.data

import com.pguillen.japanesen5.vocabulary.model.Vocabulary
import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory

val clothingVocabulary = listOf(
	Vocabulary(
		id = "clothes",
		category = VocabularyCategory.CLOTHING,
		meanings = listOf("ropa"),
		kana = "ふく",
		kanji = "服",
	),
	Vocabulary(
		id = "western_clothes",
		category = VocabularyCategory.CLOTHING,
		meanings = listOf("ropa", "ropa occidental"),
		kana = "ようふく",
		kanji = "洋服",
		context = "Tradicionalmente distingue la ropa de estilo occidental de prendas japonesas como el kimono.",
	),
	Vocabulary(
		id = "shirt",
		category = VocabularyCategory.CLOTHING,
		meanings = listOf("camisa", "camiseta"),
		kana = "シャツ",
		kanji = null,
	),
	Vocabulary(
		id = "dress_shirt",
		category = VocabularyCategory.CLOTHING,
		meanings = listOf("camisa de vestir"),
		kana = "ワイシャツ",
		kanji = null,
	),
	Vocabulary(
		id = "trousers",
		category = VocabularyCategory.CLOTHING,
		meanings = listOf("pantalones"),
		kana = "ズボン",
		kanji = null,
	),
	Vocabulary(
		id = "skirt",
		category = VocabularyCategory.CLOTHING,
		meanings = listOf("falda"),
		kana = "スカート",
		kanji = null,
	),
	Vocabulary(
		id = "sweater",
		category = VocabularyCategory.CLOTHING,
		meanings = listOf("jersey", "suéter"),
		kana = "セーター",
		kanji = null,
	),
	Vocabulary(
		id = "coat",
		category = VocabularyCategory.CLOTHING,
		meanings = listOf("abrigo"),
		kana = "コート",
		kanji = null,
	),
	Vocabulary(
		id = "jacket",
		category = VocabularyCategory.CLOTHING,
		meanings = listOf("chaqueta", "prenda exterior"),
		kana = "うわぎ",
		kanji = "上着",
	),
	Vocabulary(
		id = "shoes",
		category = VocabularyCategory.CLOTHING,
		meanings = listOf("zapatos", "calzado"),
		kana = "くつ",
		kanji = "靴",
	),
	Vocabulary(
		id = "socks",
		category = VocabularyCategory.CLOTHING,
		meanings = listOf("calcetines"),
		kana = "くつした",
		kanji = "靴下",
	),
	Vocabulary(
		id = "hat",
		category = VocabularyCategory.CLOTHING,
		meanings = listOf("sombrero", "gorro"),
		kana = "ぼうし",
		kanji = "帽子",
	),
	Vocabulary(
		id = "tie",
		category = VocabularyCategory.CLOTHING,
		meanings = listOf("corbata"),
		kana = "ネクタイ",
		kanji = null,
	),
	Vocabulary(
		id = "glasses",
		category = VocabularyCategory.CLOTHING,
		meanings = listOf("gafas"),
		kana = "めがね",
		kanji = "眼鏡",
	),
)