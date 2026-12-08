package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.AnswerStatus
import com.example.data.model.QuestionEvaluation
import com.example.data.model.QuestionType
import com.example.data.model.QuizQuestion
import com.example.ui.components.LtrText
import com.example.ui.components.QuestionTypeBadge
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.CorrectGreenBg
import com.example.ui.theme.WrongRed
import com.example.ui.theme.WrongRedBg
import com.example.ui.viewmodel.StudyUiState

@Composable
fun ExamResultsView(
    uiState: StudyUiState,
    evaluateQuestion: (QuizQuestion) -> QuestionEvaluation,
    onReturnToLobby: () -> Unit,
    onRetakeExam: () -> Unit,
    onToggleDescriptiveGrade: (Int, Boolean) -> Unit,
    onToggleOnlyMistakes: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onReturnToLobby() }

    val evaluations = uiState.examQuestions.map(evaluateQuestion)
    val total = evaluations.size
    val correctCount = evaluations.count { it.status == AnswerStatus.CORRECT }
    val percent = if (total > 0) (correctCount * 100) / total else 0

    val feedbackTitle = when {
        percent >= 85 -> "عالی بود! تسلط فوق‌العاده‌ای داری"
        percent >= 65 -> "خیلی خوب! پایه گرامر و الفبایت قوی است"
        percent >= 40 -> "شروع خوبی است! با یک مرور کوتاه عالی می‌شوی"
        else -> "نگران نباش! بخش درسنامه را مرور کن و دوباره امتحان بده"
    }

    val displayedEvaluations = if (uiState.showOnlyMistakesInResults) {
        evaluations.filter { it.status != AnswerStatus.CORRECT }
    } else {
        evaluations
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("exam_results_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Card(
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.7f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 640.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_quiz_trophy_1796760803596),
                        contentDescription = "جام تبریک نتیجه آزمون",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(160.dp)
                            .clip(MaterialTheme.shapes.medium)
                    )

                    Text(
                        text = "$correctCount از $total ($percent٪)",
                        style = MaterialTheme.typography.displaySmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Text(
                        text = feedbackTitle,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        textAlign = TextAlign.Center
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        QuestionType.entries.forEach { qType ->
                            val typeEvals = evaluations.filter { it.question.type == qType }
                            if (typeEvals.isNotEmpty()) {
                                val typeCorrect = typeEvals.count { it.status == AnswerStatus.CORRECT }
                                Surface(
                                    shape = MaterialTheme.shapes.small,
                                    color = MaterialTheme.colorScheme.surfaceVariant,
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Column(
                                        modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        Text(
                                            text = "$typeCorrect/${typeEvals.size}",
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                        Text(
                                            text = qType.badgeFa,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            textAlign = TextAlign.Center
                                        )
                                    }
                                }
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = onReturnToLobby,
                            modifier = Modifier
                                .weight(1f)
                                .minimumInteractiveComponentSize()
                                .testTag("results_lobby_button")
                        ) {
                            Text("صفحه آزمون‌ها")
                        }
                        Button(
                            onClick = onRetakeExam,
                            modifier = Modifier
                                .weight(1f)
                                .minimumInteractiveComponentSize()
                                .testTag("results_retake_button")
                        ) {
                            Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("آزمون مجدد")
                        }
                    }
                }
            }
        }

        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 640.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "بررسی تک‌تک سوالات و پاسخنامه",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                FilterChip(
                    selected = uiState.showOnlyMistakesInResults,
                    onClick = onToggleOnlyMistakes,
                    label = { Text("فقط اشتباه‌ها") },
                    modifier = Modifier.testTag("filter_mistakes_chip")
                )
            }
        }

        if (displayedEvaluations.isEmpty()) {
            item {
                Surface(
                    shape = MaterialTheme.shapes.medium,
                    color = CorrectGreenBg,
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 640.dp)
                ) {
                    Text(
                        text = "هیچ اشتباهی وجود ندارد! همه سوالات را درست پاسخ داده‌اید.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = CorrectGreen,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(18.dp),
                        textAlign = TextAlign.Center
                    )
                }
            }
        } else {
            items(displayedEvaluations, key = { it.question.id }) { eval ->
                Box(modifier = Modifier.widthIn(max = 640.dp)) {
                    ResultReviewCard(
                        evaluation = eval,
                        onToggleDescriptiveGrade = { markCorrect ->
                            onToggleDescriptiveGrade(eval.question.id, markCorrect)
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun ResultReviewCard(
    evaluation: QuestionEvaluation,
    onToggleDescriptiveGrade: (Boolean) -> Unit
) {
    val q = evaluation.question
    val isCorrect = evaluation.status == AnswerStatus.CORRECT
    val statusColor = if (isCorrect) CorrectGreen else WrongRed
    val statusBg = if (isCorrect) CorrectGreenBg else WrongRedBg

    Card(
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, statusColor.copy(alpha = 0.45f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "سوال ${q.id}",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                    QuestionTypeBadge(type = q.type)
                }

                Surface(
                    shape = MaterialTheme.shapes.small,
                    color = statusBg
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = if (isCorrect) Icons.Filled.Check else Icons.Filled.Close,
                            contentDescription = null,
                            tint = statusColor,
                            modifier = Modifier.size(15.dp)
                        )
                        Text(
                            text = when (evaluation.status) {
                                AnswerStatus.CORRECT -> "صحیح"
                                AnswerStatus.INCORRECT -> "نادرست"
                                AnswerStatus.UNANSWERED -> "بی‌پاسخ"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = statusColor
                        )
                    }
                }
            }

            Text(
                text = q.promptFa,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold
            )

            q.promptEn?.let { en ->
                LtrText(
                    text = en,
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Surface(
                shape = MaterialTheme.shapes.small,
                color = MaterialTheme.colorScheme.surfaceVariant
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "پاسخ شما: ${evaluation.userAnswerDisplay}",
                        style = MaterialTheme.typography.bodySmall,
                        color = statusColor,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = "پاسخ صحیح: ${q.modelAnswer}",
                        style = MaterialTheme.typography.bodySmall,
                        color = CorrectGreen,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Text(
                text = "توضیح: ${q.explanationFa}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            if (q.type == QuestionType.DESCRIPTIVE) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "ارزیابی خودتان:",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    FilterChip(
                        selected = isCorrect,
                        onClick = { onToggleDescriptiveGrade(true) },
                        label = { Text("درست بود") }
                    )
                    FilterChip(
                        selected = !isCorrect,
                        onClick = { onToggleDescriptiveGrade(false) },
                        label = { Text("نیاز به مرور") }
                    )
                }
            }
        }
    }
}
