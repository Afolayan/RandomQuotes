package com.afolayanseyi.randomquotes.domain

import com.afolayanseyi.randomquotes.data.model.RandomQuote
import kotlinx.coroutines.flow.Flow

interface RandomQuoteRepository {
    fun getRandomQuotes(): Flow<List<RandomQuote>>

    fun fetchNewRandomQuote(): Flow<Result<RandomQuote>>
}
