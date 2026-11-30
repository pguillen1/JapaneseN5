package com.pguillen.japanesen5.kanji.data

import com.pguillen.japanesen5.kanji.model.KanjiCategory
import com.pguillen.japanesen5.kanji.stroke.KanjiStrokeRepository
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class KanjiDataTest {
	@Test
	fun `initial dataset contains ten unique kanji`() {
		assertEquals(10, KanjiData.all.size)
		assertEquals(10, KanjiData.all.map { it.character }.toSet().size)
	}

	@Test
	fun `getByCategory only returns kanji from the requested category`() {
		val kanji = KanjiData.getByCategory(KanjiCategory.NATURE)

		assertEquals(4, kanji.size)
		assertTrue(kanji.all { it.category == KanjiCategory.NATURE })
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
