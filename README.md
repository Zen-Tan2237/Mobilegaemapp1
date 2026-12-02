# European Football Companion App

**DX1234 Mobile Game Programming — Assignment 1**  
AY2026 Semester 2

## Project Overview

European Football Companion is an Android application developed using Kotlin and Jetpack Compose.

The app provides football league standings, player statistics, match fixtures and match highlights. Users can access all four sections through a bottom navigation bar.

## App Features

### Page 1 — League Tables

Displays the 2025/26 standings for five European football leagues:

- Premier League
- La Liga
- Serie A
- Bundesliga
- Ligue 1

Users can search for clubs across all five leagues. Selecting a search result automatically switches to the correct league and displays the club's standings.

The search field also includes input validation.

### Page 2 — Player Statistics

Displays player statistics for the same five leagues.

The available categories are:

- Goals
- Assists
- Yellow Cards
- Red Cards

Users can switch between leagues and categories to view the corresponding player rankings.

### Page 3 — Fixtures

Displays football fixtures with match information such as the teams, date, kick-off time and venue.

Users can filter fixtures by league and date.

### Page 4 — Match Highlights

Displays football match highlights with league and date filtering.

Users can open available highlight links. When highlight information is unavailable, the app displays a suitable message.

## Technical Features

### Navigation and UI

- Four sections accessible through persistent bottom navigation
- Animated transitions between pages
- Light and dark theme support
- Reusable UI components and glass-style surfaces
- Saved navigation and selection state

### Networking

- Football data fetched from web APIs
- Kotlin coroutines and Dispatchers.IO for background networking
- ViewModels and StateFlow for managing UI state
- Connection and read timeouts
- Loading, success and failure states
- Retry buttons for failed requests
- Error messages for connection, timeout and JSON parsing problems
- Handling of missing or incomplete API data

### User Input

Page 1 includes a club search field with validation while typing. Search results are displayed beneath the field.

## Technologies Used

- Kotlin
- Jetpack Compose
- Android Studio
- Material Design 3
- ViewModel and StateFlow
- Kotlin Coroutines
- HttpURLConnection
- MockAPI Dog
- Git and GitHub

## How to Build and Run

1. Open the project folder in Android Studio.
2. Wait for Gradle to finish syncing.
3. Select an Android emulator or physical device running Android 13 or newer.
4. Ensure the device has an Internet connection.
5. Click **Run** to build and launch the application.
6. Use the bottom navigation bar to switch between Tables, Stats, Fixtures and Highlights.

Alternatively, with a device connected, the debug build can be installed using Gradle:

```bash
./gradlew installDebug
```

On Windows Command Prompt:

```bat
gradlew.bat installDebug
```

An Internet connection is needed to retrieve football data. The app displays an error message and a Retry button when a request fails.

## Team Contributions

The project was developed by two team members.

Andreigo:
- Implemented league standings and player statistics
- Added five-league selection
- Developed global club search and input validation
- Implemented API fetching and JSON parsing
- Added ViewModel state management, error handling and partial-data handling
- Worked on UI styling and testing for his own individual pages

Zen:
- Implemented match fixtures and highlights
- Developed league and date filtering
- Created reusable match cards and UI components
- Worked on data handling, shared theming and animations
- Added resilience features and testing
- Worked on UI styling and testing for his own individual pages

Both members collaborated on app integration and debugging.

**Both members' full names and admin numbers must be recorded in this section before submission.** The contributions should also be checked together to ensure they accurately describe the work completed.

## Screenshots

### Page 1 — League Tables - By Andreigo

![League Tables](screenshots/page1.png)

### Page 2 — Player Statistics - By Andreigo

![Player Statistics](screenshots/page2.png)

### Page 3 — Fixtures - By Zen

![Fixtures](screenshots/page3.png)

### Page 4 — Match Highlights - By Zen

![Match Highlights](screenshots/page4.png)

## Error Handling and Testing Evidence

The following screenshots demonstrate the app's handling of different conditions.

### Input Validation

![Input Validation](screenshots/input_validation.png)

### Network Failure

![Network Failure](screenshots/network_failure.png)

### Connection Timeout

![Connection Timeout](screenshots/timeout.png)

### Empty or Unavailable Data

![Empty Data](screenshots/empty_data.png)

## Generative AI Acknowledgement

OpenAI ChatGPT was used to assist with development, debugging and understanding Kotlin and Jetpack Compose concepts.

AI assistance covered the following parts of the project:

- **Page 1:** Suggestions and code examples for league selection, club searching, input validation, ViewModel integration and table styling (OpenAI, 2026).
- **Page 2:** Suggestions and code examples for displaying multiple leagues and statistics categories, API parsing and error handling (OpenAI, 2026).
- **Page 3:** Suggestions on UI Layout (OpenAI, 2026), code examples for data models and filtering.
- **Page 4:** Suggestions on UI Layout (OpenAI, 2026), code examples for data models and filtering.
- **App Theming:** Suggestions on code examples for styling. The theme is inspired by iOS "Liquid Glass" theme, AI used in analysing its style.
- **API data:** Generated JSON datasets for football standings, player statistics, match fixtures and match hightlights (OpenAI, 2026).
- **General development:** Explanations of coroutines, StateFlow, ViewModels, handling exceptions and debugging Android Studio errors (OpenAI, 2026).
- **Documentation:** Assistance drafting and organising this README (OpenAI, 2026).

AI-generated content was used as development assistance and requires review and verification. Both developers are responsible for understanding and testing the final implementation.

### AI Reference

OpenAI. (2026). *ChatGPT: European Football Companion App development assistance* [Generative AI conversation]. Retrieved 2 December 2026, from https://chatgpt.com/

Specific AI-assisted code, ideas and generated data used in the submission should be identified and cited according to NYP's Gen AI acknowledgement requirements.

## Version Control

Git and GitHub were used to track development progress.

The repository includes commits documenting feature implementation, API integration, UI updates and bug fixes.

The complete `.git` directory is included with the submitted project so the development history can be reviewed.