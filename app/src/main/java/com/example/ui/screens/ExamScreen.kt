package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.FactCheck
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.outlined.HelpOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.model.AnswerStatus
import com.example.data.model.ExamPhase
import com.example.data.model.QuestionEvaluation
import com.example.data.model.QuestionType
import com.example.data.model.QuizQuestion
import com.example.ui.components.LtrText
import com.example.ui.components.QuestionTypeBadge
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.CorrectGreenBg
import com.example.ui.theme.EnglishDisplayFontFamily
import com.example.ui.theme.WrongRed
import com.example.ui.theme.WrongRedBg
import com.example.ui.viewmodel.StudyUiState

@Composable
fun ExamScreen(
    uiState: StudyUiState,
    evaluateQuestion: (QuizQuestion) -> QuestionEvaluation,
    onStartExam: (QuestionType?, Boolean) -> Unit,
    onReturnToLobby: () -> Unit,
    onSelectMc: (Int, Int) -> Unit,
    onUpdateFill: (Int, String) -> Unit,
    onSelectTrueFalse: (Int, Boolean) -> Unit,
    onUpdateDescriptive: (Int, String) -> Unit,
    onCheckPracticeQuestion: (Int) -> Unit,
    onNextQuestion: () -> Unit,
    onPreviousQuestion: () -> Unit,
    onJumpToQuestion: (Int) -> Unit,
    onSubmitExam: () -> Unit,
    onToggleDescriptiveGrade: (Int, Boolean) -> Unit,
    onToggleOnlyMistakes: () -> Unit,
    modifier: Modifier = Modifier
) {
    when (uiState.examPhase) {
        ExamPhase.LOBBY -> ExamLobbyView(
            uiState = uiState,
            onStartExam = onStartExam,
            modifier = modifier
        )

        ExamPhase.IN_PROGRESS -> ActiveExamView(
            uiState = uiState,
            evaluateQuestion = evaluateQuestion,
            onReturnToLobby = onReturnToLobby,
            onSelectMc = onSelectMc,
            onUpdateFill = onUpdateFill,
            onSelectTrueFalse = onSelectTrueFalse,
            onUpdateDescriptive = onUpdateDescriptive,
            onCheckPracticeQuestion = onCheckPracticeQuestion,
            onNextQuestion = onNextQuestion,
            onPreviousQuestion = onPreviousQuestion,
            onJumpToQuestion = onJumpToQuestion,
            onSubmitExam = onSubmitExam,
            modifier = modifier
        )

        ExamPhase.RESULTS -> ExamResultsView(
            uiState = uiState,
            evaluateQuestion = evaluateQuestion,
            onReturnToLobby = onReturnToLobby,
            onRetakeExam = { onStartExam(uiState.examSectionFilter, uiState.instantFeedbackMode) },
            onToggleDescriptiveGrade = onToggleDescriptiveGrade,
            onToggleOnlyMistakes = onToggleOnlyMistakes,
            modifier = modifier
        )
    }
}

@Composable
private fun ExamLobbyView(
    uiState: StudyUiState,
    onStartExam: (QuestionType?, Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    var practiceMode by remember { mutableStateOf(true) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("exam_lobby"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 640.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "آزمون جامع زبان انگلیسی",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "از الفبا و تلفظ تا گرامر پایه و متوسط — در ۴ قالب سوال متنوع",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        item {
            Surface(
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.7f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 640.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "حالت تمرین با بررسی فوری",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (practiceMode) {
                                "بعد از هر سوال می‌توانید جواب درست و توضیح را فوراً ببینید."
                            } else {
                                "حالت آزمون واقعی: همه پاسخ‌ها در پایان آزمون تصحیح می‌شوند."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Switch(
                        checked = practiceMode,
                        onCheckedChange = { practiceMode = it },
                        modifier = Modifier.testTag("practice_mode_switch")
                    )
                }
            }
        }

        item {
            Card(
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary),
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 640.dp)
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(44.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Filled.Quiz,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onSecondary
                                )
                            }
                        }
                        Column {
                            Text(
                                text = "آزمون کامل ۳۰ سوالی",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                            Text(
                                text = "بهترین رکورد شما: ${uiState.stats.bestScore} از ۳۰",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f)
                            )
                        }
                    }

                    Text(
                        text = "شامل ۱۰ سوال ۴ گزینه‌ای، ۸ سوال جای خالی، ۶ سوال صحیح/غلط و ۶ سوال تشریحی با پاسخنامه کامل.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.9f)
                    )

                    Button(
                        onClick = { onStartExam(null, practiceMode) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.secondary,
                            contentColor = MaterialTheme.colorScheme.onSecondary
                        ),
                        shape = MaterialTheme.shapes.medium,
                        modifier = Modifier
                            .fillMaxWidth()
                            .minimumInteractiveComponentSize()
                            .testTag("start_full_exam_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.PlayArrow,
                            contentDescription = null
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("شروع آزمون ۳۰ سوالی", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        item {
            Text(
                text = "یا فقط یک بخش خاص را تمرین کنید:",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 640.dp)
                    .padding(top = 4.dp)
            )
        }

        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 640.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                SectionPracticeCard(
                    title = "بخش الف: سوالات ۴ گزینه‌ای",
                    subtitle = "۱۰ سوال (الفبا، صداها، گرامر پایه و زمان‌ها)",
                    icon = Icons.Filled.FactCheck,
                    tag = "start_section_mc",
                    onClick = { onStartExam(QuestionType.MULTIPLE_CHOICE, practiceMode) }
                )
                SectionPracticeCard(
                    title = "بخش ب: سوالات جای خالی (خانه خالی)",
                    subtitle = "۸ سوال (تایپ فعل، ضمیر، حرف تعریف و صدا)",
                    icon = Icons.Filled.EditNote,
                    tag = "start_section_fill",
                    onClick = { onStartExam(QuestionType.FILL_IN_BLANK, practiceMode) }
                )
                SectionPracticeCard(
                    title = "بخش ج: سوالات صحیح و غلط",
                    subtitle = "۶ سوال (تشخیص جملات درست و غلط)",
                    icon = Icons.Filled.CheckCircle,
                    tag = "start_section_tf",
                    onClick = { onStartExam(QuestionType.TRUE_FALSE, practiceMode) }
                )
                SectionPracticeCard(
                    title = "بخش د: سوالات تشریحی",
                    subtitle = "۶ سوال (توضیح قوانین، منفی/سوالی و ترجمه)",
                    icon = Icons.Outlined.HelpOutline,
                    tag = "start_section_desc",
                    onClick = { onStartExam(QuestionType.DESCRIPTIVE, practiceMode) }
                )
            }
        }
    }
}

@Composable
private fun SectionPracticeCard(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    tag: String,
    onClick: () -> Unit
) {
    Surface(
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.7f)),
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.medium)
            .clickable(onClick = onClick)
            .testTag(tag)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Surface(
                shape = MaterialTheme.shapes.small,
                color = MaterialTheme.colorScheme.primaryContainer,
                modifier = Modifier.size(44.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
private fun ActiveExamView(
    uiState: StudyUiState,
    evaluateQuestion: (QuizQuestion) -> QuestionEvaluation,
    onReturnToLobby: () -> Unit,
    onSelectMc: (Int, Int) -> Unit,
    onUpdateFill: (Int, String) -> Unit,
    onSelectTrueFalse: (Int, Boolean) -> Unit,
    onUpdateDescriptive: (Int, String) -> Unit,
    onCheckPracticeQuestion: (Int) -> Unit,
    onNextQuestion: () -> Unit,
    onPreviousQuestion: () -> Unit,
    onJumpToQuestion: (Int) -> Unit,
    onSubmitExam: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onReturnToLobby() }

    val currentQuestion = uiState.currentQuestion ?: return
    val total = uiState.examQuestions.size
    val progress = (uiState.currentQuestionIndex + 1).toFloat() / total.coerceAtLeast(1).toFloat()
    val isCheckedInPractice = uiState.instantFeedbackMode &&
        currentQuestion.id in uiState.checkedPracticeQuestions

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 640.dp)
                .weight(1f),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                TextButton(
                    onClick = onReturnToLobby,
                    modifier = Modifier.testTag("exam_exit_button")
                ) {
                    Text("خروج از آزمون")
                }

                Text(
                    text = "سوال ${uiState.currentQuestionIndex + 1} از $total",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "پاسخ: ${uiState.answeredCount}/$total",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(50))
            )

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                contentPadding = PaddingValues(vertical = 2.dp)
            ) {
                itemsIndexed(uiState.examQuestions, key = { _, q -> q.id }) { index, q ->
                    val isCurrent = index == uiState.currentQuestionIndex
                    val isAnswered = when (q.type) {
                        QuestionType.MULTIPLE_CHOICE -> uiState.selectedMcAnswers.containsKey(q.id)
                        QuestionType.FILL_IN_BLANK -> !uiState.fillAnswers[q.id].isNullOrBlank()
                        QuestionType.TRUE_FALSE -> uiState.trueFalseAnswers.containsKey(q.id)
                        QuestionType.DESCRIPTIVE -> !uiState.descriptiveAnswers[q.id].isNullOrBlank()
                    }
                    Surface(
                        shape = CircleShape,
                        color = when {
                            isCurrent -> MaterialTheme.colorScheme.primary
                            isAnswered -> MaterialTheme.colorScheme.tertiaryContainer
                            else -> MaterialTheme.colorScheme.surfaceVariant
                        },
                        border = if (isCurrent) BorderStroke(2.dp, MaterialTheme.colorScheme.secondary) else null,
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .clickable { onJumpToQuestion(index) }
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = "${q.id}",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = when {
                                    isCurrent -> MaterialTheme.colorScheme.onPrimary
                                    isAnswered -> MaterialTheme.colorScheme.onTertiaryContainer
                                    else -> MaterialTheme.colorScheme.onSurfaceVariant
                                }
                            )
                        }
                    }
                }
            }

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(vertical = 4.dp)
            ) {
                item {
                    Card(
                        shape = MaterialTheme.shapes.large,
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.7f))
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                QuestionTypeBadge(type = currentQuestion.type)
                                Text(
                                    text = currentQuestion.topicFa,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            Text(
                                text = "سوال ${currentQuestion.id}: ${currentQuestion.promptFa}",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold
                            )

                            currentQuestion.promptEn?.let { englishLine ->
                                Surface(
                                    shape = MaterialTheme.shapes.medium,
                                    color = MaterialTheme.colorScheme.surfaceVariant,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    LtrText(
                                        text = englishLine,
                                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                        color = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(14.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                item {
                    when (currentQuestion.type) {
                        QuestionType.MULTIPLE_CHOICE -> {
                            MultipleChoiceInput(
                                question = currentQuestion,
                                selectedIndex = uiState.selectedMcAnswers[currentQuestion.id],
                                onSelect = { onSelectMc(currentQuestion.id, it) }
                            )
                        }

                        QuestionType.FILL_IN_BLANK -> {
                            FillBlankInput(
                                question = currentQuestion,
                                textValue = uiState.fillAnswers[currentQuestion.id].orEmpty(),
                                onValueChange = { onUpdateFill(currentQuestion.id, it) }
                            )
                        }

                        QuestionType.TRUE_FALSE -> {
                            TrueFalseInput(
                                selectedValue = uiState.trueFalseAnswers[currentQuestion.id],
                                onSelect = { onSelectTrueFalse(currentQuestion.id, it) }
                            )
                        }

                        QuestionType.DESCRIPTIVE -> {
                            DescriptiveInput(
                                textValue = uiState.descriptiveAnswers[currentQuestion.id].orEmpty(),
                                onValueChange = { onUpdateDescriptive(currentQuestion.id, it) }
                            )
                        }
                    }
                }

                if (uiState.instantFeedbackMode) {
                    item {
                        if (!isCheckedInPractice) {
                            FilledTonalButton(
                                onClick = { onCheckPracticeQuestion(currentQuestion.id) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .minimumInteractiveComponentSize()
                                    .testTag("practice_check_button")
                            ) {
                                Icon(Icons.Filled.Check, contentDescription = null)
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("بررسی پاسخ همین سوال")
                            }
                        }

                        AnimatedVisibility(visible = isCheckedInPractice) {
                            val eval = evaluateQuestion(currentQuestion)
                            PracticeFeedbackCard(evaluation = eval)
                        }
                    }
                }
            }
        }

        // Bottom navigation bar inside Exam
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 640.dp)
                .padding(top = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedButton(
                onClick = onPreviousQuestion,
                enabled = uiState.currentQuestionIndex > 0,
                modifier = Modifier
                    .weight(1f)
                    .minimumInteractiveComponentSize()
                    .testTag("prev_question_button")
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("قبلی")
            }

            if (uiState.currentQuestionIndex < total - 1) {
                Button(
                    onClick = onNextQuestion,
                    modifier = Modifier
                        .weight(1f)
                        .minimumInteractiveComponentSize()
                        .testTag("next_question_button")
                ) {
                    Text("بعدی")
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                }
            } else {
                Button(
                    onClick = onSubmitExam,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.tertiary,
                        contentColor = MaterialTheme.colorScheme.onTertiary
                    ),
                    modifier = Modifier
                        .weight(1.3f)
                        .minimumInteractiveComponentSize()
                        .testTag("submit_exam_button")
                ) {
                    Text("پایان و تصحیح آزمون", fontWeight = FontWeight.Bold)
                }
            }
        }

        if (uiState.currentQuestionIndex < total - 1) {
            TextButton(
                onClick = onSubmitExam,
                modifier = Modifier.testTag("early_submit_button")
            ) {
                Text("ثبت نهایی و دیدن نمره (${uiState.answeredCount} پاسخ)")
            }
        }
    }
}

@Composable
private fun MultipleChoiceInput(
    question: QuizQuestion,
    selectedIndex: Int?,
    onSelect: (Int) -> Unit
) {
    val letters = listOf("A", "B", "C", "D")
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        question.options.forEachIndexed { idx, option ->
            val isSelected = selectedIndex == idx
            val bgColor by animateColorAsState(
                targetValue = if (isSelected) MaterialTheme.colorScheme.primaryContainer
                else MaterialTheme.colorScheme.surface,
                animationSpec = spring(),
                label = "mc_option_bg"
            )
            Surface(
                shape = MaterialTheme.shapes.medium,
                color = bgColor,
                border = BorderStroke(
                    width = if (isSelected) 2.dp else 1.dp,
                    color = if (isSelected) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.outline.copy(alpha = 0.7f)
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .minimumInteractiveComponentSize()
                    .clip(MaterialTheme.shapes.medium)
                    .clickable { onSelect(idx) }
                    .testTag("mc_option_${question.id}_$idx")
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Surface(
                        shape = CircleShape,
                        color = if (isSelected) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.surfaceVariant,
                        modifier = Modifier.size(34.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = letters.getOrElse(idx) { "${idx + 1}" },
                                fontFamily = EnglishDisplayFontFamily,
                                fontWeight = FontWeight.Bold,
                                color = if (isSelected) MaterialTheme.colorScheme.onPrimary
                                else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    val hasLatin = option.any { it in 'A'..'Z' || it in 'a'..'z' }
                    if (hasLatin) {
                        LtrText(
                            text = option,
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
                            modifier = Modifier.weight(1f)
                        )
                    } else {
                        Text(
                            text = option,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun FillBlankInput(
    question: QuizQuestion,
    textValue: String,
    onValueChange: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        OutlinedTextField(
            value = textValue,
            onValueChange = onValueChange,
            label = { Text("پاسخ جای خالی را بنویسید") },
            placeholder = {
                question.fillHintFa?.let { Text(it) }
            },
            singleLine = true,
            shape = MaterialTheme.shapes.medium,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("fill_input_${question.id}")
        )
        question.fillHintFa?.let { hint ->
            Text(
                text = "راهنما: $hint",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun TrueFalseInput(
    selectedValue: Boolean?,
    onSelect: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TrueFalseButtonCard(
            label = "صحیح (True)",
            isSelected = selectedValue == true,
            isPositive = true,
            onClick = { onSelect(true) },
            modifier = Modifier
                .weight(1f)
                .testTag("tf_true_button")
        )
        TrueFalseButtonCard(
            label = "غلط (False)",
            isSelected = selectedValue == false,
            isPositive = false,
            onClick = { onSelect(false) },
            modifier = Modifier
                .weight(1f)
                .testTag("tf_false_button")
        )
    }
}

@Composable
private fun TrueFalseButtonCard(
    label: String,
    isSelected: Boolean,
    isPositive: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val activeBg = if (isPositive) CorrectGreenBg else WrongRedBg
    val activeColor = if (isPositive) CorrectGreen else WrongRed
    Surface(
        shape = MaterialTheme.shapes.medium,
        color = if (isSelected) activeBg else MaterialTheme.colorScheme.surface,
        border = BorderStroke(
            width = if (isSelected) 2.dp else 1.dp,
            color = if (isSelected) activeColor else MaterialTheme.colorScheme.outline.copy(alpha = 0.7f)
        ),
        modifier = modifier
            .height(84.dp)
            .clip(MaterialTheme.shapes.medium)
            .clickable(onClick = onClick)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = if (isPositive) Icons.Filled.Check else Icons.Filled.Close,
                contentDescription = null,
                tint = if (isSelected) activeColor else MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = if (isSelected) activeColor else MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun DescriptiveInput(
    textValue: String,
    onValueChange: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        OutlinedTextField(
            value = textValue,
            onValueChange = onValueChange,
            label = { Text("پاسخ تشریحی خود را بنویسید") },
            placeholder = { Text("به فارسی یا انگلیسی پاسخ دهید...") },
            minLines = 3,
            maxLines = 6,
            shape = MaterialTheme.shapes.medium,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("descriptive_input")
        )
        Text(
            text = "پاسخ‌های تشریحی به صورت هوشمند بررسی می‌شوند و در پایان هم می‌توانید با پاسخ نمونه مقایسه کنید.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun PracticeFeedbackCard(evaluation: QuestionEvaluation) {
    val isCorrect = evaluation.status == AnswerStatus.CORRECT
    val bgColor = if (isCorrect) CorrectGreenBg else WrongRedBg
    val accentColor = if (isCorrect) CorrectGreen else WrongRed

    Surface(
        shape = MaterialTheme.shapes.medium,
        color = bgColor,
        border = BorderStroke(1.dp, accentColor.copy(alpha = 0.5f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = when (evaluation.status) {
                    AnswerStatus.CORRECT -> "آفرین! پاسخ شما درست است."
                    AnswerStatus.INCORRECT -> "نیاز به اصلاح دارد!"
                    AnswerStatus.UNANSWERED -> "هنوز پاسخی وارد نکرده‌اید — پاسخ نمونه را ببینید:"
                },
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = accentColor
            )
            Text(
                text = "پاسخ صحیح: ${evaluation.question.modelAnswer}",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = evaluation.question.explanationFa,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
