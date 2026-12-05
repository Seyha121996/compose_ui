# ADR 0001: Architecture Overview & State Management

## Context
`my_compose_app` is built using modern Jetpack Compose for Android UI with Kotlin Coroutines and StateFlow.

## Decision
1. Use **Clean Architecture** with strict separation between `domain`, `data`, and `presentation`.
2. Manage state using `StateFlow` and unidirectional data flow in ViewModels.
3. Use manual dependency injection via `AppContainer` for lightweight scoping.

## Consequences
- Predictable UI state rendering with Jetpack Compose.
- Simplified unit testing of UseCases and Repositories without Android framework dependencies.
