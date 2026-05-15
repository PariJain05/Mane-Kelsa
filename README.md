# Mane-Kelsa

Mane-Kelsa is an Android application designed for location-based worker discovery. It connects users with local service providers like maids, plumbers, and other domestic help. The app provides a seamless and secure platform for users to find the help they need right in their neighborhood.

## Features

*   **Phone Authentication:** Secure and easy login/registration using Firebase OTP Phone Authentication.
*   **Location-Based Discovery:** Integrates with Google Maps to help users find nearby workers and service providers.
*   **Real-time Database:** Utilizes Firebase Firestore and Realtime Database for quick and persistent data storage.
*   **Modern UI:** Built entirely with Jetpack Compose for a responsive, declarative, and beautiful user interface.
*   **Dependency Injection:** Uses Dagger-Hilt for robust dependency management and scalable architecture.
*   **Image Loading:** Efficient image caching and loading using Coil.

## Tech Stack

*   **Language:** Kotlin
*   **UI Toolkit:** Jetpack Compose
*   **Architecture:** MVVM (Model-View-ViewModel) recommended
*   **Dependency Injection:** Dagger-Hilt
*   **Backend & Authentication:** Firebase (Auth, Firestore, Storage, Messaging)
*   **Mapping:** Google Maps Compose & Google Play Services Location
*   **Image Loading:** Coil

## Prerequisites

Before running the project, make sure you have the following installed:
*   [Android Studio](https://developer.android.com/studio) (Latest version recommended)
*   Java Development Kit (JDK) 17

## Getting Started

1.  **Clone the repository**
    ```bash
    git clone https://github.com/PariJain05/Mane-Kelsa.git
    cd Mane-Kelsa
    ```

2.  **Open the project**
    *   Open Android Studio.
    *   Select "Open an existing Android Studio project".
    *   Navigate to the cloned repository and select it.

3.  **Firebase Setup**
    *   Go to the [Firebase Console](https://console.firebase.google.com/).
    *   Create a new project or select an existing one.
    *   Add an Android app to the project with the package name `com.example.manekelsaapp`.
    *   Download the `google-services.json` file.
    *   Place the `google-services.json` file inside the `app/` directory of the project.
    *   Enable **Phone Authentication** in the Firebase Authentication providers.
    *   Enable **Firestore Database**.

4.  **Google Maps API Key**
    *   Get a Google Maps API Key from the [Google Cloud Console](https://console.cloud.google.com/).
      

5.  **Build and Run**
    *   Sync the project with Gradle files.
    *   Click the "Run" button in Android Studio or use the terminal:
        ```bash
        ./gradlew assembleDebug
        ```

## Architecture

This project follows modern Android development practices, leveraging a reactive UI with Jetpack Compose and state management via ViewModels. Dependency Injection is handled by Hilt, which simplifies the process of providing dependencies to Android components.

## License

This project is licensed under the [MIT License](LICENSE) - see the LICENSE file for details. (Update this as needed).
