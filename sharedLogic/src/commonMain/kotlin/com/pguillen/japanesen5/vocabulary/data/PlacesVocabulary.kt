package com.pguillen.japanesen5.vocabulary.data

import com.pguillen.japanesen5.vocabulary.model.Vocabulary
import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory

val placesVocabulary = listOf(
	Vocabulary(
		id = "station",
		category = VocabularyCategory.PLACES,
		meanings = listOf("estación"),
		kana = "えき",
		kanji = "駅",
	),
	Vocabulary(
		id = "bank",
		category = VocabularyCategory.PLACES,
		meanings = listOf("banco"),
		kana = "ぎんこう",
		kanji = "銀行",
	),
	Vocabulary(
		id = "hospital",
		category = VocabularyCategory.PLACES,
		meanings = listOf("hospital"),
		kana = "びょういん",
		kanji = "病院",
	),
	Vocabulary(
		id = "post_office",
		category = VocabularyCategory.PLACES,
		meanings = listOf("oficina de correos", "correos"),
		kana = "ゆうびんきょく",
		kanji = "郵便局",
	),
	Vocabulary(
		id = "library",
		category = VocabularyCategory.PLACES,
		meanings = listOf("biblioteca"),
		kana = "としょかん",
		kanji = "図書館",
	),
	Vocabulary(
		id = "park",
		category = VocabularyCategory.PLACES,
		meanings = listOf("parque"),
		kana = "こうえん",
		kanji = "公園",
	),
	Vocabulary(
		id = "shop",
		category = VocabularyCategory.PLACES,
		meanings = listOf("tienda"),
		kana = "みせ",
		kanji = "店",
	),
	Vocabulary(
		id = "department_store",
		category = VocabularyCategory.PLACES,
		meanings = listOf("grandes almacenes", "centro comercial"),
		kana = "デパート",
		kanji = null,
	),
	Vocabulary(
		id = "supermarket",
		category = VocabularyCategory.PLACES,
		meanings = listOf("supermercado"),
		kana = "スーパー",
		kanji = null,
	),
	Vocabulary(
		id = "restaurant",
		category = VocabularyCategory.PLACES,
		meanings = listOf("restaurante"),
		kana = "レストラン",
		kanji = null,
	),
	Vocabulary(
		id = "hotel",
		category = VocabularyCategory.PLACES,
		meanings = listOf("hotel"),
		kana = "ホテル",
		kanji = null,
	),
	Vocabulary(
		id = "toilet",
		category = VocabularyCategory.PLACES,
		meanings = listOf("baño", "servicio"),
		kana = "トイレ",
		kanji = null,
	),
	Vocabulary(
		id = "airport",
		category = VocabularyCategory.PLACES,
		meanings = listOf("aeropuerto"),
		kana = "くうこう",
		kanji = "空港",
	),
	Vocabulary(
		id = "intersection",
		category = VocabularyCategory.PLACES,
		meanings = listOf("cruce", "intersección"),
		kana = "こうさてん",
		kanji = "交差点",
	),
	Vocabulary(
		id = "entrance",
		category = VocabularyCategory.PLACES,
		meanings = listOf("entrada"),
		kana = "いりぐち",
		kanji = "入口",
	),
	Vocabulary(
		id = "exit",
		category = VocabularyCategory.PLACES,
		meanings = listOf("salida"),
		kana = "でぐち",
		kanji = "出口",
	),
)