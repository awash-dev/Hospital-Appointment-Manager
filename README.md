# Hospital Appointment Manager (Group 1)

A terminal-based Core Java application for managing hospital patients, doctors, schedules, and appointments. Built for a university Java OOP final project using only Core Java 17, basic arrays, and no external dependencies.

## Project Overview

The Hospital Appointment Manager is a console application that demonstrates core Object-Oriented Programming (OOP) principles including encapsulation, abstraction, inheritance, polymorphism, and interface implementation. The system manages hospital operations through a text-based menu interface.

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

## Project Structure

```
Hospital Appointment Manager/
├── README.md
├── REPORT.md
├── src/
│   ├── Main.java                          # Terminal menu (Phase 5)
│   ├── model/
│   │   ├── Person.java                    # Abstract base class
│   │   ├── Patient.java                   # Extends Person, implements Searchable
│   │   ├── Doctor.java                    # Extends Person, implements Searchable
│   │   ├── Schedule.java                  # Doctor time slot
│   │   └── Appointment.java               # Links patient, doctor, schedule
│   ├── interfaces/
│   │   └── Searchable.java                # matches(keyword) interface
│   ├── exception/
│   │   ├── HospitalException.java         # Base custom exception
│   │   ├── PatientNotFoundException.java
│   │   ├── DoctorNotFoundException.java
│   │   ├── AppointmentNotFoundException.java
│   │   ├── DuplicateRecordException.java
│   │   └── ScheduleConflictException.java
│   └── service/
│       └── HospitalService.java           # Core service layer (Phases 2-4)
└── out/                                   # Compiled .class files
```

## Compilation and Execution

### Prerequisites
- Java Development Kit (JDK) 17 or later

### Compile
```bash
javac -d out -sourcepath src src/Main.java
```

### Run
```bash
java -cp out Main
```

## OOP Concepts Demonstrated

| Concept | Implementation |
|---------|---------------|
| Encapsulation | Private fields with public getters/setters in all model classes |
| Abstraction | Abstract `Person` class with abstract `displayDetails()` |
| Inheritance | `Patient` and `Doctor` extend `Person` |
| Polymorphism | `Person` references, overridden `displayDetails()`, `Searchable.matches()` |
| Interface | `Searchable` implemented by `Patient` and `Doctor` |

## Data Storage

All data is stored using basic Java arrays:
- `Patient[100]`, `Doctor[50]`, `Schedule[100]`, `Appointment[200]`
- No collections, streams, databases, or external dependencies

## License

Educational project for university Java OOP coursework.