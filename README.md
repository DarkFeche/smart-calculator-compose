# Smart Calculator (Jetpack Compose)

A clean, reactive Android calculator built with **Kotlin**, **Jetpack Compose**, and **Material Design 3**. Developed as a focused project to demonstrate modern declarative UI, unidirectional state management, defensive input validation, and efficient list rendering.

## Key Features

* **Reactive UI & State Management:** Uses `remember`, `mutableStateOf`, and `mutableStateListOf` to trigger automatic recomposition without manual view manipulation.
* **Type-Safe Operations:** Implements a Kotlin `enum class` (`Operacion`) for arithmetic operations (`+`, `-`, `×`, `÷`) instead of error-prone string comparisons.
* **Defensive Error Handling:** Validates numeric inputs, prevents crashes on empty or invalid fields, and catches division-by-zero attempts with immediate visual feedback (`isError` states) that clears automatically as the user types.
* **Calculation History:** Displays recent calculations in reverse chronological order using `LazyColumn` for memory-efficient list rendering, complete with a quick-clear action.
* **Modern Styling:** Built entirely with native **Material 3** components (`OutlinedTextField`, `FilterChip`, `Card`, `OutlinedButton`).

## Tech Stack

* **Language:** Kotlin
* **UI Framework:** Jetpack Compose (Declarative UI)
* **Design System:** Material Design 3
* **IDE & Build:** Android Studio / Gradle
* **Minimum SDK:** API 24 (Android 7.0)

## Preview

> *Add a screenshot of the app running on your device or emulator here.*
> ```markdown
> ![Smart Calculator Screenshot](docs/screenshot.png)
> ```

## Getting Started

1. Clone the repository:
   ```bash
   git clone [https://github.com/DarkFeche/smart-calculator-compose.git](https://github.com/DarkFeche/smart-calculator-compose.git)
