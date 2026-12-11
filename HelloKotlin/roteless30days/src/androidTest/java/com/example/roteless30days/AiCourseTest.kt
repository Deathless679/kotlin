package com.example.roteless30days

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToIndex
import androidx.compose.ui.test.onNodeWithTag
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class AiCourseTest {
    @get:Rule
    val compose = createAndroidComposeRule<MainActivity>()

    @Test
    fun opensAndClosesFirstLessonAndReachesLastLesson() {
        fun text(id: Int) = compose.activity.getString(id)

        compose.onNodeWithText(text(R.string.app_name)).assertIsDisplayed()
        compose.onNodeWithText(text(R.string.day_1_title)).assertIsDisplayed()
        val description = compose.onNodeWithText(text(R.string.day_1_description))
        description.assertDoesNotExist()

        compose.onAllNodesWithText(text(R.string.expand))[0].performClick()
        description.assertIsDisplayed()
        compose.onNodeWithText(text(R.string.collapse)).performClick()
        description.assertDoesNotExist()

        compose.onNodeWithTag("course_lessons").performScrollToIndex(29)
        compose.onNodeWithText(text(R.string.day_30_title)).assertIsDisplayed()
    }
}
