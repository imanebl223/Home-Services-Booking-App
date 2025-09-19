# ServicesApp - Android Frontend (Java)

This is the Android Studio project for the ServicesApp frontend that communicates with your Spring Boot backend. The project is written in **Java** (not Kotlin).

## Features

- **User Authentication**: Login and registration functionality
- **Service Browsing**: View available services with descriptions and icons
- **Employee Selection**: Browse employees for each service
- **Reservation Management**: Create and view reservations with date/time selection

## Project Structure

```
app/src/main/java/com/example/servicesapp/
├── data/
│   ├── api/           # Retrofit API service
│   ├── model/         # Data models (Java POJOs)
│   └── repository/    # Repository classes
├── di/                # Dependency injection modules
├── ui/                # Activities and UI components
│   ├── auth/          # Login/Register activities
│   ├── services/      # Services browsing
│   └── reservations/  # Reservation management
└── viewmodel/         # ViewModels for MVVM architecture
```

## Setup Instructions

1. **Open in Android Studio**:
   - Open Android Studio
   - Select "Open an existing Android Studio project"
   - Navigate to the `andstd` folder and select it

2. **Configure Backend URL**:
   - Open `app/src/main/java/com/example/servicesapp/di/NetworkModule.java`
   - Update the `baseUrl` in the `provideRetrofit` method:
     - For Android Emulator: `http://10.0.2.2:8080/`
     - For physical device: Use your computer's IP address

3. **Build and Run**:
   - Sync the project with Gradle files
   - Build the project
   - Run on an emulator or physical device

## Dependencies

The project uses modern Android development libraries:

- **Retrofit**: For API communication
- **Hilt**: For dependency injection
- **Executor**: For asynchronous operations
- **Material Design**: For modern UI components
- **Glide**: For image loading
- **Room**: For local database (if needed)

## API Endpoints

The app communicates with your Spring Boot backend using these endpoints:

- `POST /auth/register` - User registration
- `POST /auth/login` - User login
- `GET /services` - Get all services
- `GET /services/{id}/employees` - Get employees for a service
- `POST /reservations` - Create a reservation
- `GET /reservations/user/{userId}` - Get user's reservations

## Architecture

The app follows MVVM (Model-View-ViewModel) architecture:

- **Model**: Java POJOs and repositories
- **View**: Activities and adapters
- **ViewModel**: Business logic and data management

## Key Java Features Used

- **Lambda expressions** for click listeners and callbacks
- **Executor** for background operations
- **LiveData** for reactive data binding
- **ViewBinding** for type-safe view access
- **Hilt** for dependency injection

## Troubleshooting

1. **Network Issues**: Make sure your Spring Boot backend is running and accessible
2. **Build Errors**: Sync project with Gradle files and clean/rebuild
3. **API Errors**: Check the backend logs for any server-side issues

## Customization

You can customize the app by:

- Modifying the UI layouts in `res/layout/`
- Adding new features in the appropriate packages
- Updating the theme in `res/values/themes.xml`
- Adding new API endpoints in `ApiService.java` 