<div align="center">

# Social Media Android

### A native social media UI prototype built with Jetpack Compose

<p>
  <img src="https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white" alt="Kotlin"/>
  <img src="https://img.shields.io/badge/Jetpack_Compose-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white" alt="Jetpack Compose"/>
  <img src="https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white" alt="Android"/>
  <img src="https://img.shields.io/badge/Material_3-6750A4?style=for-the-badge&logo=materialdesign&logoColor=white" alt="Material 3"/>
</p>

<p>
  <img src="https://img.shields.io/badge/Min_SDK-24-555555?style=flat-square"/>
  <img src="https://img.shields.io/badge/Target_SDK-34-555555?style=flat-square"/>
  <img src="https://img.shields.io/badge/Compile_SDK-35-555555?style=flat-square"/>
  <img src="https://img.shields.io/badge/Version-1.0-555555?style=flat-square"/>
</p>

<p>
  Exploring modern Android application design through reusable components,
  declarative layouts and social media interface patterns.
</p>

<a href="#overview">Overview</a> •
<a href="#application-screens">Screens</a> •
<a href="#architecture">Architecture</a> •
<a href="#technology-stack">Technology</a> •
<a href="#getting-started">Getting Started</a>

</div>

---

## Overview

Social Media Android is a native Android UI prototype developed
using Kotlin, Jetpack Compose and Material Design 3.

The project builds upon my previous
<a href="https://github.com/arj4ng/SocialMedia-UIcomponentCatalog">Social Media UI Component Catalog</a>,
bringing reusable interface components together into complete
application screens.

The primary focus is on declarative UI development, modular
component composition, visual consistency and maintainable
application structure.

## Application Screens

<table>
  <tr>
    <td width="33%" valign="top" align="center">
      <h3>Home</h3>
      <p>Content discovery</p>
      <hr/>
      <p>
        Social media feed layouts, stories,
        post components and application branding.
      </p>
    </td>
    <td width="33%" valign="top" align="center">
      <h3>Profile</h3>
      <p>User identity</p>
      <hr/>
      <p>
        Profile information, user statistics,
        biography and content grid layouts.
      </p>
    </td>
    <td width="33%" valign="top" align="center">
      <h3>Messages</h3>
      <p>Communication</p>
      <hr/>
      <p>
        Direct messaging interface and
        conversation preview components.
      </p>
    </td>
  </tr>
</table>

## Reusable UI Components

The application contains 17 dedicated UI component source files,
organized around common social media interface patterns.

<table>
  <tr>
    <td width="50%" valign="top">
      <h3>Content & Feed</h3>
      <ul>
        <li>Post Item</li>
        <li>Post List</li>
        <li>Post Grid</li>
        <li>Post Information Row</li>
        <li>Comment Input Bar</li>
      </ul>
    </td>
    <td width="50%" valign="top">
      <h3>Profile & Identity</h3>
      <ul>
        <li>Profile Biography</li>
        <li>Profile Statistics</li>
        <li>Profile Suggestion Card</li>
        <li>Circular Profile Image</li>
      </ul>
    </td>
  </tr>
  <tr>
    <td width="50%" valign="top">
      <h3>Stories & Activity</h3>
      <ul>
        <li>Story Item</li>
        <li>Story List</li>
        <li>Live Status Badge</li>
        <li>Notification Item</li>
      </ul>
    </td>
    <td width="50%" valign="top">
      <h3>Communication & Layout</h3>
      <ul>
        <li>Message Preview Card</li>
        <li>Search Bar</li>
        <li>Home Header</li>
        <li>Application Branding</li>
      </ul>
    </td>
  </tr>
</table>

## Architecture

The project follows a modular UI structure, separating
application screens, reusable components and visual theming.

<div align="center">

<pre>
                  MainActivity
                       │
              Application Screens
                       │
       ┌───────────────┼───────────────┐
       │               │               │
   HomeScreen     ProfileScreen     DmScreen
       │               │               │
       └───────────────┼───────────────┘
                       │
              Reusable Components
                       │
              Material 3 Theming
</pre>

</div>

This structure promotes component reusability, separation of
UI responsibilities and consistent visual presentation.

## Technology Stack

| Technology | Purpose |
| :--- | :--- |
| **Kotlin** | Primary programming language |
| **Jetpack Compose** | Declarative native UI development |
| **Material Design 3** | Design system and application theming |
| **Android SDK 35** | Android application compilation |
| **AndroidX** | Android framework integration |
| **Gradle Kotlin DSL** | Build and dependency management |
| **Compose Preview** | Component visualization |
| **Android Studio** | Development environment |

## Project Structure

```text
app/src/main/
├── java/de/syntax_institut/socialmedia/
│   ├── MainActivity.kt
│   └── ui/
│       ├── screens/
│       │   ├── HomeScreen.kt
│       │   ├── ProfileScreen.kt
│       │   └── DmScreen.kt
│       │
│       ├── components/
│       │   ├── PostItem.kt
│       │   ├── PostList.kt
│       │   ├── PostGrid.kt
│       │   ├── StoryItem.kt
│       │   ├── StoryList.kt
│       │   ├── ProfileBio.kt
│       │   ├── ProfileStats.kt
│       │   ├── MessagePreviewCard.kt
│       │   ├── ComponentPreviews.kt
│       │   └── ...
│       │
│       └── theme/
│           ├── Color.kt
│           ├── Theme.kt
│           └── Type.kt
│
└── res/
    ├── drawable/
    ├── values/
    └── mipmap/
```

## Development Focus

- Native Android application development
- Declarative UI composition with Kotlin
- Reusable composable functions
- Screen-level interface organization
- Modular component architecture
- Material Design 3 theming
- Social media interface design patterns
- Component visualization with Compose previews

## Project Evolution

| Stage | Project | Focus |
| :---: | :--- | :--- |
| 01 | <a href="https://github.com/arj4ng/SocialMedia-UIcomponentCatalog">UI Component Catalog</a> | Individual reusable UI components |
| 02 | **Social Media Android** | Complete screen composition |

This project demonstrates the progression from developing
isolated UI components to assembling structured application
interfaces.

## Getting Started

### Requirements

- Android Studio
- Android SDK 35
- JDK 17 recommended
- Android 7.0 (API 24) or newer

### Installation

Clone the repository:

```bash
git clone https://github.com/arj4ng/SocialMedia-Android.git
cd SocialMedia-Android
```

Open the project in Android Studio, synchronize the Gradle
dependencies and run the application on an Android emulator
or connected physical device.

### Build

Generate a debug APK using the Gradle wrapper:

```bash
./gradlew assembleDebug
```

The generated APK can be found at:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## Project Scope

This project was developed as part of my Android application
development training at Syntax Institut.

It is a UI-focused educational prototype rather than a
production-ready social networking platform. Its purpose is
to demonstrate native Android interface development,
component reusability and structured application design.

---

<div align="center">

### Author

**Arjang Khademi**

Software Developer · UI/UX Design · Creative Technology

<a href="https://github.com/arj4ng">
  <img src="https://img.shields.io/badge/GitHub-arj4ng-181717?style=for-the-badge&logo=github&logoColor=white" alt="GitHub"/>
</a>

<br/><br/>

<sub>Built with Kotlin and Jetpack Compose.</sub>

</div>
