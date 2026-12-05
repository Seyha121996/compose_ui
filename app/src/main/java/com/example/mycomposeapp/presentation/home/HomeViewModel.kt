package com.example.mycomposeapp.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mycomposeapp.domain.usecase.ObserveQuotesUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.stateIn

class HomeViewModel(
    observeQuotes: ObserveQuotesUseCase,
) : ViewModel() {

    // Flow #1: emits 0, 1, 2, 3 ... once per second off main thread.
    private val sessionTimer: Flow<Long> = flow {
        var seconds = 0L
        while (true) {
            emit(seconds)
            delay(1_000)
            seconds++
        }
    }.flowOn(Dispatchers.Default)

    // Flow #2: a new quote every 3 seconds (from the repository).
    private val quotes: Flow<String> = observeQuotes()

    /**
     * combine(): whenever EITHER flow emits, build a new HomeUiState
     * from the latest value of each (Dart: Rx.combineLatest2).
     *
     * stateIn(): turns the cold Flow into a hot StateFlow that
     *  - always has a current value (initialValue) for the UI to draw
     *  - is shared by all collectors (rotating the screen doesn't restart it)
     *  - WhileSubscribed(5_000): stops 5s after the UI disappears (app in background),
     *    which saves battery; restarts when the UI comes back.
     */
    val uiState: StateFlow<HomeUiState> =
        combine(sessionTimer, quotes) { seconds, quote ->
            HomeUiState(sessionSeconds = seconds, quote = quote)
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = HomeUiState(),
        )
}
