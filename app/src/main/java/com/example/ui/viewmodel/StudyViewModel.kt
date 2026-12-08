package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.model.AlphabetLetter
import com.example.data.model.AnswerStatus
import com.example.data.model.AppTab
import com.example.data.model.ExamPhase
import com.example.data.model.LessonModule
import com.example.data.model.QuestionEvaluation
import com.example.data.model.QuestionType
import com.example.data.model.QuizQuestion
import com.example.data.repository.EnglishCurriculumRepository
import com.example.data.repository.StudyPreferencesRepository
import com.example.data.repository.StudyStats
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class StudyUiState(
    val selectedTab: AppTab = AppTab.LESSONS,
    val alphabet: List<AlphabetLetter> = EnglishCurriculumRepository.alphabet,
    val selectedAlphabetLetter: AlphabetLetter = EnglishCurriculumRepository.alphabet.first(),
    val lessons: List<LessonModule> = EnglishCurriculumRepository.lessons,
    val activeLessonId: String? = null,
    val stats: StudyStats = StudyStats(),
    val examPhase: ExamPhase = ExamPhase.LOBBY,
    val examSectionFilter: QuestionType? = null,
    val examQuestions: List<QuizQuestion> = EnglishCurriculumRepository.questions,
    val currentQuestionIndex: Int = 0,
    val instantFeedbackMode: Boolean = false,
    val checkedPracticeQuestions: Set<Int> = emptySet(),
    val selectedMcAnswers: Map<Int, Int> = emptyMap(),
    val fillAnswers: Map<Int, String> = emptyMap(),
    val trueFalseAnswers: Map<Int, Boolean> = emptyMap(),
    val descriptiveAnswers: Map<Int, String> = emptyMap(),
    val descriptiveManualOverrides: Map<Int, Boolean> = emptyMap(),
    val showOnlyMistakesInResults: Boolean = false,
    val answerKeyFilter: QuestionType? = null,
    val answerKeySearchQuery: String = "",
    val isDarkThemeOverride: Boolean? = null
) {
    val currentQuestion: QuizQuestion?
        get() = examQuestions.getOrNull(currentQuestionIndex)

    val answeredCount: Int
        get() = examQuestions.count { q ->
            when (q.type) {
                QuestionType.MULTIPLE_CHOICE -> selectedMcAnswers.containsKey(q.id)
                QuestionType.FILL_IN_BLANK -> !fillAnswers[q.id].isNullOrBlank()
                QuestionType.TRUE_FALSE -> trueFalseAnswers.containsKey(q.id)
                QuestionType.DESCRIPTIVE -> !descriptiveAnswers[q.id].isNullOrBlank()
            }
        }
}

class StudyViewModel(application: Application) : AndroidViewModel(application) {

    private val prefsRepo = StudyPreferencesRepository(application.applicationContext)
    private val _uiState = MutableStateFlow(StudyUiState())
    val uiState: StateFlow<StudyUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            prefsRepo.studyStatsFlow.collect { stats ->
                _uiState.update { it.copy(stats = stats) }
            }
        }
    }

    fun selectTab(tab: AppTab) {
        _uiState.update { it.copy(selectedTab = tab) }
    }

    fun toggleDarkTheme(currentSystemDark: Boolean) {
        _uiState.update { state ->
            val currentDark = state.isDarkThemeOverride ?: currentSystemDark
            state.copy(isDarkThemeOverride = !currentDark)
        }
    }

    fun selectAlphabetLetter(letter: AlphabetLetter) {
        _uiState.update { it.copy(selectedAlphabetLetter = letter) }
    }

    fun openLesson(lessonId: String) {
        _uiState.update { it.copy(activeLessonId = lessonId) }
    }

    fun closeLesson() {
        _uiState.update { it.copy(activeLessonId = null) }
    }

    fun toggleLessonCompleted(lessonId: String) {
        viewModelScope.launch {
            prefsRepo.toggleLessonCompleted(lessonId)
        }
    }

    fun startExam(sectionFilter: QuestionType?, instantFeedback: Boolean) {
        val questions = EnglishCurriculumRepository.questionsForType(sectionFilter)
        _uiState.update {
            it.copy(
                selectedTab = AppTab.EXAM,
                examPhase = ExamPhase.IN_PROGRESS,
                examSectionFilter = sectionFilter,
                examQuestions = questions,
                currentQuestionIndex = 0,
                instantFeedbackMode = instantFeedback,
                checkedPracticeQuestions = emptySet(),
                selectedMcAnswers = emptyMap(),
                fillAnswers = emptyMap(),
                trueFalseAnswers = emptyMap(),
                descriptiveAnswers = emptyMap(),
                descriptiveManualOverrides = emptyMap(),
                showOnlyMistakesInResults = false
            )
        }
    }

    fun returnToExamLobby() {
        _uiState.update {
            it.copy(
                examPhase = ExamPhase.LOBBY,
                currentQuestionIndex = 0
            )
        }
    }

    fun selectMultipleChoice(questionId: Int, optionIndex: Int) {
        _uiState.update { state ->
            state.copy(
                selectedMcAnswers = state.selectedMcAnswers + (questionId to optionIndex)
            )
        }
    }

    fun updateFillAnswer(questionId: Int, text: String) {
        _uiState.update { state ->
            state.copy(
                fillAnswers = state.fillAnswers + (questionId to text)
            )
        }
    }

    fun selectTrueFalse(questionId: Int, value: Boolean) {
        _uiState.update { state ->
            state.copy(
                trueFalseAnswers = state.trueFalseAnswers + (questionId to value)
            )
        }
    }

    fun updateDescriptiveAnswer(questionId: Int, text: String) {
        _uiState.update { state ->
            state.copy(
                descriptiveAnswers = state.descriptiveAnswers + (questionId to text)
            )
        }
    }

    fun checkPracticeQuestion(questionId: Int) {
        _uiState.update { state ->
            state.copy(checkedPracticeQuestions = state.checkedPracticeQuestions + questionId)
        }
    }

    fun nextQuestion() {
        _uiState.update { state ->
            if (state.currentQuestionIndex < state.examQuestions.lastIndex) {
                state.copy(currentQuestionIndex = state.currentQuestionIndex + 1)
            } else {
                state
            }
        }
    }

    fun previousQuestion() {
        _uiState.update { state ->
            if (state.currentQuestionIndex > 0) {
                state.copy(currentQuestionIndex = state.currentQuestionIndex - 1)
            } else {
                state
            }
        }
    }

    fun jumpToQuestion(index: Int) {
        _uiState.update { state ->
            if (index in state.examQuestions.indices) {
                state.copy(currentQuestionIndex = index)
            } else {
                state
            }
        }
    }

    fun submitExam() {
        val currentState = _uiState.value
        val evaluations = currentState.examQuestions.map { evaluateQuestion(it, currentState) }
        val correctCount = evaluations.count { it.status == AnswerStatus.CORRECT }
        val isFullExam = currentState.examSectionFilter == null && currentState.examQuestions.size == 30

        _uiState.update {
            it.copy(examPhase = ExamPhase.RESULTS)
        }

        viewModelScope.launch {
            prefsRepo.recordExamResult(correctCount, isFullExam)
        }
    }

    fun toggleDescriptiveManualGrade(questionId: Int, markCorrect: Boolean) {
        _uiState.update { state ->
            state.copy(
                descriptiveManualOverrides = state.descriptiveManualOverrides + (questionId to markCorrect)
            )
        }
    }

    fun toggleShowOnlyMistakes() {
        _uiState.update { state ->
            state.copy(showOnlyMistakesInResults = !state.showOnlyMistakesInResults)
        }
    }

    fun setAnswerKeyFilter(type: QuestionType?) {
        _uiState.update { it.copy(answerKeyFilter = type) }
    }

    fun setAnswerKeySearchQuery(query: String) {
        _uiState.update { it.copy(answerKeySearchQuery = query) }
    }

    fun evaluateQuestion(question: QuizQuestion, state: StudyUiState): QuestionEvaluation {
        return when (question.type) {
            QuestionType.MULTIPLE_CHOICE -> {
                val chosenIdx = state.selectedMcAnswers[question.id]
                if (chosenIdx == null) {
                    QuestionEvaluation(question, "پاسخ داده نشده", AnswerStatus.UNANSWERED)
                } else {
                    val chosenText = question.options.getOrNull(chosenIdx).orEmpty()
                    val status = if (chosenIdx == question.correctOptionIndex) {
                        AnswerStatus.CORRECT
                    } else {
                        AnswerStatus.INCORRECT
                    }
                    QuestionEvaluation(question, chosenText, status)
                }
            }

            QuestionType.FILL_IN_BLANK -> {
                val raw = state.fillAnswers[question.id]?.trim().orEmpty()
                if (raw.isEmpty()) {
                    QuestionEvaluation(question, "پاسخ داده نشده", AnswerStatus.UNANSWERED)
                } else {
                    val normalized = normalizeAnswer(raw)
                    val isCorrect = question.acceptedFillAnswers.any {
                        normalizeAnswer(it) == normalized
                    }
                    QuestionEvaluation(
                        question,
                        raw,
                        if (isCorrect) AnswerStatus.CORRECT else AnswerStatus.INCORRECT
                    )
                }
            }

            QuestionType.TRUE_FALSE -> {
                val chosen = state.trueFalseAnswers[question.id]
                if (chosen == null) {
                    QuestionEvaluation(question, "پاسخ داده نشده", AnswerStatus.UNANSWERED)
                } else {
                    val display = if (chosen) "صحیح (True)" else "غلط (False)"
                    val isCorrect = chosen == question.correctTrueFalse
                    QuestionEvaluation(
                        question,
                        display,
                        if (isCorrect) AnswerStatus.CORRECT else AnswerStatus.INCORRECT
                    )
                }
            }

            QuestionType.DESCRIPTIVE -> {
                val raw = state.descriptiveAnswers[question.id]?.trim().orEmpty()
                val manualOverride = state.descriptiveManualOverrides[question.id]
                if (raw.isEmpty() && manualOverride == null) {
                    QuestionEvaluation(question, "پاسخ داده نشده", AnswerStatus.UNANSWERED)
                } else {
                    val isCorrect = manualOverride ?: autoEvaluateDescriptive(question, raw)
                    QuestionEvaluation(
                        question = question,
                        userAnswerDisplay = if (raw.isEmpty()) "ارزیابی دستی" else raw,
                        status = if (isCorrect) AnswerStatus.CORRECT else AnswerStatus.INCORRECT,
                        isSmartEvaluatedDescriptive = manualOverride == null
                    )
                }
            }
        }
    }

    private fun autoEvaluateDescriptive(question: QuizQuestion, rawAnswer: String): Boolean {
        val normalized = normalizeAnswer(rawAnswer)
        if (question.isOpenEndedSelfCheck) {
            val wordCount = normalized.split(" ").filter { it.isNotBlank() }.size
            return wordCount >= 3
        }
        if (question.descriptiveRequiredGroups.isEmpty()) return normalized.isNotBlank()
        return question.descriptiveRequiredGroups.all { group ->
            group.any { keyword -> normalized.contains(normalizeAnswer(keyword)) }
        }
    }

    private fun normalizeAnswer(input: String): String {
        return input
            .lowercase()
            .replace("ي", "ی")
            .replace("ك", "ک")
            .replace("’", "'")
            .replace(Regex("[.,!?؟«»\"()]"), " ")
            .replace(Regex("\\s+"), " ")
            .trim()
    }
}
