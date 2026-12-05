package com.example.mycomposeapp.domain.repository

import kotlinx.coroutines.flow.Flow

/**
 * Returns a Flow: a stream of values over time (Dart: Stream<String>).
 * Not `suspend`, because creating a Flow is instant; values come later when collected.
 */
interface QuoteRepository {
    fun observeQuotes(): Flow<String>
}
