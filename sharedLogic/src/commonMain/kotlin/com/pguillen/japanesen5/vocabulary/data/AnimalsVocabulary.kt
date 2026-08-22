package com.pguillen.japanesen5.vocabulary.data

import com.pguillen.japanesen5.vocabulary.model.Vocabulary
import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory

val animalsVocabulary = listOf(
	Vocabulary(
		id = "animal",
		category = VocabularyCategory.ANIMALS,
		meanings = listOf("animal"),
		kana = "どうぶつ",
		kanji = "動物",
	),
	Vocabulary(
		id = "dog",
		category = VocabularyCategory.ANIMALS,
		meanings = listOf("perro"),
		kana = "いぬ",
		kanji = "犬",
	),
	Vocabulary(
		id = "cat",
		category = VocabularyCategory.ANIMALS,
		meanings = listOf("gato"),
		kana = "ねこ",
		kanji = "猫",
	),
	Vocabulary(
		id = "bird",
		category = VocabularyCategory.ANIMALS,
		meanings = listOf("pájaro", "ave"),
		kana = "とり",
		kanji = "鳥",
	),
	Vocabulary(
		id = "fish",
		category = VocabularyCategory.ANIMALS,
		meanings = listOf("pez", "pescado"),
		kana = "さかな",
		kanji = "魚",
	),
	Vocabulary(
		id = "cow",
		category = VocabularyCategory.ANIMALS,
		meanings = listOf("vaca"),
		kana = "うし",
		kanji = "牛",
	),
	Vocabulary(
		id = "horse",
		category = VocabularyCategory.ANIMALS,
		meanings = listOf("caballo"),
		kana = "うま",
		kanji = "馬",
	),
)