# Skill: Android Coroutines & Flow Best Practices

## Overview
Guidelines for managing asynchronous operations, concurrency, and reactive data streams using Kotlin Coroutines and StateFlow in Jetpack Compose applications.

## Key Rules & Guidelines

### 1. ViewModel Scoping
- Always launch asynchronous operations using `viewModelScope.launch { ... }`.
- Never use `GlobalScope` or block the main thread with `runBlocking`.

### 2. State Management with StateFlow
- Expose state as read-only `StateFlow<T>` from ViewModel using `.asStateFlow()`.
- Use `_uiState.update { it.copy(...) }` to perform atomic state updates.

### 3. Combining Flows (`stateIn`)
- Combine multiple reactive flows using `combine(flow1, flow2) { a, b -> ... }`.
- Convert cold flows to hot `StateFlow` using `stateIn`:
  ```kotlin
  val uiState: StateFlow<MyUiState> = combine(flow1, flow2) { a, b ->
      MyUiState(fieldA = a, fieldB = b)
  }.stateIn(
      scope = viewModelScope,
      started = SharingStarted.WhileSubscribed(5_000),
      initialValue = MyUiState(),
  )
  ```

### 4. UI Collection in Compose
- Collect `StateFlow` in Compose screens using `collectAsStateWithLifecycle()`:
  ```kotlin
  val state by viewModel.uiState.collectAsStateWithLifecycle()
  ```
