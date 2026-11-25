package com.pguillen.japanesen5.vocabulary.study.model

import com.pguillen.japanesen5.vocabulary.model.VocabularyCategory

data class VocabularyStudySession(
	val category: VocabularyCategory,
	val questions: List<VocabularyStudyQuestion>,
	val config: VocabularyStudySessionConfig,
)
