# Hospital Appointment Manager - 12-Minute Presentation Plan

**Group:** Group 1  
**Project:** Hospital Appointment Manager  
**Total Time:** 12 minutes  
**Presenter(s):** All group members

---

## Agenda Overview

| Segment | Duration | Content |
|---------|----------|---------|
| 1. Introduction | 2 minutes | Problem, objectives, scope |
| 2. OOP and Application Design | 3 minutes | OOP principles, class design, architecture |
| 3. Live Demonstration | 5 minutes | Menu navigation, key operations |
| 4. Code Explanation | 2 minutes | Key code snippets, OOP in code |
| Q&A | 3 minutes | Instructor questions |

---

## Segment 1: Introduction (2 minutes)

**Slide 1: Title Slide**
- Project title: Hospital Appointment Manager
- Group 1
- Course: Java OOP Final Project

**Slide 2: Problem Statement**
- Hospitals need a simple system to manage patients, doctors, schedules, appointments
- No GUI, no database, no frameworks — Core Java only
- Must demonstrate OOP principles

**Slide 3: Project Objectives**
- Core Java 17 compatible
- Basic arrays for data storage
- Encapsulation, abstraction, inheritance, polymorphism, interfaces
- Interactive terminal menu
- Custom exception handling

**Talking Points (2 minutes):**
- "Our project addresses the need for a lightweight hospital management system."
- "We built it using only Core Java 17 — no external dependencies."
- "The system manages patients, doctors, schedules, and appointments through a text menu."
- "It's designed as an academic demonstration of OOP principles."

---

## Segment 2: OOP and Application Design (3 minutes)

**Slide 4: Class Diagram Overview**
- Show the class relationship diagram (from REPORT.md section 7)
- Person (abstract) → Patient, Doctor
- Searchable interface implemented by Patient and Doctor
- HospitalService manages all arrays
- Appointment links Patient, Doctor, Schedule

**Slide 5: OOP Principles in Code**

| Principle | Where It's Implemented |
|-----------|----------------------|
| Encapsulation | Private fields + getters/setters in all model classes |
| Abstraction | Abstract Person class, abstract displayDetails() |
| Inheritance | Patient and Doctor extend Person |
| Polymorphism | Person references, overridden displayDetails(), Searchable |
| Interface | Searchable interface with matches() |

**Slide 6: Array-Based Data Storage**
- Patient[100], Doctor[50], Schedule[100], Appointment[200]
- Separate counters for each array
- No collections, no database

**Talking Points (3 minutes):**
- "Person is abstract — you can't create a Person directly, only Patient or Doctor."
- "Patient and Doctor both implement Searchable, so they can be searched uniformly."
- "HospitalService uses basic arrays with counters — no ArrayList, no HashMap."
- "Every field is private; access goes through getters and setters — that's encapsulation."

---

## Segment 3: Live Demonstration (5 minutes)

**Demo Flow:**

1. **Launch the application** (`java -cp out Main`)
2. **Register a patient** (Option 1) — enter ID, name, phone, age, gender, history
3. **Register a doctor** (Option 2) — enter ID, name, phone, specialization, qualification, experience
4. **View all patients** (Option 4) — display registered patients
5. **View all doctors** (Option 5) — display registered doctors
6. **Add a schedule** (Option 3) — schedule ID, doctor ID, date, start time, end time
7. **View doctor schedules** (Option 8) — show schedules for a specific doctor
8. **Book an appointment** (Option 9) — appointment ID, patient ID, doctor ID, schedule ID
9. **View all appointments** (Option 12) — show all booked appointments
10. **Cancel an appointment** (Option 10) — show status change to CANCELLED
11. **Search a patient** (Option 6) — search by ID or name
12. **Search a doctor** (Option 7) — search by ID, name, or specialization
13. **Reschedule an appointment** (Option 11) — move to a new schedule slot
14. **Exit** (Option 0)

**Error Handling Demo:**
- Try to register a duplicate ID → shows error message
- Try to book a past schedule → shows error message
- Try to double-book a schedule → shows error message
- Enter invalid menu choice → shows "Invalid selection"

**Talking Points (5 minutes):**
- Narrate each step: "Now I'm registering a patient with ID P001..."
- Point out validation messages: "Notice how the system rejects duplicate IDs..."
- Show polymorphism: "Both Patient and Doctor can be searched using the same Searchable interface."
- Keep it under 5 minutes — practice the flow beforehand.

---

## Segment 4: Code Explanation (2 minutes)

**Slide 7: Key Code Snippet — Encapsulation**
```java
public class Patient extends Person implements Searchable {
    private int age;
    private String gender;
    // private fields, public getters/setters
}
```

**Slide 8: Key Code Snippet — Polymorphism**
```java
public void displayPersonDetails(Person person) {
    person.displayDetails(); // Calls Patient or Doctor version at runtime
}
```

**Slide 9: Key Code Snippet — Array Management**
```java
private Patient[] patients = new Patient[100];
private int patientCount = 0;
```

**Talking Points (2 minutes):**
- "Here's how encapsulation works — all fields are private."
- "Polymorphism: a Person reference can hold a Patient or Doctor, and displayDetails() calls the right version."
- "We use basic arrays with counters, not collections."

---

## Q&A (3 minutes) — Possible Instructor Questions and Answers

**Q1: Why did you use arrays instead of ArrayList?**
A: The project requirements specified basic arrays for data storage. This demonstrates manual array management, counters, and loop-based searching — fundamental programming concepts.

**Q2: What happens if the array is full?**
A: The service checks the count against the array length before adding. If full, it throws a HospitalException with a message like "Patient list is full."

**Q3: How does polymorphism work in this project?**
A: In two ways: (1) Person references can hold Patient or Doctor objects, and displayDetails() calls the correct subclass method. (2) Searchable references can hold Patient or Doctor objects, and matches() is called uniformly.

**Q4: Can data be saved after the program exits?**
A: Not in Phase 1-5. Data is stored in memory only. File persistence could be added in a future phase.

**Q5: What custom exceptions did you create?**
A: HospitalException (base), PatientNotFoundException, DoctorNotFoundException, AppointmentNotFoundException, DuplicateRecordException, and ScheduleConflictException.

**Q6: How do you prevent double booking?**
A: Before booking, the service checks if the schedule is already marked as booked by another appointment with status BOOKED. If so, it throws an exception.

**Q7: What OOP principle does the Searchable interface demonstrate?**
A: It demonstrates interface implementation and polymorphism — both Patient and Doctor implement the same interface, allowing them to be searched through a common Searchable reference.

**Q8: Why is Person abstract?**
A: Person is a conceptual base class — you wouldn't create a generic "Person" in a hospital system, only a specific Patient or Doctor. Making it abstract enforces this design.

**Q9: How are schedules validated?**
A: The service validates that the doctor exists, the schedule ID is unique, date/time formats are valid, start time is before end time, the schedule is not in the past, and there's no overlap with existing schedules for the same doctor.

**Q10: What happens when an appointment is cancelled?**
A: The appointment status changes to CANCELLED, and the associated schedule slot is set back to available so it can be booked by someone else.

---

## Group Member Responsibilities

Each group member should be able to:
- Explain their assigned class(es) and their responsibilities
- Demonstrate how to compile and run the application
- Walk through at least one menu option from start to finish
- Explain one OOP principle with a code example from the project