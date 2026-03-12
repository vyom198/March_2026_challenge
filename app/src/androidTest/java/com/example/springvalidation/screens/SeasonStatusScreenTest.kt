package com.example.springvalidation.screens

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.assertIsOff
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.example.springvalidation.ui.theme.SpringValidationTheme
import org.junit.Rule
import org.junit.Test

class SeasonStatusScreenTest {
    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun loadingState_isDisplayedCorrectly() {
        // Start the app
        composeTestRule.setContent {
            SpringValidationTheme {
              SeasonStatusScreen()
           }
        }
        // Verify loading state
        composeTestRule.onNodeWithTag("loading_indicator").assertIsDisplayed()

        composeTestRule.onNodeWithTag("spring_mode_toggle")
            .assertIsNotEnabled()

        composeTestRule.onNodeWithText("Checking season status…").assertExists()

    }
    @Test
    fun winterState_isDisplayedCorrectly(){
        composeTestRule.setContent {
            SpringValidationTheme {
                SeasonStatusScreen()

            }
        }

        composeTestRule.waitUntil(4000){
            composeTestRule.onAllNodesWithTag("loading_indicator").fetchSemanticsNodes().isEmpty()
        }

        composeTestRule.onNodeWithTag("spring_mode_toggle")
            .assertIsEnabled().assertIsOff()

        composeTestRule.onNodeWithTag("loading_indicator").assertDoesNotExist()

        composeTestRule.onNodeWithContentDescription(
           "Winter scene"
        ).assertIsDisplayed()
        composeTestRule.onNodeWithText("Waiting for spring").assertExists()
    }

    @Test
    fun springState_isDisplayedCorrectly(){
        composeTestRule.setContent {
            SpringValidationTheme {
                SeasonStatusScreen()
            }
        }

        composeTestRule.waitUntil(4000){
            composeTestRule.onAllNodesWithTag("loading_indicator").fetchSemanticsNodes().isEmpty()
        }

        composeTestRule.onNodeWithTag("spring_mode_toggle")
            .assertIsEnabled().performClick()

        composeTestRule.onNodeWithTag("loading_indicator").assertDoesNotExist()

        composeTestRule.onNodeWithContentDescription(
            "Spring scene"
        ).assertIsDisplayed()
        composeTestRule.onNodeWithText("Spring is here").assertExists()

    }
}