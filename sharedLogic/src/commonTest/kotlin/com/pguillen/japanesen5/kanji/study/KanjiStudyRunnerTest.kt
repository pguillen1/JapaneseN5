package com.pguillen.japanesen5.kanji.study

import com.pguillen.japanesen5.kanji.model.Kanji
import com.pguillen.japanesen5.kanji.model.KanjiCategory
import kotlin.random.Random
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotEquals
import kotlin.test.assertNull

class KanjiStudyRunnerTest {
	@Test
	fun `presents every kanji once before starting another round`() {
		val kanji = sampleKanji(3)
		val runner = KanjiStudyRunner(kanji, Random(1))

		val round = buildList {
			repeat(3) { add(checkNotNull(runner.currentKanji).character).also { runner.nextKanji() } }
		}

		assertEquals(kanji.map { it.character }.toSet(), round.toSet())
	}

	@Test
	fun `reshuffles after all kanji have been presented`() {
		val kanji = sampleKanji(3)
		val runner = KanjiStudyRunner(kanji, Random(2))

		val presented = buildList {
			repeat(6) {
				add(checkNotNull(runner.currentKanji).character)
				runner.nextKanji()
			}
		}

		assertEquals(kanji.map { it.character }.toSet(), presented.take(3).toSet())
		assertEquals(kanji.map { it.character }.toSet(), presented.drop(3).toSet())
	}

	@Test
	fun `avoids repeating the last kanji between rounds when possible`() {
		val runner = KanjiStudyRunner(sampleKanji(2), Random(3))
		var previous: String? = null

		repeat(20) {
			val current = checkNotNull(runner.currentKanji).character
			if (previous != null) {
				assertNotEquals(previous, current)
			}
			previous = current
			runner.nextKanji()
		}
	}

	@Test
	fun `keeps presenting a single kanji`() {
		val runner = KanjiStudyRunner(sampleKanji(1), Random(4))

		repeat(4) {
			assertEquals("K0", runner.currentKanji?.character)
			runner.nextKanji()
		}
	}

	@Test
	fun `has no current kanji for an empty category`() {
		val runner = KanjiStudyRunner(emptyList(), Random(5))

		assertNull(runner.currentKanji)
		assertNull(runner.nextKanji())
	}

	private fun sampleKanji(count: Int): List<Kanji> =
		List(count) { index ->
			Kanji(
				character = "K$index",
				category = KanjiCategory.LESSON_8,
				meanings = listOf("meaning $index"),
				onyomi = emptyList(),
				kunyomi = emptyList(),
				examples = emptyList(),
			)
		}
}
