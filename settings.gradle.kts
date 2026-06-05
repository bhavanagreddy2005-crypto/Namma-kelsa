# Namma Kelesa - Local Job Marketplace

Namma Kelesa (ನಮ್ಮ ಕೆಲಸ - "Our Work") is an Android application that connects local workers with people who need services. Built with modern Android technologies including Jetpack Compose, Firebase, Gemini AI, and Google Maps.

## Features

- **User Authentication** — Login/Register with Firebase Auth
- **Job Listings** — Browse, search, filter, and post jobs by category
- **AI Chatbot** — Get help finding jobs and services via Gemini AI
- **Nearby Jobs Map** — View open jobs near your location on Google Maps
- **Real-time Updates** — Firestore real-time listeners for instant job updates

## Tech Stack

| Layer | Technology |
|---|---|
| UI | Jetpack Compose + Material 3 |
| Architecture | MVVM + Repository pattern |
| DI | Hilt (Dagger) |
| Navigation | Navigation Compose (type-safe) |
| Auth | Firebase Authentication |
| Database | Cloud Firestore |
| AI | Google Gemini 1.5 Flash |
| Maps | Google Maps Compose SDK |
| Location | Fused Location Provider |
| Serialization | Kotlin Serialization |

## Project Structure

```
app/src/main/java/com/nammakelesa/
├── NammaKelesaApp.kt          # Hilt Application class
├── MainActivity.kt             # Single Activity entry point
├── navigation/
│   ├── Destinations.kt         # Type-safe route definitions
│   └── NavGraph.kt             # Navigation graph + bottom bar
├── data/
│   ├── model/
│   │   ├── User.kt
│   │   ├── Job.kt
│   │   └── ChatMessage.kt
│   └── repository/
│       ├── AuthRepository.kt   # Firebase Auth operations
│       ├── JobRepository.kt    # Firestore CRUD + geo queries
│       └── ChatRepository.kt   # Gemini AI chat session
├── di/
│   └── AppModule.kt            # Hilt dependency providers
└── ui/
    ├── theme/                   # Material 3 theme
    ├── auth/                    # Login + Register screens
    ├── jobs/                    # Job list, create, detail screens
    ├── chatbot/                 # AI chatbot screen
    └── maps/                    # Google Maps nearby jobs
```

## Setup Instructions

### Prerequisites

- Android Studio Hedgehog (2023.1.1) or later
- JDK 17
- Android SDK 35 (API level 35)
- A Google account for Firebase and GCP services

### Step 1: Clone and Open

Open the `namma_kelesa` folder in Android Studio.

### Step 2: Firebase Setup

1. Go to [Firebase Console](https://console.firebase.google.com/)
2. Create a new project (e.g., "NammaKelesa")
3. Add an Android app with package name: `com.nammakelesa`
4. Download the generated `google-services.json`
5. Replace the placeholder file at `app/google-services.json` with your downloaded file
6. In Firebase Console, enable:
   - **Authentication** → Sign-in method → Email/Password (enable it)
   - **Cloud Firestore** → Create database → Start in **test mode**

#### Firestore Security Rules (for production)

```
rules_version = '2';
service cloud.firestore {
  match /databases/{database}/documents {
    match /users/{userId} {
      allow read: if request.auth != null;
      allow write: if request.auth != null && request.auth.uid == userId;
    }
    match /jobs/{jobId} {
      allow read: if request.auth != null;
      allow create: if request.auth != null;
      allow update, delete: if request.auth != null
        && resource.data.postedBy == request.auth.uid;
    }
  }
}
```

### Step 3: Google Maps API Key

1. Go to [Google Cloud Console](https://console.cloud.google.com/)
2. Enable the **Maps SDK for Android** API
3. Create an API key (restrict to Android apps with package `com.nammakelesa`)
4. Add the key to `gradle.properties`:
   ```
   MAPS_API_KEY=AIzaSy...your_key_here
   ```

### Step 4: Gemini AI API Key

1. Go to [Google AI Studio](https://aistudio.google.com/app/apikey)
2. Create an API key
3. Add the key to `gradle.properties`:
   ```
   GEMINI_API_KEY=AIzaSy...your_key_here
   ```

### Step 5: Build and Run

```bash
# Sync project in Android Studio, then:
./gradlew assembleDebug

# Or simply click Run ▶ in Android Studio
```

## Configuration Summary

| Config | File | Key |
|---|---|---|
| Firebase | `app/google-services.json` | Download from Firebase Console |
| Maps API | `gradle.properties` | `MAPS_API_KEY=...` |
| Gemini API | `gradle.properties` | `GEMINI_API_KEY=...` |

## Screens

| Screen | Description |
|---|---|
| **Login** | Email/password sign-in with gradient UI |
| **Register** | Full registration with worker/skill selection |
| **Job List** | Searchable, filterable job cards with categories |
| **Create Job** | Form to post new jobs with category dropdown |
| **Job Detail** | Full job information with apply button |
| **AI Chat** | Conversational chatbot powered by Gemini |
| **Map** | Google Maps showing nearby open jobs as markers |

## Architecture Decisions

- **Type-safe navigation** using Kotlin Serialization `@Serializable` route objects
- **Single-activity** architecture with Compose navigation
- **Repository pattern** abstracts Firebase from ViewModels
- **Hilt DI** for testability and clean dependency management
- **StateFlow** for reactive UI state management
- **Haversine formula** for client-side geo-distance filtering

## License

This project is for educational and demonstration purposes.
