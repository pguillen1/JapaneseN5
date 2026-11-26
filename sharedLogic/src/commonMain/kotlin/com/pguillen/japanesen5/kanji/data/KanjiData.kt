package com.pguillen.japanesen5.kanji.data

import com.pguillen.japanesen5.kanji.model.Kanji
import com.pguillen.japanesen5.kanji.model.KanjiCategory

object KanjiData {
	val all = buildList {
		addAll(numbersKanji)
		addAll(timeAndCalendarKanji)
		addAll(natureKanji)
	}

	fun getByCategory(category: KanjiCategory): List<Kanji> =
		all.filter { it.category == category }
}
