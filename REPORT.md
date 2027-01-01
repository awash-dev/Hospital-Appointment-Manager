# Hospital Appointment Manager - Final Report (Group 1)

## 1. Project Title

**Hospital Appointment Manager** — A terminal-based Core Java application for managing hospital patients, doctors, schedules, and appointments.

## 2. Problem Description

Hospitals need a simple, reliable system to manage patient records, doctor schedules, and appointment bookings without relying on complex graphical interfaces, databases, or external frameworks. The system must demonstrate core Object-Oriented Programming (OOP) principles while providing essential CRUD (Create, Read, Update, Delete) operations, validation, and search functionality through a command-line interface.

## 3. Project Objectives

1. Implement a hospital management system using Core Java 17 only.
2. Use basic arrays for data storage (no collections, no databases).
3. Demonstrate encapsulation, abstraction, inheritance, polymorphism, and interface implementation.
4. Provide patient and doctor registration with validation.
5. Manage doctor schedules with conflict detection.
6. Handle appointment booking, cancellation, and rescheduling with business rules.
7. Provide an interactive terminal menu for end users.
8. Handle errors gracefully using custom exceptions.

## 4. Main Application Features

### Patient Management
- Register new patients with ID, name, phone, age, gender, medical history
- View all registered patients
- Search patients by ID or by name

### Doctor Management
- Register new doctors with ID, name, phone, specialization, qualification, experience
- View all registered doctors
- Search doctors by ID, by name, or by specialization

### Schedule Management (Phase 3)
- Add doctor schedule slots with date and time
- View all schedules
- View schedules for a specific doctor
- Search schedules by ID
- Check doctor availability for a given time slot

### Appointment Management (Phase 4)
- Book appointments linking patients, doctors, and schedules
- Cancel appointments (releases the schedule slot)
- Reschedule appointments to a new slot
- View all appointments
- Search appointments by ID
- View appointments by patient
- View appointments by doctor

### Terminal Interface (Phase 5)
- Interactive menu with 14 options plus Exit
- Input validation and error handling
- Continuous operation until user exits

## 5. Project Folder Structure

```
Hospital Appointment Manager/
├── README.md
├── REPORT.md
├── src/
│   ├── Main.java
│   ├── model/
│   │   ├── Person.java
│   │   ├── Patient.java
│   │   ├── Doctor.java
│   │   ├── Schedule.java
│   │   └── Appointment.java
│   ├── interfaces/
│   │   └── Searchable.java
│   ├── exception/
│   │   ├── HospitalException.java
│   │   ├── PatientNotFoundException.java
│   │   ├── DoctorNotFoundException.java
│   │   ├── AppointmentNotFoundException.java
│   │   ├── DuplicateRecordException.java
│   │   └── ScheduleConflictException.java
│   └── service/
│       └── HospitalService.java
└── out/ (compiled classes)
```

## 6. Class Responsibilities

### model.Person (Abstract)
- Base class for all people in the system
- Holds id, name, phoneNumber with getters/setters
- Declares abstract `displayDetails()` method
- Cannot be instantiated directly

### model.Patient
- Extends Person, implements Searchable
- Adds age, gender, medicalHistory
- Provides `displayDetails()` and `matches(keyword)` implementations

### model.Doctor
- Extends Person, implements Searchable
- Adds specialization, qualification, experienceYears
- Provides `displayDetails()` and `matches(keyword)` implementations

### model.Schedule
- Holds scheduleId, doctor, date, startTime, endTime, isAvailable
- Represents an available time slot for a doctor
- Provides `displayDetails()` method

### model.Appointment
- Holds appointmentId, patient, doctor, schedule, status
- Links a patient, doctor, and schedule together
- Status values: BOOKED, CANCELLED
- Provides `displayDetails()` method

### interfaces.Searchable
- Defines `boolean matches(String keyword)` contract
- Implemented by Patient and Doctor for polymorphic searching

### exception.HospitalException (and subclasses)
- Base custom exception for all hospital system errors
- Subclasses: PatientNotFoundException, DoctorNotFoundException,
  AppointmentNotFoundException, DuplicateRecordException, ScheduleConflictException

### service.HospitalService
- Central service class managing all data arrays and operations
- Patient[] (100), Doctor[] (50), Schedule[] (100), Appointment[200]
- Implements all CRUD, search, validation, and business rule logic

### Main
- Terminal menu interface (Phase 5)
- Scanner-based input, switch statement menu navigation
- Connects all menu options to HospitalService methods

## 7. Class Relationship Diagram

```
                    +------------------+
                    |   Searchable     |
                    |<<interface>>     |
                    | + matches()      |
                    +------------------+
                           ^
                           |
         +-----------------+-----------------+
         |                                 |
+----------------+                   +----------------+
|    Person      |                   |   Schedule     |
|<<abstract>>    |                   |----------------|
|----------------|                   | - scheduleId   |
| - id           |                   | - doctor       |
| - name         |                   | - date         |
| - phoneNumber  |                   | - startTime    |
| + displayDetails()|              | - endTime      |
| + getters/setters|               | - isAvailable  |
+----------------+                   | + getters/setters|
         ^                           | + displayDetails()|
         |                           +----------------+
+----------------+                       ^
|   Patient      |                       |
|----------------|                       |
| - age          |                       |
| - gender       |                       |
| - medicalHistory|                      |
| + matches()    |                       |
| + displayDetails()|                   +----------------+
+----------------+                   |   Appointment    |
         ^                           |----------------|
         |                           | - appointmentId  |
+----------------+                   | - patient        |
|   Doctor       |                   | - doctor         |
|----------------|                   | - schedule       |
| - specialization|                  | - status         |
| - qualification |                  | + getters/setters|
| - experienceYears|                 | + displayDetails()|
| + matches()    |                   +----------------+
| + displayDetails()|
+----------------+

service.HospitalService uses:
  Patient[], Doctor[], Schedule[], Appointment[]
  Searchable (polymorphic references)

Main uses:
  HospitalService
  Scanner (user input)
```

## 8. Encapsulation Explanation

Encapsulation is the practice of hiding internal data and exposing it only through controlled access methods. In this project:

- **All fields in model classes are private**: `id`, `name`, `phoneNumber` in Person; `age`, `gender` in Patient; `specialization` in Doctor; `scheduleId`, `date`, `startTime`, `endTime`, `isAvailable` in Schedule; `appointmentId`, `patient`, `doctor`, `schedule`, `status` in Appointment.
- **Public getters and setters** provide controlled access to these private fields.
- **Validation can be added in setters** if needed (e.g., validating phone number format).
- **Arrays in HospitalService are private**: `patients`, `doctors`, `schedules`, `appointments` are all private fields. External code cannot directly modify them; it must go through public methods like `registerPatient()`, `bookAppointment()`, etc.
- **Counters are private**: `patientCount`, `doctorCount`, `scheduleCount`, `appointmentCount` are private, preventing external manipulation of array positions.

This ensures data integrity and prevents invalid states.

## 9. Inheritance Explanation

Inheritance allows a class to acquire properties and behaviors from another class.

- **`Person` is the abstract superclass** with common attributes: `id`, `name`, `phoneNumber`, and abstract method `displayDetails()`.
- **`Patient` extends Person**: Inherits id, name, phoneNumber, and all getters/setters. Adds patient-specific fields: `age`, `gender`, `medicalHistory`.
- **`Doctor` extends Person**: Inherits id, name, phoneNumber, and all getters/setters. Adds doctor-specific fields: `specialization`, `qualification`, `experienceYears`.

Both subclasses call `super(id, name, phoneNumber)` in their constructors to initialize the inherited fields. They each provide their own implementation of the abstract `displayDetails()` method.

This avoids code duplication — common person logic is written once in Person and reused by Patient and Doctor.

## 10. Abstraction Explanation

Abstraction hides complexity and shows only essential features.

- **`Person` is an abstract class**: It cannot be instantiated directly (`new Person()` would cause a compilation error). It defines what a person is (has id, name, phone) but leaves the details of `displayDetails()` to subclasses.
- **Abstract method `displayDetails()`**: Declared in Person without implementation. Each subclass (Patient, Doctor) must provide its own implementation, ensuring that every person type can display its details in a type-appropriate way.
- **`HospitalService` abstracts data management**: Users of the service call methods like `registerPatient()` without needing to know how arrays are managed internally.

## 11. Interface Implementation

- **`Searchable` interface** defines a single method: `boolean matches(String keyword)`.
- **`Patient` implements Searchable**: Its `matches()` checks if the keyword appears in name, ID, gender, age, or medical history.
- **`Doctor` implements Searchable**: Its `matches()` checks if the keyword appears in name, ID, specialization, or qualification.
- **Polymorphic use**: In `HospitalService`, `Searchable s = patients[i]` allows treating Patient objects as Searchable. Similarly for Doctor. This enables uniform search logic: `if (s.matches(keyword))` works for both Patient and Doctor arrays without knowing the concrete type.

## 12. Polymorphism Explanation

Polymorphism allows objects of different types to be treated as objects of a common super type.

- **Method overriding**: `Patient.displayDetails()` and `Doctor.displayDetails()` override `Person.displayDetails()`. When called through a `Person` reference, the JVM invokes the correct subclass method at runtime.
- **`displayPersonDetails(Person person)`**: This method accepts a `Person` reference but can receive either a `Patient` or `Doctor` object. The actual `displayDetails()` executed depends on the runtime type.
- **`Searchable` interface polymorphism**: `Searchable s = patients[i]` and `Searchable s = doctors[i]` allow both types to be searched using the same `matches()` method.
- **Appointment relationships**: An `Appointment` holds references to `Patient`, `Doctor`, and `Schedule` — demonstrating that objects of different classes can collaborate through references.

## 13. Exception Handling

The project uses a custom exception hierarchy:

- **`HospitalException`** (extends `Exception`): Base class for all hospital system errors.
- **`PatientNotFoundException`**: Thrown when a requested patient does not exist.
- **`DoctorNotFoundException`**: Thrown when a requested doctor does not exist.
- **`AppointmentNotFoundException`**: Thrown when a requested appointment does not exist.
- **`DuplicateRecordException`**: Thrown when adding a record with an ID that already exists.
- **`ScheduleConflictException`**: Thrown when scheduling conflicts occur (overlapping times).

All service methods declare `throws HospitalException`, forcing callers to handle potential errors. The `Main` class wraps all menu operations in try-catch blocks, displaying error messages and returning to the menu instead of crashing.

## 14. Array-Based Data Management

All data is stored using basic Java arrays (no ArrayList, no collections):

| Array | Capacity | Purpose |
|-------|----------|---------|
| `Patient[]` | 100 | Store registered patients |
| `Doctor[]` | 50 | Store registered doctors |
| `Schedule[]` | 100 | Store doctor schedule slots |
| `Appointment[]` | 200 | Store booked appointments |

Each array has a corresponding counter (`patientCount`, `doctorCount`, `scheduleCount`, `appointmentCount`) that tracks the number of valid entries. All searches use `for` loops iterating from index 0 to count-1. Results are copied to trimmed arrays of the exact size before returning.

## 15. Compilation and Execution Instructions

### Compile
```bash
javac -d out -sourcepath src src/Main.java
```

### Run
```bash
java -cp out Main
```

### Requirements
- JDK 17 or later
- No external dependencies, libraries, or frameworks

## 16. Test Cases and Actual Results

All 36 test cases were executed and passed:

| # | Test Scenario | Result |
|---|---------------|--------|
| 1 | Register a valid patient | PASSED |
| 2 | Register a valid doctor | PASSED |
| 3 | Reject duplicate patient ID | PASSED |
| 3b | Reject duplicate doctor ID | PASSED |
| 3c | Reject duplicate schedule ID | PASSED |
| 3d | Reject duplicate appointment ID | PASSED |
| 4 | Reject invalid patient age | PASSED |
| 4b | Reject empty required fields | PASSED |
| 5 | Add a valid doctor schedule | PASSED |
| 6 | Reject overlapping schedules | PASSED |
| 6b | Allow non-overlapping schedules | PASSED |
| 7 | Search existing patient by ID | PASSED |
| 7b | Search nonexistent patient | PASSED |
| 7c | Search nonexistent doctor | PASSED |
| 7d | Search nonexistent schedule | PASSED |
| 7e | Search nonexistent appointment | PASSED |
| 8 | Book a valid appointment | PASSED |
| 9 | Reject double booking | PASSED |
| 10 | Cancel an appointment | PASSED |
| 11 | Reject repeated cancellation | PASSED |
| 12 | Reschedule an appointment | PASSED |
| 12b | Reject reschedule to nonexistent schedule | PASSED |
| 13 | Invalid input handling | PASSED |
| 14a | Empty patients list | PASSED |
| 14b | Empty doctors list | PASSED |
| 14c | Empty schedules list | PASSED |
| 14d | Empty appointments list | PASSED |
| 15 | Service initializes with zero counts | PASSED |
| 16 | Polymorphism via Person reference | PASSED |
| 17 | checkDoctorAvailability (free slot) | PASSED |
| 17b | checkDoctorAvailability (busy slot) | PASSED |
| 18 | View appointments by patient | PASSED |
| 19 | View appointments by doctor | PASSED |
| 20 | Reject past schedule | PASSED |
| 21 | Reject schedule not belonging to doctor | PASSED |
| 22 | Prevent overlapping appointments for same patient | PASSED |

**Total: 36 passed, 0 failed.**

## 17. System Limitations

1. **No data persistence**: Data is stored in memory only and is lost when the application exits.
2. **Basic arrays**: Fixed capacity arrays (Patient: 100, Doctor: 50, Schedule: 100, Appointment: 200) with no dynamic resizing.
3. **No GUI**: Terminal-based interface only.
4. **No database**: All data is stored in Java arrays.
5. **Single-user**: No concurrent access or user authentication.
6. **Date/time validation**: Uses `LocalDate` and `LocalTime` for parsing but stores dates/times as Strings in model classes.
7. **No advanced search filtering**: Search is limited to keyword matching on name, ID, specialization.

## 18. Conclusion

The Hospital Appointment Manager successfully demonstrates all five core OOP principles (encapsulation, abstraction, inheritance, polymorphism, interface implementation) using Core Java 17 with basic arrays. The system provides complete patient, doctor, schedule, and appointment management with validation, custom exception handling, and an interactive terminal menu. All 36 test scenarios passed, confirming that business rules are correctly enforced and the application handles both normal operations and error conditions gracefully.

The project is suitable as a university Java OOP final project and can be extended in future phases with features like file persistence, GUI, user authentication, and reporting.