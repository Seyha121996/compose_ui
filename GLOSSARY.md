# Project Glossary

## Core Terms

### Clean Architecture Layers
- **Domain Layer**: Contains core business logic, models (`User`), and use cases (`LoginUseCase`).
- **Data Layer**: Handles data retrieval and persistence (`AuthRepositoryImpl`, `FakeAuthApi`).
- **Presentation Layer**: UI state and Jetpack Compose screens (`LoginScreen`, `LoginViewModel`, `HomeScreen`).

### Components & Features
- **LoginFeature**: Handles user authentication, credential validation, and session management.
- **HomeScreen**: Main feed displaying chat items, radio selections, and interactive components.
- **FakeAuthApi**: Development mock API simulating remote authentication network delays and credential checks.
