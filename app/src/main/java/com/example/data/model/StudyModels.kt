package com.example.data.model

enum class AppTab {
    LESSONS,
    EXAM,
    ANSWER_KEY
}

enum class ExamPhase {
    LOBBY,
    IN_PROGRESS,
    RESULTS
}

enum class QuestionType(val titleFa: String, val badgeFa: String) {
    MULTIPLE_CHOICE("چهارگزینه‌ای", "۴ گزینه‌ای"),
    FILL_IN_BLANK("جای خالی", "خانه خالی"),
    TRUE_FALSE("صحیح و غلط", "صحیح / غلط"),
    DESCRIPTIVE("تشریحی", "تشریحی")
}

data class AlphabetLetter(
    val uppercase: Char,
    val lowercase: Char,
    val persianName: String,
    val persianSoundHint: String,
    val isVowel: Boolean,
    val exampleWord: String,
    val exampleMeaningFa: String
)

data class BilingualExample(
    val english: String,
    val persian: String
)

data class GrammarRule(
    val titleFa: String,
    val explanationFa: String,
    val examples: List<BilingualExample>,
    val tipFa: String? = null
)

data class LessonModule(
    val id: String,
    val number: Int,
    val titleFa: String,
    val subtitleFa: String,
    val tagFa: String,
    val estimatedMinutes: Int,
    val rules: List<GrammarRule>
)

data class QuizQuestion(
    val id: Int,
    val type: QuestionType,
    val topicFa: String,
    val promptFa: String,
    val promptEn: String? = null,
    val options: List<String> = emptyList(),
    val correctOptionIndex: Int? = null,
    val acceptedFillAnswers: List<String> = emptyList(),
    val fillHintFa: String? = null,
    val correctTrueFalse: Boolean? = null,
    val modelAnswer: String,
    val descriptiveRequiredGroups: List<List<String>> = emptyList(),
    val isOpenEndedSelfCheck: Boolean = false,
    val explanationFa: String
)

enum class AnswerStatus {
    UNANSWERED,
    CORRECT,
    INCORRECT
}

data class QuestionEvaluation(
    val question: QuizQuestion,
    val userAnswerDisplay: String,
    val status: AnswerStatus,
    val isSmartEvaluatedDescriptive: Boolean = false
)
