package com.pguillen.japanesen5.session.model

data class StudySessionConfig(
	val questionCount: QuestionCount,
	val japaneseMode: JapaneseMode,
	val direction: StudyDirection,
)
