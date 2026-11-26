package com.pguillen.japanesen5.kanji.model

enum class KanjiCategory(
	val title: String,
	val japaneseTitle: String,
) {
	NUMBERS("Números", "数字"),
	TIME_AND_CALENDAR("Tiempo y calendario", "時間・暦"),
	NATURE("Naturaleza", "自然"),
	PEOPLE_AND_FAMILY("Personas y familia", "人・家族"),
	DIRECTIONS_AND_POSITIONS("Direcciones y posiciones", "方向・位置"),
	ACTIONS("Acciones", "動作"),
	CHARACTERISTICS("Características", "特徴"),
	EDUCATION("Educación", "教育"),
	PLACES_AND_TRANSPORT("Lugares y transporte", "場所・交通"),
}
