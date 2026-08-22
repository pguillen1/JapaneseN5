package com.pguillen.japanesen5.session.model

import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory

data class StudySession(
	val category: VocabularyCategory,
	val questions: List<StudyQuestion>,
	val config: StudySessionConfig,
)
