# News App

A modern Android News Application built using Jetpack Compose and Clean Architecture. The app provides users with the latest news articles across multiple categories with a clean and responsive user interface.

## Screenshots

## ☀️ Light Theme Screenshots

<p align="center">
  <img src="screenshots/dark_one.jpg" width="220"/>
  <img src="screenshots/dark_two.jpg" width="220"/>
  <img src="screenshots/dark_three.jpg" width="220"/>
</p>

<p align="center">
  <img src="screenshots/dark_four.jpg" width="220"/>
  <img src="screenshots/dark_five.jpg" width="220"/>
  <img src="screenshots/dark_six.jpg" width="220"/>
</p>

<p align="center">
  <img src="screenshots/dark_seven.jpg" width="220"/>
  <img src="screenshots/dark_eight.jpg" width="220"/>
  <img src="screenshots/dark_nine.jpg" width="220"/>
</p>

---
## 🌙 Dark Theme Screenshots

<p align="center">
  <img src="screenshots/light_one.jpg" width="220"/>
  <img src="screenshots/light_two.jpg" width="220"/>
  <img src="screenshots/light_three.jpg" width="220"/>
</p>

<p align="center">
  <img src="screenshots/light_four.jpg" width="220"/>
  <img src="screenshots/light_five.jpg" width="220"/>
  <img src="screenshots/light_six.jpg" width="220"/>
</p>

<p align="center">
  <img src="screenshots/light_seven.jpg" width="220"/>
  <img src="screenshots/light_eight.jpg" width="220"/>
  <img src="screenshots/light_nine.jpg" width="220"/>
</p>

## Features

* Latest news headlines
* Search news articles
* Save favorite articles
* Offline caching
* Dark and Light theme support
* Responsive Jetpack Compose UI

## Tech Stack

### Architecture

* Clean Architecture
* MVVM Pattern

### UI

* Jetpack Compose
* Material 3
* Navigation Compose

### Dependency Injection

* Hilt

### Networking

* Retrofit
* OkHttp

### Local Storage

* Room Database
* DataStore Preferences

### Asynchronous Programming

* Kotlin Coroutines
* Flow

### Image Loading

* Coil

## Project Structure

## 📂 Project Structure

```text
com.example.newsapp
│
├── data
│   ├── local
│   ├── manager
│   ├── remote
│   └── repository
│
├── di
│
├── domain
│   ├── manager
│   ├── model
│   ├── repository
│   └── usecases
│
├── presentation
│   ├── bookmark
│   ├── common
│   ├── details
│   ├── home
│   ├── news_navigator
│   ├── nvgraph
│   ├── onboarding
│   └── search
│ 
└── MainActivity.kt
```

### Installation Guide

1. Clone the repository

```bash
git clone https://github.com/exepawankumar/Khabar-News-App.git
```

2. Open project in Android Studio

3. Sync Gradle

4. Run the application

## Learning Outcomes

During this project I gained experience with:

* Clean Architecture
* Jetpack Compose
* State Management
* Dependency Injection with Hilt
* REST API Integration
* Kotlin Coroutines and Flow
* Room Database
* Material 3 Design

## Future Improvements

* Multi-language support
* Push notifications
* Personalized news recommendations
* User authentication

## Author

Pawan Kumar

Android Developer
