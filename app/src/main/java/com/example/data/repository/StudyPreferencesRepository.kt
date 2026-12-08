package com.example.data.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.studyDataStore: DataStore<Preferences> by preferencesDataStore(name = "english_study_prefs")

data class StudyStats(
    val bestScore: Int = 0,
    val lastScore: Int = 0,
    val totalExamsTaken: Int = 0,
    val completedLessonIds: Set<String> = emptySet()
)

class StudyPreferencesRepository(private val context: Context) {

    private object Keys {
        val BEST_SCORE = intPreferencesKey("best_score")
        val LAST_SCORE = intPreferencesKey("last_score")
        val TOTAL_EXAMS = intPreferencesKey("total_exams_taken")
        val COMPLETED_LESSONS = stringSetPreferencesKey("completed_lessons")
    }

    val studyStatsFlow: Flow<StudyStats> = context.studyDataStore.data.map { prefs ->
        StudyStats(
            bestScore = prefs[Keys.BEST_SCORE] ?: 0,
            lastScore = prefs[Keys.LAST_SCORE] ?: 0,
            totalExamsTaken = prefs[Keys.TOTAL_EXAMS] ?: 0,
            completedLessonIds = prefs[Keys.COMPLETED_LESSONS] ?: emptySet()
        )
    }

    suspend fun recordExamResult(scoreOutOf30: Int, isFullExam: Boolean) {
        context.studyDataStore.edit { prefs ->
            prefs[Keys.TOTAL_EXAMS] = (prefs[Keys.TOTAL_EXAMS] ?: 0) + 1
            if (isFullExam) {
                prefs[Keys.LAST_SCORE] = scoreOutOf30
                val currentBest = prefs[Keys.BEST_SCORE] ?: 0
                if (scoreOutOf30 > currentBest) {
                    prefs[Keys.BEST_SCORE] = scoreOutOf30
                }
            }
        }
    }

    suspend fun toggleLessonCompleted(lessonId: String) {
        context.studyDataStore.edit { prefs ->
            val current = prefs[Keys.COMPLETED_LESSONS] ?: emptySet()
            prefs[Keys.COMPLETED_LESSONS] = if (lessonId in current) {
                current - lessonId
            } else {
                current + lessonId
            }
        }
    }
}
