# Feature Specification: User Profile & Settings Screen

## 1. Overview
The **User Profile & Settings Screen** provides users with an intuitive interface to manage their account profile details (avatar, username, email) and app preferences (Dark/Light theme toggle, notifications toggle, and logout action).

## 2. Requirements & User Stories
- **US-01 (Profile View)**: Users can see their avatar with initials, full name, email, and member status.
- **US-02 (Edit Username)**: Users can edit their displayed username with immediate state reflection.
- **US-03 (Theme Toggle)**: Users can toggle between Light and Dark mode.
- **US-04 (Notification Toggle)**: Users can enable or disable push notification preferences.
- **US-05 (Logout Action)**: Users can click Logout to return to the Login screen.

## 3. Architecture & State Management
- **Screen Route**: `ProfileRoute` and `ProfileScreen`
- **ViewModel**: `ProfileViewModel` using `StateFlow<ProfileUiState>`
- **UiState**:
  ```kotlin
  data class ProfileUiState(
      val username: String = "Tha Seyha",
      val email: String = "seyha@example.com",
      val isDarkMode: Boolean = false,
      val notificationsEnabled: Boolean = true,
      val isLoading: Boolean = false,
  )
  ```

## 4. Work Breakdown (Tickets)
- **Ticket 001**: Data Models & `ProfileViewModel` with `ProfileUiState`
- **Ticket 002**: `ProfileScreen` Composable UI layout & Material 3 components
- **Ticket 003**: Navigation integration in `MainActivity.kt` & Compose Preview verification
