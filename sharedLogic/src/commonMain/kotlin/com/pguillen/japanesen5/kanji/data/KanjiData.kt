package com.pguillen.japanesen5.kanji.data

import com.pguillen.japanesen5.kanji.model.Kanji
import com.pguillen.japanesen5.kanji.model.KanjiCategory

object KanjiData {
    val all = buildList {
        addAll(lesson1Kanji)
        addAll(lesson2Kanji)
        addAll(lesson3Kanji)
        addAll(lesson4Kanji)
        addAll(lesson5Kanji)
        addAll(lesson6Kanji)
        addAll(lesson7Kanji)
        addAll(lesson8Kanji)
        addAll(lesson9Kanji)
        addAll(lesson10Kanji)
    }

    fun getByCategory(category: KanjiCategory): List<Kanji> = all.filter { it.category == category }
}

