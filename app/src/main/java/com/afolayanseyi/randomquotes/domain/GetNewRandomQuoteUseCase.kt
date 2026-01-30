package com.afolayanseyi.randomquotes.domain

import javax.inject.Inject

class GetNewRandomQuoteUseCase @Inject constructor(
    private val repository: RandomQuoteRepository
) {
    operator fun invoke() = repository.fetchNewRandomQuote()
}
