# Student Attendance Mobile App

A modern, production-level student attendance mobile app built with Kotlin Jetpack Compose, featuring Material 3 design and smooth navigation.

## Features

### 🎯 Core Functionality
- **Smart Attendance Tracking**: Face recognition, background capture, and audio recording
- **Real-time Subject Management**: View today's classes with time and room information
- **Comprehensive History**: Track attendance records with filtering and statistics
- **User Profile Management**: Complete student information and academic details

### 🎨 Modern UI/UX
- **Material 3 Design**: Latest Material Design components and theming
- **Smooth Navigation**: Jetpack Compose Navigation with animated transitions
- **Responsive Layout**: Optimized for different screen sizes
- **Dark/Light Theme**: Automatic theme switching based on system preferences

### 📱 Screens Included
1. **SplashScreen**: App logo with loading animation
2. **LoginScreen**: Secure authentication with username/password
3. **SubjectSelectionScreen**: Today's classes with navigation drawer
4. **AttendanceScreen**: Face capture, background, audio, and session info
5. **AttendanceHistoryScreen**: Complete attendance records with statistics
6. **ProfileScreen**: User information and academic details
7. **SettingsScreen**: App preferences and configurations
8. **ErrorScreen**: Error handling with user-friendly messages

### 🧩 Reusable Components
- **SubjectCard**: Displays subject information with time and room
- **AttendanceRecordCard**: Shows attendance history with status indicators
- **CustomButton**: Primary, secondary, and icon buttons
- **NavigationDrawer**: Side navigation with user profile
- **BottomNavigationBar**: Quick access to main sections

### 🔍 Composable Previews
All screens and components include `@Preview` functions for easy development and testing:
- **Screen Previews**: Each screen has a preview function for quick UI testing
- **Component Previews**: All reusable components have preview functions
- **Theme Integration**: All previews use the custom AttandanceTheme
- **Development Ready**: Preview functions work in Android Studio's Design view

## Project Structure

```
app/src/main/java/com/example/attandance/
├── MainActivity.kt                 # Main activity with navigation setup
├── navigation/
│   ├── AppNavigation.kt           # Navigation host and routes
│   └── Screen.kt                  # Screen route definitions
├── screens/
│   ├── SplashScreen.kt            # App splash screen
│   ├── LoginScreen.kt             # User authentication
│   ├── SubjectSelectionScreen.kt  # Today's subjects
│   ├── AttendanceScreen.kt        # Mark attendance
│   ├── AttendanceHistoryScreen.kt # View attendance history
│   ├── ProfileScreen.kt           # User profile
│   ├── SettingsScreen.kt          # App settings
│   └── ErrorScreen.kt             # Error handling
├── components/
│   ├── SubjectCard.kt             # Subject display card
│   ├── AttendanceRecordCard.kt    # Attendance record card
│   ├── CustomButton.kt            # Custom button components
│   ├── NavigationDrawer.kt        # Side navigation drawer
│   └── BottomNavigationBar.kt     # Bottom navigation
└── ui/theme/
    ├── Color.kt                   # App color scheme
    ├── Theme.kt                   # Material 3 theming
    └── Type.kt                    # Typography definitions
```

## Dependencies

- **Navigation**: `androidx.navigation:navigation-compose:2.8.4`
- **ViewModel**: `androidx.lifecycle:lifecycle-viewmodel-compose:2.9.4`
- **Icons**: `androidx.compose.material:material-icons-extended:2024.09.00`
- **Animation**: `androidx.compose.animation:animation:2024.09.00`
- **Material 3**: Latest Compose BOM with Material 3 components

## Getting Started

1. **Clone the repository**
2. **Open in Android Studio**
3. **Sync project with Gradle files**
4. **Run on device or emulator**

## Key Features Implementation

### Navigation
- Uses Jetpack Compose Navigation with type-safe routes
- Smooth transitions between screens
- Proper back stack management

### Theming
- Custom color scheme for attendance app
- Material 3 design system
- Dynamic color support for Android 12+

### UI Components
- Reusable composables for consistent design
- Material 3 components throughout
- Proper spacing and typography

### State Management
- Local state management with `remember`
- Proper state handling for user interactions
- Loading states and error handling

## Sample Data

The app includes sample data for demonstration:
- **Subjects**: Mobile Development, Database Systems, Software Engineering, Computer Networks
- **Attendance Records**: Various statuses (Present, Absent, Late)
- **User Profile**: Complete student information
- **Settings**: App preferences and configurations

## Future Enhancements

- Backend integration for real data
- Face recognition implementation
- Audio recording functionality
- Push notifications
- Offline support
- Data synchronization

## Requirements

- **Minimum SDK**: 24 (Android 7.0)
- **Target SDK**: 36 (Android 14)
- **Kotlin**: 2.0.21
- **Compose BOM**: 2024.09.00

## License

This project is part of a Capstone Project for educational purposes.
