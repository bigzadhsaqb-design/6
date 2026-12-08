package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.FactCheck
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.outlined.FactCheck
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.model.AppTab
import com.example.ui.screens.AnswerKeyScreen
import com.example.ui.screens.ExamScreen
import com.example.ui.screens.LessonsScreen
import com.example.ui.theme.EnglishQuizTheme
import com.example.ui.viewmodel.StudyViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: StudyViewModel = viewModel()
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            val systemDark = isSystemInDarkTheme()
            val useDarkTheme = uiState.isDarkThemeOverride ?: systemDark

            EnglishQuizTheme(darkTheme = useDarkTheme) {
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    EnglishQuizAppShell(
                        viewModel = viewModel,
                        isDarkTheme = useDarkTheme,
                        onToggleTheme = { viewModel.toggleDarkTheme(systemDark) }
                    )
                }
            }
        }
    }
}

private data class NavDestinationItem(
    val tab: AppTab,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val navDestinations = listOf(
    NavDestinationItem(
        tab = AppTab.LESSONS,
        label = "درسنامه",
        selectedIcon = Icons.Filled.MenuBook,
        unselectedIcon = Icons.Outlined.MenuBook,
        testTag = "nav_lessons"
    ),
    NavDestinationItem(
        tab = AppTab.EXAM,
        label = "آزمون ۳۰ تایی",
        selectedIcon = Icons.Filled.Quiz,
        unselectedIcon = Icons.Outlined.Quiz,
        testTag = "nav_exam"
    ),
    NavDestinationItem(
        tab = AppTab.ANSWER_KEY,
        label = "پاسخنامه",
        selectedIcon = Icons.Filled.FactCheck,
        unselectedIcon = Icons.Outlined.FactCheck,
        testTag = "nav_answer_key"
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EnglishQuizAppShell(
    viewModel: StudyViewModel,
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 600.dp

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            contentWindowInsets = WindowInsets.safeDrawing,
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = "آموزش و آزمون انگلیسی",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                    },
                    actions = {
                        IconButton(
                            onClick = onToggleTheme,
                            modifier = Modifier.testTag("theme_toggle_button")
                        ) {
                            Icon(
                                imageVector = if (isDarkTheme) Icons.Filled.LightMode else Icons.Filled.DarkMode,
                                contentDescription = if (isDarkTheme) "حالت روشن" else "حالت شب"
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.background,
                        titleContentColor = MaterialTheme.colorScheme.onBackground
                    )
                )
            },
            bottomBar = {
                if (!useRail) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        navDestinations.forEach { dest ->
                            val selected = uiState.selectedTab == dest.tab
                            NavigationBarItem(
                                selected = selected,
                                onClick = { viewModel.selectTab(dest.tab) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = dest.label
                                    )
                                },
                                label = {
                                    Text(
                                        text = dest.label,
                                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                                    )
                                },
                                modifier = Modifier.testTag(dest.testTag)
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        navDestinations.forEach { dest ->
                            val selected = uiState.selectedTab == dest.tab
                            NavigationRailItem(
                                selected = selected,
                                onClick = { viewModel.selectTab(dest.tab) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = dest.label
                                    )
                                },
                                label = { Text(dest.label) },
                                modifier = Modifier.testTag(dest.testTag)
                            )
                        }
                    }
                }

                when (uiState.selectedTab) {
                    AppTab.LESSONS -> LessonsScreen(
                        uiState = uiState,
                        onSelectLetter = viewModel::selectAlphabetLetter,
                        onOpenLesson = viewModel::openLesson,
                        onCloseLesson = viewModel::closeLesson,
                        onToggleLessonCompleted = viewModel::toggleLessonCompleted,
                        onStartFullExam = { viewModel.startExam(sectionFilter = null, instantFeedback = true) },
                        modifier = Modifier.weight(1f)
                    )

                    AppTab.EXAM -> ExamScreen(
                        uiState = uiState,
                        evaluateQuestion = { q -> viewModel.evaluateQuestion(q, uiState) },
                        onStartExam = viewModel::startExam,
                        onReturnToLobby = viewModel::returnToExamLobby,
                        onSelectMc = viewModel::selectMultipleChoice,
                        onUpdateFill = viewModel::updateFillAnswer,
                        onSelectTrueFalse = viewModel::selectTrueFalse,
                        onUpdateDescriptive = viewModel::updateDescriptiveAnswer,
                        onCheckPracticeQuestion = viewModel::checkPracticeQuestion,
                        onNextQuestion = viewModel::nextQuestion,
                        onPreviousQuestion = viewModel::previousQuestion,
                        onJumpToQuestion = viewModel::jumpToQuestion,
                        onSubmitExam = viewModel::submitExam,
                        onToggleDescriptiveGrade = viewModel::toggleDescriptiveManualGrade,
                        onToggleOnlyMistakes = viewModel::toggleShowOnlyMistakes,
                        modifier = Modifier.weight(1f)
                    )

                    AppTab.ANSWER_KEY -> AnswerKeyScreen(
                        uiState = uiState,
                        onSelectFilter = viewModel::setAnswerKeyFilter,
                        onSearchQueryChange = viewModel::setAnswerKeySearchQuery,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}
