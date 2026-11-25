package com.pguillen.japanesen5.vocabulary.study.model

data class VocabularyStudySessionConfig(
	val questionCount: VocabularyStudyQuestionCount,
	val japaneseMode: VocabularyStudyJapaneseMode,
	val direction: VocabularyStudyDirection,
)
