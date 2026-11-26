package com.pguillen.japanesen5.kanji.model

data class Kanji(
	val character: String,
	val category: KanjiCategory,
	val meanings: List<String>,
	val onyomi: List<String>,
	val kunyomi: List<String>,
	val examples: List<KanjiExample>,
)
