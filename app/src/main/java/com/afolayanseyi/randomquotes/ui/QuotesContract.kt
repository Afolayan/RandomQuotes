package com.afolayanseyi.randomquotes.ui

import androidx.annotation.StringRes
import com.afolayanseyi.randomquotes.data.model.RandomQuote

sealed class RandomQuotesUiState {
    data class Success(val quotes: List<RandomQuote>) : RandomQuotesUiState()
    data class Error(@StringRes val errorMessageId: Int) : RandomQuotesUiState()
    object Loading : RandomQuotesUiState()
}

sealed class UiEvent {
    object OnBackClick: UiEvent()
}
sealed class UiEffects {
    object NavigateBack: UiEffects()
    data class ShowErrorMessage(val errorMessageId: Int): UiEffects()
}
