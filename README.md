# SpendSense - Smart Expense Manager

SpendSense is a production-ready Android application designed for personal finance and expense management. Built with modern Android technologies, it provides a seamless and intuitive experience for tracking spending patterns and managing budgets.

## Features

- **Dashboard**: Overview of total balance, income, expenses, and budget progress.
- **Transaction Tracking**: Add, edit, and delete income and expense transactions.
- **Analytics**: Visualize spending by category and track monthly trends with interactive charts.
- **Budget Management**: Set and monitor monthly budget limits.
- **Transaction History**: Search and filter through past transactions.
- **Offline First**: All data is stored locally using Room Database.

## Tech Stack

- **Language**: Kotlin
- **UI**: Jetpack Compose
- **Architecture**: MVVM
- **Database**: Room (SQLite)
- **Dependency Injection**: Hilt
- **Async**: Coroutines & Flow
- **Charts**: Vico Chart Library
- **Navigation**: Jetpack Navigation Compose

## Setup Instructions

1.  **Clone the Repository**: Open the project in Android Studio.
2.  **Sync Gradle**: Let Android Studio download dependencies and sync the project.
3.  **Run**: Click the "Run" button to deploy the app to an emulator or physical device (Minimum SDK 28).

## Project Structure

- `data/`: Local database setup, entities, and repositories.
- `di/`: Hilt modules for dependency injection.
- `ui/`: Compose screens, components, and theming.
- `util/`: Utility classes for date and currency.

## License

This project is licensed under the MIT License.
