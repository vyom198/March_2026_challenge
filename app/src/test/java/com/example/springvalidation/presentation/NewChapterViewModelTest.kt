package com.example.springvalidation.presentation

import assertk.Assert
import assertk.assertThat
import assertk.assertions.isFalse
import assertk.assertions.isTrue
import com.example.springvalidation.presentation.interaction.NewChapterUiAction
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class NewChapterViewModelTest {
    private lateinit var viewModel: NewChapterViewModel

    @BeforeEach
    fun setUp() {
        viewModel = NewChapterViewModel()
    }

    @Test
    fun beginButton_disabled_whenTitleIsEmpty(){
        viewModel.onAction(NewChapterUiAction.OnChapterTitleChange(" "))
        viewModel.onAction(NewChapterUiAction.OnConfidenceLevelChange(5f))
        viewModel.onAction(NewChapterUiAction.OnReadinessCheckboxChange(true))
        assertThat(viewModel.uiState.value.isBeginButtonEnabled).isFalse()
    }

    @Test
    fun beginButton_disabled_whenConfidenceBelowThreshold(){
        viewModel.onAction(NewChapterUiAction.OnChapterTitleChange("Chapter 1"))
        viewModel.onAction(NewChapterUiAction.OnConfidenceLevelChange(3f))
        viewModel.onAction(NewChapterUiAction.OnReadinessCheckboxChange(true))
        assertThat(viewModel.uiState.value.isBeginButtonEnabled).isFalse()
    }

    @Test
    fun beginButton_enabled_whenConfidenceAtThreshold(){
        viewModel.onAction(NewChapterUiAction.OnChapterTitleChange("Chapter 1"))
        viewModel.onAction(NewChapterUiAction.OnConfidenceLevelChange(4f))
        viewModel.onAction(NewChapterUiAction.OnReadinessCheckboxChange(true))
        assertThat(viewModel.uiState.value.isBeginButtonEnabled).isTrue()
    }

    @Test
    fun beginButton_disabled_whenCheckboxIsUnchecked(){
        viewModel.onAction(NewChapterUiAction.OnChapterTitleChange("Chapter 1"))
        viewModel.onAction(NewChapterUiAction.OnConfidenceLevelChange(5f))
        viewModel.onAction(NewChapterUiAction.OnReadinessCheckboxChange(false))
        assertThat(viewModel.uiState.value.isBeginButtonEnabled).isFalse()
    }

    @Test
    fun beginButton_enabled_whenAllInputsAreValid(){
        viewModel.onAction(NewChapterUiAction.OnChapterTitleChange("Chapter 1"))
        viewModel.onAction(NewChapterUiAction.OnConfidenceLevelChange(5f))
        viewModel.onAction(NewChapterUiAction.OnReadinessCheckboxChange(true))
        assertThat(viewModel.uiState.value.isBeginButtonEnabled).isTrue()
    }

}