package com.afolayanseyi.randomquotes.domain

import javax.inject.Inject

class GetAllRandomQuotesUseCase @Inject constructor(
    private val repository: RandomQuoteRepository
) {
    operator fun invoke() = repository.getRandomQuotes()
}
