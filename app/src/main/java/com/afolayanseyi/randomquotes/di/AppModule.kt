package com.afolayanseyi.randomquotes.di

import com.afolayanseyi.randomquotes.data.RandomQuoteRepositoryImpl
import com.afolayanseyi.randomquotes.domain.RandomQuoteRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers


@InstallIn(SingletonComponent::class)
@Module
object AppModule {

    @Provides
    fun providesIoDispatcher(): CoroutineDispatcher = Dispatchers.IO

    @Provides
    fun providesRepository(randomQuoteRepositoryImpl: RandomQuoteRepositoryImpl): RandomQuoteRepository =
        randomQuoteRepositoryImpl
}
