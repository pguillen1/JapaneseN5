package com.pguillen.japanesen5.kanji.data

import com.pguillen.japanesen5.kanji.model.KanjiCategory
import com.pguillen.japanesen5.kanji.stroke.KanjiStrokeRepository
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class KanjiDataTest {
	@Test
	fun `dataset contains the 101 kanji from the ten lessons`() {
		assertEquals(101, KanjiData.all.size)
		assertEquals(101, KanjiData.all.map { it.character }.toSet().size)
	}

	@Test
	fun `getByCategory only returns kanji from the requested category`() {
		val kanji = KanjiData.getByCategory(KanjiCategory.LESSON_10)

		assertEquals(9, kanji.size)
		assertTrue(kanji.all { it.category == KanjiCategory.LESSON_10 })
	}

	@Test
	fun allKanjiHaveStrokeData() {
		KanjiData.all.forEach { kanji ->
			assertNotNull(
				KanjiStrokeRepository.get(kanji.character),
				"Missing stroke data for ${kanji.character}",
			)
		}
	}
}

