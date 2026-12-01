package com.pguillen.japanesen5.kanji.study

import com.pguillen.japanesen5.kanji.model.Kanji
import kotlin.random.Random

class KanjiStudyRunner(
	private val kanji: List<Kanji>,
	private val random: Random = Random.Default,
) {
	private var remainingKanji = emptyList<Kanji>()
	private var lastKanji: Kanji? = null

	var currentKanji: Kanji? = null
		private set

	init {
		nextKanji()
	}

	fun nextKanji(): Kanji? {
		if (kanji.isEmpty()) {
			currentKanji = null
			return null
		}

		if (remainingKanji.isEmpty()) {
			remainingKanji = shuffledRound()
		}

		currentKanji = remainingKanji.first()
		remainingKanji = remainingKanji.drop(1)
		lastKanji = currentKanji
		return currentKanji
	}

	private fun shuffledRound(): List<Kanji> {
		val round = kanji.shuffled(random).toMutableList()
		val previous = lastKanji ?: return round

		if (round.size > 1 && round.first() == previous) {
			val replacementIndex = round.indexOfFirst { it != previous }
			round[0] = round[replacementIndex].also { round[replacementIndex] = round[0] }
		}

		return round
	}
}
