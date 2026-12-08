package com.example

import com.example.data.model.QuestionType
import com.example.data.repository.EnglishCurriculumRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
  @Test
  fun curriculum_hasAllAlphabetAnd30Questions() {
    assertEquals(26, EnglishCurriculumRepository.alphabet.size)
    assertEquals(5, EnglishCurriculumRepository.alphabet.count { it.isVowel })
    assertEquals(5, EnglishCurriculumRepository.lessons.size)
    assertEquals(30, EnglishCurriculumRepository.questions.size)
    assertEquals(10, EnglishCurriculumRepository.questionsForType(QuestionType.MULTIPLE_CHOICE).size)
    assertEquals(8, EnglishCurriculumRepository.questionsForType(QuestionType.FILL_IN_BLANK).size)
    assertEquals(6, EnglishCurriculumRepository.questionsForType(QuestionType.TRUE_FALSE).size)
    assertEquals(6, EnglishCurriculumRepository.questionsForType(QuestionType.DESCRIPTIVE).size)
    assertTrue(EnglishCurriculumRepository.questions.all { it.explanationFa.isNotBlank() })
  }
}
