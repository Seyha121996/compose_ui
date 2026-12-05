package com.example.mycomposeapp.domain.usecase

import com.example.mycomposeapp.domain.repository.QuoteRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ObserveQuotesUseCase(
    private val quoteRepository: QuoteRepository,
) {
    // Operators transform each value as it passes through (Dart: stream.map).
    operator fun invoke(): Flow<String> =
        quoteRepository.observeQuotes()
            .map { quote -> "“$quote”" }
}
