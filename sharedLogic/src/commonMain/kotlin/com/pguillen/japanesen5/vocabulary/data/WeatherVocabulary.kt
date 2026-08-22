package com.pguillen.japanesen5.vocabulary.data

import com.pguillen.japanesen5.vocabulary.model.Vocabulary
import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory

val weatherVocabulary = listOf(
	Vocabulary(
		id = "weather",
		category = VocabularyCategory.WEATHER,
		meanings = listOf("tiempo", "clima"),
		kana = "てんき",
		kanji = "天気",
		context = "Se refiere al tiempo atmosférico.",
	),
	Vocabulary(
		id = "rain",
		category = VocabularyCategory.WEATHER,
		meanings = listOf("lluvia"),
		kana = "あめ",
		kanji = "雨",
	),
	Vocabulary(
		id = "snow",
		category = VocabularyCategory.WEATHER,
		meanings = listOf("nieve"),
		kana = "ゆき",
		kanji = "雪",
	),
	Vocabulary(
		id = "wind",
		category = VocabularyCategory.WEATHER,
		meanings = listOf("viento"),
		kana = "かぜ",
		kanji = "風",
	),
	Vocabulary(
		id = "clear_weather",
		category = VocabularyCategory.WEATHER,
		meanings = listOf("tiempo despejado", "despejado"),
		kana = "はれ",
		kanji = "晴れ",
	),
	Vocabulary(
		id = "cloudy_weather",
		category = VocabularyCategory.WEATHER,
		meanings = listOf("tiempo nublado", "nublado"),
		kana = "くもり",
		kanji = "曇り",
	),
	Vocabulary(
		id = "sky",
		category = VocabularyCategory.WEATHER,
		meanings = listOf("cielo"),
		kana = "そら",
		kanji = "空",
	),
)