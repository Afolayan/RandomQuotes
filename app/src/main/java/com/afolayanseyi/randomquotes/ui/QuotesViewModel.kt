package com.afolayanseyi.randomquotes.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.afolayanseyi.randomquotes.R
import com.afolayanseyi.randomquotes.data.model.RandomQuote
import com.afolayanseyi.randomquotes.domain.GetAllRandomQuotesUseCase
import com.afolayanseyi.randomquotes.domain.GetNewRandomQuoteUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.net.UnknownHostException
import javax.inject.Inject

@HiltViewModel
class QuotesViewModel @Inject constructor(
    private val getNewRandomQuoteUseCase: GetNewRandomQuoteUseCase,
    private val getAllRandomQuotesUseCase: GetAllRandomQuotesUseCase
) : ViewModel() {

    private val _quotesUiState: MutableStateFlow<RandomQuotesUiState> =
        MutableStateFlow(RandomQuotesUiState.Loading)
    val quotesUiState: StateFlow<RandomQuotesUiState> get() = _quotesUiState.asStateFlow()

    private val eventsFlow: MutableSharedFlow<UiEvent> = MutableSharedFlow(
        onBufferOverflow = BufferOverflow.DROP_OLDEST
    )
    private val _effect: Channel<UiEffects> = Channel()
    val effect = _effect.receiveAsFlow()

    init {
        viewModelScope.launch {
            eventsFlow.collect {
                handleEvents(it)
            }
        }
        getRandomQuotes()
    }

    private fun getRandomQuotes() {
        getAllRandomQuotesUseCase()
            .onEach { quotes: List<RandomQuote> ->
                _quotesUiState.update {
                    RandomQuotesUiState.Success(quotes = quotes)
                }
            }
            .launchIn(viewModelScope)
    }

    fun fetchRandomQuote() {
        viewModelScope.launch {
            getNewRandomQuoteUseCase().collectLatest { value: Result<RandomQuote> ->
                value.onFailure { error ->
                    val errorMessageId = when (error) {
                        is UnknownHostException -> R.string.offline_error_fetching_new_quote
                        else -> R.string.error_fetching_new_quote
                    }
                    sendEffect(UiEffects.ShowErrorMessage(errorMessageId))
                    _quotesUiState.update {
                        RandomQuotesUiState.Error(errorMessageId = errorMessageId)
                    }
                }
            }
        }
    }

    private fun handleEvents(event: UiEvent) {
        when(event) {
            UiEvent.OnBackClick -> {
                sendEffect(UiEffects.NavigateBack)
            }
        }
    }

    fun sendEvent(action: UiEvent) = viewModelScope.launch { eventsFlow.emit(action) }

    private fun sendEffect(effect: UiEffects) = viewModelScope.launch { _effect.send(effect) }

}

