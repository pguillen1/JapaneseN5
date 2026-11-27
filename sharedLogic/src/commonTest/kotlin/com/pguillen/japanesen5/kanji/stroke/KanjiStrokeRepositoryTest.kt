package com.pguillen.japanesen5.kanji.stroke

import com.pguillen.japanesen5.kanji.data.KanjiData
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class KanjiStrokeRepositoryTest {
	@Test
	fun `every dataset kanji has valid generated stroke geometry`() {
		KanjiData.all.forEach { kanji ->
			val data = assertNotNull(KanjiStrokeRepository.get(kanji.character))
			assertEquals(kanji.character, data.character)
			assertTrue(data.strokeCount > 0)
			assertTrue(data.strokes.all { stroke ->
				stroke.points.size >= 2 && stroke.points.all { point ->
					point.x in 0f..1f && point.y in 0f..1f
				}
			})
		}
	}

	@Test
	fun `generated stroke data preserves expected stroke counts`() {
		assertEquals(1, KanjiStrokeRepository.get("一")?.strokeCount)
		assertEquals(2, KanjiStrokeRepository.get("二")?.strokeCount)
		assertEquals(3, KanjiStrokeRepository.get("三")?.strokeCount)
		assertEquals(4, KanjiStrokeRepository.get("日")?.strokeCount)
		assertEquals(4, KanjiStrokeRepository.get("月")?.strokeCount)
		assertEquals(6, KanjiStrokeRepository.get("年")?.strokeCount)
		assertEquals(3, KanjiStrokeRepository.get("山")?.strokeCount)
		assertEquals(3, KanjiStrokeRepository.get("川")?.strokeCount)
		assertEquals(4, KanjiStrokeRepository.get("木")?.strokeCount)
		assertEquals(4, KanjiStrokeRepository.get("火")?.strokeCount)
	}
}
