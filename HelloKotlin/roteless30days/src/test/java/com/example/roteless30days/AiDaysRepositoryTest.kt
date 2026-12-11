package com.example.roteless30days

import com.example.roteless30days.data.AiDaysRepository
import org.junit.Assert.assertEquals
import org.junit.Test

class AiDaysRepositoryTest {
    @Test
    fun lessonsCoverThirtyDaysInOrder() {
        assertEquals((1..30).toList(), AiDaysRepository.days.map { it.day })
    }

    @Test
    fun eachLessonHasItsOwnTitleAndDescription() {
        val days = AiDaysRepository.days
        assertEquals(days.size, days.map { it.titleRes }.toSet().size)
        assertEquals(days.size, days.map { it.descriptionRes }.toSet().size)
    }
}
