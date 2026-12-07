# Konkani Sentiment Analysis

An Android application that analyzes text written in **Romanized Konkani** and classifies its sentiment as **Positive**, **Negative**, or **Neutral**. The app includes Firebase email/password authentication, a text-entry screen, sentiment results, and a local search-history feature.

## Features

- **User Registration:** Create an account with a name, email address, and password.
- **User Login:** Sign in using Firebase Authentication.
- **Automatic Sign-in:** Existing authenticated users are redirected to the home screen.
- **Konkani Text Analysis:** Enter Romanized Konkani text for sentiment classification.
- **Three Sentiment Results:** Display Positive, Negative, or Neutral based on the words detected in the input.
- **Search History:** Save submitted text locally using Android SharedPreferences.
- **Profile:** Display the signed-in user's name and email address.
- **Logout:** Sign out through Firebase Authentication. The current implementation also clears the locally saved search history.

## How Sentiment Analysis Works

The current implementation uses a **keyword-based approach** in `SearchActivity.java`. It checks the entered text against two lists of Romanized Konkani keywords:

1. If a positive keyword is found, the app displays **Positive 😀**.
2. Otherwise, if a negative keyword is found, the app displays **Negative 😞**.
3. If neither list contains a matching keyword, the app displays **Neutral 😐**.

The positive and negative keyword lists are defined directly in the `getKeywordBasedSentiment()` method.

> **Note:** This version uses rule-based keyword matching. It does not currently run a TensorFlow Lite or machine-learning model. Because the implementation uses substring matching, a keyword can match part of a longer word, and context or negation may not always be interpreted correctly.

## Technology Stack

| Technology | Usage |
|---|---|
| Java | Android application logic |
| Android Studio | Application development environment |
| Android SDK | Android application framework |
| XML | Screen layouts and UI resources |
| Firebase Authentication | Email/password registration and login |
| SharedPreferences | Local storage of search history |
| Gradle Kotlin DSL | Project and dependency configuration |
| Material Components | Android UI components |

## Application Screens

- **Splash Screen:** Displays the opening screen before navigating to login.
- **Login Screen:** Allows existing users to sign in.
- **Registration Screen:** Allows new users to create an account.
- **Home Screen:** Accepts text for sentiment analysis.
- **Search/Result Screen:** Displays the submitted text and its sentiment result.
- **History Screen:** Shows previously submitted text stored on the device.
- **User Screen:** Provides navigation to profile and logout.
- **Profile Screen:** Displays the Firebase user's name and email address.

## Application Flow

```mermaid
flowchart TD
    A["Launch App"] --> B["Splash Screen"]
    B --> C["Login / Register"]
    C --> D["Firebase Authentication"]
    D --> E["Home Screen"]
    E --> F["Enter Romanized Konkani Text"]
    F --> G["Save Input to SharedPreferences"]
    G --> H["Keyword-Based Sentiment Check"]
    H --> I{"Matching keyword?"}
    I -->|"Positive keyword"| J["Positive 😀"]
    I -->|"Negative keyword"| K["Negative 😞"]
    I -->|"No match"| L["Neutral 😐"]
    J --> M["Display Result"]
    K --> M
    L --> M
    M --> N["Home / History / Profile"]
```

## Project Structure

```text
Konkani_sentiment/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/google/konkani_sentiment/
│   │       │   ├── SplashActivity.java
│   │       │   ├── LoginActivity.java
│   │       │   ├── RegisterActivity.java
│   │       │   ├── HomeActivity.java
│   │       │   ├── SearchActivity.java
│   │       │   ├── HistoryActivity.java
│   │       │   ├── UserActivity.java
│   │       │   ├── ProfileActivity.java
│   │       │   └── MainActivity.java
│   │       ├── res/
│   │       │   ├── layout/
│   │       │   ├── drawable/
│   │       │   ├── mipmap/
│   │       │   └── values/
│   │       └── AndroidManifest.xml
│   ├── build.gradle.kts
│   └── google-services.json
├── gradle/
│   └── libs.versions.toml
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
└── README.md
```

## Requirements

- Android Studio
- Android SDK with API level 35 available
- Minimum Android version: API 23 (Android 6.0)
- Java 11 compatibility
- A Firebase project with **Email/Password Authentication** enabled

The app module configuration in this project uses `compileSdk 35`, `targetSdk 34`, and `minSdk 23`.

## Setup and Run

### 1. Clone the repository

```bash
git clone https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git
cd Konkani_sentiment
```

Replace the URL with your repository's GitHub URL.

### 2. Open the project

1. Open Android Studio.
2. Select **Open**.
3. Choose the `Konkani_sentiment` project folder.
4. Allow Gradle to sync.

### 3. Configure Firebase

1. Open the [Firebase Console](https://console.firebase.google.com/).
2. Create or select a Firebase project.
3. Add an Android app using this application ID:

   ```text
   com.google.konkani_sentiment
   ```

4. Enable **Authentication → Sign-in method → Email/Password**.
5. Download the Firebase `google-services.json` configuration file.
6. Place it inside the `app/` directory:

   ```text
   Konkani_sentiment/app/google-services.json
   ```

Use the configuration file generated for your own Firebase project.

### 4. Build and run

1. Connect an Android device with USB debugging enabled, or start an Android emulator.
2. Select the device in Android Studio.
3. Click **Run**.

You can also build the debug APK from the project root using the Gradle wrapper:

```bash
# Windows
gradlew.bat assembleDebug

# macOS / Linux
./gradlew assembleDebug
```

## Data and Privacy Notes

- Firebase Authentication handles account registration and sign-in.
- Search history is stored locally on the device using SharedPreferences.
- The current implementation does not use a remote database for search history.
- Logging out removes the locally stored `history` entry in SharedPreferences.

## Current Limitations

- Sentiment classification relies on a manually maintained keyword list.
- The current matching logic does not fully understand sentence context, sarcasm, spelling variations, or negation.
- The implementation classifies the text based on the first matching category in the method: positive keywords are checked before negative keywords.
- Search history is local to the device and is not synchronized between devices.
- The project source inspected for this README does not show an active TensorFlow Lite model integration.

## Future Improvements

- Expand and validate the Romanized Konkani sentiment vocabulary.
- Improve word matching with tokenization and word-boundary checks.
- Handle negation and sentence context.
- Explore a trained sentiment-analysis model for more context-aware predictions.
- Add options to delete individual history entries and synchronize history across devices.

## Contributing

Contributions and suggestions are welcome. You can improve the keyword vocabulary, refine the sentiment logic, enhance the UI, or propose additional features.

1. Fork the repository.
2. Create a feature branch.
3. Commit your changes.
4. Open a pull request describing your changes.

## License

No license file was present in the supplied project archive. Add a `LICENSE` file if you intend to distribute the project under a specific open-source license.
