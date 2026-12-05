# Task 002: Quotes Stream Integration & UI Binding

## Objective
Connect `HomeViewModel`'s live `uiState` (containing `quote` and `sessionSeconds`) to `HomeRoute` and display live quotes and session timer in `HomeScreen`.

## Acceptance Criteria
- [x] Create feature ticket in `.scratch/home-feature/002-quotes-stream-integration.md`.
- [x] Inject `HomeViewModel` in `HomeRoute` using `AppContainer.observeQuotesUseCase`.
- [x] Pass `HomeUiState` to `HomeScreen`.
- [x] Display live quote card and session timer banner at the top of the `HomeScreen` list.
- [x] Verify UI rendering and live state updates.
