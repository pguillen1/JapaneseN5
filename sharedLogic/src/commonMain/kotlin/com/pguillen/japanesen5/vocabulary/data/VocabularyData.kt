package com.pguillen.japanesen5.vocabulary.data

import com.pguillen.japanesen5.vocabulary.model.Vocabulary
import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory

object VocabularyData {

	val all = buildList {
		addAll(colorsVocabulary)
		addAll(weekdaysVocabulary)
		addAll(familyVocabulary)
		addAll(seasonsVocabulary)
		addAll(partsOfDayVocabulary)
		addAll(directionsVocabulary)
		addAll(positionsVocabulary)
		addAll(monthsVocabulary)
		addAll(animalsVocabulary)
		addAll(weatherVocabulary)
		addAll(peopleVocabulary)
		addAll(pronounsVocabulary)
		addAll(countriesAndLanguagesVocabulary)
		addAll(bodyVocabulary)
		addAll(clothingVocabulary)
		addAll(schoolVocabulary)
		addAll(placesVocabulary)
		addAll(transportVocabulary)
		addAll(homeVocabulary)
		addAll(foodAndDrinkVocabulary)
		addAll(objectsVocabulary)
		addAll(shoppingVocabulary)
		addAll(workVocabulary)
		addAll(natureVocabulary)
		addAll(calendarVocabulary)
		addAll(numbersVocabulary)
		addAll(demonstrativesVocabulary)
		addAll(countersVocabulary)
		addAll(timeVocabulary)
		addAll(minutesVocabulary)
		addAll(adverbsVocabulary)
		addAll(naAdjectivesVocabulary)
		addAll(iAdjectivesVocabulary)
		addAll(ruVerbsVocabulary)
		addAll(uVerbsVocabulary)
		addAll(irregularVerbsVocabulary)
	}

	fun getByCategory(category: VocabularyCategory): List<Vocabulary> =
		all.filter { it.category == category }
}