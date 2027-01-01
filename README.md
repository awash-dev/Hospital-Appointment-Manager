# Hospital Appointment Manager (Group 1)

A Core Java application for managing hospital patients, doctors, schedules, and appointments. Built for a university Java OOP final project using only Core Java 17, basic arrays, and no external dependencies. Includes both a terminal-based console application and a native Android application.

## Project Overview

The Hospital Appointment Manager demonstrates core Object-Oriented Programming (OOP) principles including encapsulation, abstraction, inheritance, polymorphism, and interface implementation. The system manages hospital operations through both a text-based console interface and a native Android GUI.

## Features

### Phase 1 - Core Model
- Abstract `Person` class with ID, name, phone number
- `Patient` class (extends Person) with age, gender, medical history
- `Doctor` class (extends Person) with specialization, qualification, experience
- `Schedule` class representing doctor time slots
- `Appointment` class linking patients, doctors, and schedules
- `Searchable` interface for polymorphic searching
- Custom `HospitalException` hierarchy

### Phase 2 - Service Layer (Patient & Doctor Management)
- Register patients and doctors with validation
- View all patients and doctors
- Search by ID (loop-based) and by name/specialization (Searchable interface)
- Validation: duplicate IDs, empty fields, invalid age, full arrays

### Phase 3 - Doctor Schedule Management
- Add doctor schedules with validation
- View all schedules and schedules by doctor
- Search schedule by ID
- Check doctor availability
- Business rules: doctor must exist, unique schedule IDs, valid dates/times, start < end, no overlapping, no past schedules

### Phase 4 - Hospital Appointment Management
- Book appointments with full validation
- Cancel appointments (releases schedule slot)
- Reschedule appointments (validates new slot first)
- View all appointments
- Search appointment by ID, by patient, by doctor
- Statuses: BOOKED, CANCELLED
- Business rules: patient/doctor must exist, schedule must belong to doctor, unique IDs, future schedules only, no double booking, no patient overlap, cancelled releases schedule

### Phase 5 - Terminal Menu Interface
- Interactive console menu with 14 options
- Scanner-based input with error handling
- Loop until user selects Exit
- Try-catch for graceful error recovery

### Android Application (Phase 6)
- Native Android application using Java and XML layouts
- 14 screens matching all console menu options
- Patient, doctor, schedule, and appointment management
- Booking, cancellation, rescheduling, and searching
- Material Design UI with toast notifications
- Gradle-based build configuration
- GitHub Actions CI/CD for automatic APK release on version tags

## Project Structure

```
Hospital Appointment Manager/
├── README.md
├── REPORT.md
├── PRESENTATION_PLAN.md
├── build.gradle                    # Project-level Gradle config
├── settings.gradle                 # Gradle settings
├── gradlew                         # Gradle wrapper (Unix)
├── gradlew.bat                     # Gradle wrapper (Windows)
├── gradle/
│   └── wrapper/
│       └── gradle-wrapper.properties
├── .github/
│   └── workflows/
│       └── android-release.yml     # CI/CD for APK release
├── src/                            # Console application source
│   ├── Main.java
│   ├── model/
│   ├── interfaces/
│   ├── exception/
│   └── service/
├── app/                            # Android application module
│   ├── build.gradle
│   ├── proguard-rules.pro
│   ├── src/main/
│   │   ├── AndroidManifest.xml
│   │   ├── java/com/hospital/manager/
│   │   │   ├── model/
│   │   │   ├── interfaces/
│   │   │   ├── exception/
│   │   │   ├── service/
│   │   │   └── ui/
│   │   └── res/
│   │       ├── layout/
│   │       ├── values/
│   │       └── drawable/
│   └── build/
│       └── outputs/
│           └── apk/
│               └── release/
│                   └── app-release.apk
├── out/                            # Console app compiled classes
└── bin/                            # Legacy compiled classes
```

## Compilation and Execution

### Console Application

#### Prerequisites
- Java Development Kit (JDK) 17 or later

#### Compile
```bash
javac -d out -sourcepath src src/Main.java
```

#### Run
```bash
java -cp out Main
```

### Android Application

#### Prerequisites
- Android Studio (latest stable)
- Android SDK with API level 34
- Java Development Kit (JDK) 17
- Android Gradle Plugin 8.2.0

#### Build Debug APK
```bash
./gradlew :app:assembleDebug
```
or on Windows:
```cmd
gradlew.bat :app:assembleDebug
```

#### Build Release APK
```bash
./gradlew :app:assembleRelease
```

#### Install on Device
```bash
adb install app/build/outputs/apk/debug/app-debug.apk
```

The debug APK is located at:
`app/build/outputs/apk/debug/app-debug.apk`

The release APK is located at:
`app/build/outputs/apk/release/app-release.apk`

#### CI/CD (GitHub Actions)
Pushing a version tag (e.g., `v1.0.0`) triggers the GitHub Actions workflow that:
1. Builds the release APK
2. Publishes it to GitHub Releases as `HospitalAppointmentManager.apk`

#### Create and Push a Version Tag
```bash
git tag v1.0.0
git push origin v1.0.0
```

## Console Menu Options

| # | Option | Description |
|---|--------|-------------|
| 1 | Register Patient | Add a new patient record |
| 2 | Register Doctor | Add a new doctor record |
| 3 | Add Doctor Schedule | Create a schedule slot |
| 4 | View All Patients | List all registered patients |
| 5 | View All Doctors | List all registered doctors |
| 6 | Search Patient | Search by ID or name |
| 7 | Search Doctor | Search by ID, name, or specialization |
| 8 | View Doctor Schedules | View schedules for a doctor |
| 9 | Book Appointment | Book a new appointment |
| 10 | Cancel Appointment | Cancel an existing appointment |
| 11 | Reschedule Appointment | Move appointment to new slot |
| 12 | View All Appointments | List all appointments |
| 13 | Search Appointment | Search by ID, patient, or doctor |
| 0 | Exit | Close the application |

## Android Screens

| Screen | Description |
|--------|-------------|
| Main Menu | Access all 14 functions |
| Register Patient | Add patient with ID, name, phone, age, gender, history |
| Register Doctor | Add doctor with ID, name, phone, specialization, qualification, experience |
| Add Schedule | Create schedule with ID, doctor, date, start/end time |
| View All Patients | List all patients in a scrollable list |
| View All Doctors | List all doctors in a scrollable list |
| Search Patient | Search by ID or name |
| Search Doctor | Search by ID, name, or specialization |
| View Doctor Schedules | View schedules for a specific doctor |
| Book Appointment | Book appointment with validation |
| Cancel Appointment | Cancel appointment by ID |
| Reschedule Appointment | Move appointment to new schedule |
| View All Appointments | List all appointments |
| Search Appointment | Search by ID, patient, or doctor |

## OOP Concepts Demonstrated

| Concept | Implementation |
|---------|---------------|
| Encapsulation | Private fields with public getters/setters in all model classes |
| Abstraction | Abstract `Person` class with abstract `getDetailsString()` |
| Inheritance | `Patient` and `Doctor` extend `Person` |
| Polymorphism | `Person` references, overridden `getDetailsString()`, `Searchable.matches()` |
| Interface | `Searchable` implemented by `Patient` and `Doctor` |

## Data Storage

All data is stored using basic Java arrays:
- `Patient[100]`, `Doctor[50]`, `Schedule[100]`, `Appointment[200]`
- No collections, streams, databases, or external dependencies
- Data persists only while the application is running

## License

Educational project for university Java OOP coursework.
