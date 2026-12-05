package com.example.mycomposeapp.data.repository

import com.example.mycomposeapp.domain.repository.QuoteRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

class QuoteRepositoryImpl : QuoteRepository {

    private val quotes = listOf(
        "Build systems, not goals.",
        "Get 1% better every day.",
        "Wealth is the money you don't see.",
        "In chaos there is opportunity.",
    )

    /**
     * `flow { }` builder (Dart: async* { yield ... }).
     * This is a COLD flow: nothing runs until someone calls collect().
     * Every collector gets its own fresh copy starting from index 0.
     * `flowOn(Dispatchers.IO)` ensures execution off the Main Thread.
     */
    override fun observeQuotes(): Flow<String> = flow {
        var index = 0
        while (true) {
            emit(quotes[index % quotes.size]) // Dart: yield
            index++
            delay(3_000)
        }
    }.flowOn(Dispatchers.IO)
}
