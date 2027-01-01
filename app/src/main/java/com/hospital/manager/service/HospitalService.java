package com.hospital.manager.service;

import com.hospital.manager.exception.AppointmentNotFoundException;
import com.hospital.manager.exception.DoctorNotFoundException;
import com.hospital.manager.exception.DuplicateRecordException;
import com.hospital.manager.exception.HospitalException;
import com.hospital.manager.exception.PatientNotFoundException;
import com.hospital.manager.exception.ScheduleConflictException;
import com.hospital.manager.interfaces.Searchable;
import com.hospital.manager.model.Appointment;
import com.hospital.manager.model.Doctor;
import com.hospital.manager.model.Patient;
import com.hospital.manager.model.Person;
import com.hospital.manager.model.Schedule;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Service class that manages the hospital's patients, doctors, schedules and
 * appointments using basic arrays.
 * <p>
 * Phase 3 and Phase 4 extend this class with schedule management and
 * appointment management functionality.
 * <p>
 * Array capacities:
 * <ul>
 *     <li>{@code Patient[] patients = new Patient[100];}</li>
 *     <li>{@code Doctor[] doctors = new Doctor[50];}</li>
 *     <li>{@code Schedule[] schedules = new Schedule[100];}</li>
 *     <li>{@code Appointment[] appointments = new Appointment[200];}</li>
 * </ul>
 * <p>
 * Demonstrates <b>encapsulation</b> (private fields with getters/setters),
 * <b>abstraction</b> (abstract Person class), <b>inheritance</b> (Patient and
 * Doctor extend Person), <b>polymorphism</b> (Person references and the
 * Searchable interface), and <b>object relationships</b> (Appointment uses
 * Patient, Doctor and Schedule).
 */
public class HospitalService {

    // Appointment status constants (Phase 4)
    public static final String STATUS_BOOKED = "BOOKED";
    public static final String STATUS_CANCELLED = "CANCELLED";

    // -------------------- Array declarations --------------------
    private Patient[] patients = new Patient[100];
    private int patientCount = 0;

    private Doctor[] doctors = new Doctor[50];
    private int doctorCount = 0;

    private Schedule[] schedules = new Schedule[100];
    private int scheduleCount = 0;

    private Appointment[] appointments = new Appointment[200];
    private int appointmentCount = 0;

    // ==================== Patient Management ====================

    /**
     * Registers a new patient in the system.
     * <p>
     * Validates: patient is not null, required fields are not empty, age is
     * valid (1-120), no duplicate ID, and the patient array is not full.
     *
     * @param patient the patient to register
     * @throws HospitalException if validation fails or the array is full
     */
    public void registerPatient(Patient patient) throws HospitalException {
        if (patient == null) {
            throw new HospitalException("Patient cannot be null.");
        }
        if (patientCount >= patients.length) {
            throw new HospitalException("Patient list is full. Cannot register more patients.");
        }
        validateRequiredFields(patient.getId(), patient.getName(), patient.getPhoneNumber());
        validateAge(patient.getAge());
        if (searchPatientByIdInternal(patient.getId()) != null) {
            throw new HospitalException("Duplicate patient ID: " + patient.getId()
                    + " already exists.");
        }
        patients[patientCount] = patient;
        patientCount++;
    }

    /**
     * Returns all registered patients as an array.
     *
     * @return array of all patients (may be empty)
     */
    public Patient[] getAllPatients() {
        Patient[] result = new Patient[patientCount];
        for (int i = 0; i < patientCount; i++) {
            result[i] = patients[i];
        }
        return result;
    }

    /**
     * Displays all registered patients (console output).
     */
    public void viewAllPatients() {
        if (patientCount == 0) {
            System.out.println("\nNo patients registered.");
            return;
        }
        System.out.println("\n=== All Patients ===");
        for (int i = 0; i < patientCount; i++) {
            patients[i].getDetailsString();
        }
    }

    /**
     * Searches for a patient by ID using a loop.
     *
     * @param id the ID of the patient to find
     * @return the matching Patient
     * @throws HospitalException if the ID is empty or no patient exists
     */
    public Patient searchPatientById(String id) throws HospitalException {
        if (id == null || id.trim().isEmpty()) {
            throw new HospitalException("Patient ID cannot be empty.");
        }
        for (int i = 0; i < patientCount; i++) {
            if (patients[i].getId().equalsIgnoreCase(id)) {
                return patients[i];
            }
        }
        throw new HospitalException("Patient with ID " + id + " does not exist.");
    }

    /**
     * Searches for patients by name using a loop and the Searchable interface.
     *
     * @param name the name (or part of it) to search for
     * @return an array of matching patients (may be empty)
     * @throws HospitalException if the name is empty
     */
    public Patient[] searchPatientByName(String name) throws HospitalException {
        if (name == null || name.trim().isEmpty()) {
            throw new HospitalException("Search name cannot be empty.");
        }
        Patient[] result = new Patient[patients.length];
        int found = 0;
        for (int i = 0; i < patientCount; i++) {
            Searchable s = patients[i]; // polymorphism: Patient as Searchable
            if (s.matches(name)) {
                result[found] = patients[i];
                found++;
            }
        }
        Patient[] trimmed = new Patient[found];
        for (int i = 0; i < found; i++) {
            trimmed[i] = result[i];
        }
        return trimmed;
    }

    // ==================== Doctor Management ====================

    /**
     * Registers a new doctor in the system.
     * <p>
     * Validates: doctor is not null, required fields are not empty, no
     * duplicate ID, and the doctor array is not full.
     *
     * @param doctor the doctor to register
     * @throws HospitalException if validation fails or the array is full
     */
    public void registerDoctor(Doctor doctor) throws HospitalException {
        if (doctor == null) {
            throw new HospitalException("Doctor cannot be null.");
        }
        if (doctorCount >= doctors.length) {
            throw new HospitalException("Doctor list is full. Cannot register more doctors.");
        }
        validateRequiredFields(doctor.getId(), doctor.getName(), doctor.getPhoneNumber());
        if (searchDoctorByIdInternal(doctor.getId()) != null) {
            throw new HospitalException("Duplicate doctor ID: " + doctor.getId()
                    + " already exists.");
        }
        doctors[doctorCount] = doctor;
        doctorCount++;
    }

    /**
     * Returns all registered doctors as an array.
     *
     * @return array of all doctors (may be empty)
     */
    public Doctor[] getAllDoctors() {
        Doctor[] result = new Doctor[doctorCount];
        for (int i = 0; i < doctorCount; i++) {
            result[i] = doctors[i];
        }
        return result;
    }

    /**
     * Displays all registered doctors (console output).
     */
    public void viewAllDoctors() {
        if (doctorCount == 0) {
            System.out.println("\nNo doctors registered.");
            return;
        }
        System.out.println("\n=== All Doctors ===");
        for (int i = 0; i < doctorCount; i++) {
            doctors[i].getDetailsString();
        }
    }

    /**
     * Searches for a doctor by ID using a loop.
     *
     * @param id the ID of the doctor to find
     * @return the matching Doctor
     * @throws HospitalException if the ID is empty or no doctor exists
     */
    public Doctor searchDoctorById(String id) throws HospitalException {
        if (id == null || id.trim().isEmpty()) {
            throw new HospitalException("Doctor ID cannot be empty.");
        }
        for (int i = 0; i < doctorCount; i++) {
            if (doctors[i].getId().equalsIgnoreCase(id)) {
                return doctors[i];
            }
        }
        throw new HospitalException("Doctor with ID " + id + " does not exist.");
    }

    /**
     * Searches for doctors by name using a loop and the Searchable interface.
     *
     * @param name the name (or part of it) to search for
     * @return an array of matching doctors (may be empty)
     * @throws HospitalException if the name is empty
     */
    public Doctor[] searchDoctorByName(String name) throws HospitalException {
        if (name == null || name.trim().isEmpty()) {
            throw new HospitalException("Search name cannot be empty.");
        }
        Doctor[] result = new Doctor[doctors.length];
        int found = 0;
        for (int i = 0; i < doctorCount; i++) {
            Searchable s = doctors[i]; // polymorphism: Doctor as Searchable
            if (s.matches(name)) {
                result[found] = doctors[i];
                found++;
            }
        }
        Doctor[] trimmed = new Doctor[found];
        for (int i = 0; i < found; i++) {
            trimmed[i] = result[i];
        }
        return trimmed;
    }

    /**
     * Searches for doctors by specialization using a loop and the Searchable
     * interface.
     *
     * @param specialization the specialization to search for
     * @return an array of matching doctors (may be empty)
     * @throws HospitalException if the specialization is empty
     */
    public Doctor[] searchDoctorBySpecialization(String specialization)
            throws HospitalException {
        if (specialization == null || specialization.trim().isEmpty()) {
            throw new HospitalException("Search specialization cannot be empty.");
        }
        Doctor[] result = new Doctor[doctors.length];
        int found = 0;
        for (int i = 0; i < doctorCount; i++) {
            Searchable s = doctors[i]; // polymorphism: Doctor as Searchable
            if (s.matches(specialization)) {
                result[found] = doctors[i];
                found++;
            }
        }
        Doctor[] trimmed = new Doctor[found];
        for (int i = 0; i < found; i++) {
            trimmed[i] = result[i];
        }
        return trimmed;
    }

    // ==================== Phase 3: Schedule Management ====================

    /**
     * Adds a new doctor schedule slot to the system.
     * <p>
     * Business rules:
     * <ul>
     *     <li>The doctor must already be registered.</li>
     *     <li>Schedule IDs must be unique.</li>
     *     <li>Dates and times must be valid.</li>
     *     <li>Start time must be earlier than end time.</li>
     *     <li>Reject overlapping schedules for the same doctor.</li>
     *     <li>Reject past schedules when creating new availability.</li>
     * </ul>
     *
     * @param scheduleId  the unique identifier of the schedule
     * @param doctorId    the ID of the doctor this schedule belongs to
     * @param date        the date of the appointment slot (yyyy-MM-dd)
     * @param startTime   the start time of the slot (HH:mm)
     * @param endTime     the end time of the slot (HH:mm)
     * @throws HospitalException if any business rule is violated or array is full
     */
    public void addDoctorSchedule(String scheduleId, String doctorId,
                                  String date, String startTime, String endTime)
            throws HospitalException {
        validateRequiredFields(scheduleId, doctorId, date, startTime, endTime);

        // Doctor must exist
        Doctor doctor = searchDoctorByIdInternal(doctorId);
        if (doctor == null) {
            throw new HospitalException("Doctor with ID " + doctorId
                    + " is not registered. Cannot add schedule.");
        }

        // Schedule ID must be unique
        if (searchScheduleByIdInternal(scheduleId) != null) {
            throw new HospitalException("Duplicate schedule ID: " + scheduleId
                    + " already exists.");
        }

        // Validate date and time formats
        LocalDate scheduleDate = parseDate(date);
        LocalTime start = parseTime(startTime);
        LocalTime end = parseTime(endTime);

        // Start time must be earlier than end time
        if (!start.isBefore(end)) {
            throw new HospitalException("Start time must be earlier than end time.");
        }

        // Reject past schedules
        LocalDate today = LocalDate.now();
        LocalTime now = LocalTime.now();
        if (scheduleDate.isBefore(today)
                || (scheduleDate.isEqual(today) && !end.isAfter(now))) {
            throw new HospitalException("Cannot create a schedule in the past.");
        }

        // Reject overlapping schedules for the same doctor
        if (hasScheduleOverlap(doctor, scheduleDate, start, end)) {
            throw new HospitalException("Overlapping schedule detected for Dr. "
                    + doctor.getName() + " on " + date + " from " + startTime
                    + " to " + endTime + ".");
        }

        if (scheduleCount >= schedules.length) {
            throw new HospitalException("Schedule list is full.");
        }

        Schedule schedule = new Schedule(scheduleId, doctor, date, startTime, endTime);
        schedules[scheduleCount] = schedule;
        scheduleCount++;
    }

    /**
     * Returns all schedules as an array.
     *
     * @return array of all schedules (may be empty)
     */
    public Schedule[] getAllSchedules() {
        Schedule[] result = new Schedule[scheduleCount];
        for (int i = 0; i < scheduleCount; i++) {
            result[i] = schedules[i];
        }
        return result;
    }

    /**
     * Displays all schedules (console output).
     */
    public void viewAllSchedules() {
        if (scheduleCount == 0) {
            System.out.println("\nNo schedules available.");
            return;
        }
        System.out.println("\n=== All Schedules ===");
        for (int i = 0; i < scheduleCount; i++) {
            schedules[i].getDetailsString();
        }
    }

    /**
     * Displays all schedules for a specific doctor (console output).
     *
     * @param doctorId the ID of the doctor
     * @throws HospitalException if the doctor does not exist
     */
    public void viewSchedulesByDoctor(String doctorId) throws HospitalException {
        Doctor doctor = searchDoctorByIdInternal(doctorId);
        if (doctor == null) {
            throw new HospitalException("Doctor with ID " + doctorId
                    + " does not exist.");
        }
        boolean found = false;
        System.out.println("\n=== Schedules for Dr. " + doctor.getName()
                + " (" + doctorId + ") ===");
        for (int i = 0; i < scheduleCount; i++) {
            if (schedules[i].getDoctor() != null
                    && schedules[i].getDoctor().getId().equalsIgnoreCase(doctorId)) {
                schedules[i].getDetailsString();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No schedules found for this doctor.");
        }
    }

    /**
     * Returns schedules for a specific doctor as an array.
     *
     * @param doctorId the ID of the doctor
     * @return array of schedules for the doctor (may be empty)
     * @throws HospitalException if the doctor does not exist
     */
    public Schedule[] getSchedulesByDoctor(String doctorId) throws HospitalException {
        Doctor doctor = searchDoctorByIdInternal(doctorId);
        if (doctor == null) {
            throw new HospitalException("Doctor with ID " + doctorId
                    + " does not exist.");
        }
        Schedule[] result = new Schedule[scheduleCount];
        int found = 0;
        for (int i = 0; i < scheduleCount; i++) {
            if (schedules[i].getDoctor() != null
                    && schedules[i].getDoctor().getId().equalsIgnoreCase(doctorId)) {
                result[found] = schedules[i];
                found++;
            }
        }
        Schedule[] trimmed = new Schedule[found];
        for (int i = 0; i < found; i++) {
            trimmed[i] = result[i];
        }
        return trimmed;
    }

    /**
     * Searches for a schedule by ID using a loop.
     *
     * @param id the ID of the schedule to find
     * @return the matching Schedule
     * @throws HospitalException if the ID is empty or no schedule exists
     */
    public Schedule searchScheduleById(String id) throws HospitalException {
        if (id == null || id.trim().isEmpty()) {
            throw new HospitalException("Schedule ID cannot be empty.");
        }
        for (int i = 0; i < scheduleCount; i++) {
            if (schedules[i].getScheduleId().equalsIgnoreCase(id)) {
                return schedules[i];
            }
        }
        throw new HospitalException("Schedule with ID " + id + " does not exist.");
    }

    /**
     * Checks whether a doctor is available for a given date and time slot.
     * <p>
     * A doctor is available if no schedule exists for them that overlaps the
     * requested time.
     *
     * @param doctorId   the ID of the doctor
     * @param date       the date to check (yyyy-MM-dd)
     * @param startTime  the start time to check (HH:mm)
     * @param endTime    the end time to check (HH:mm)
     * @return {@code true} if the doctor is available, {@code false} otherwise
     * @throws HospitalException if the doctor does not exist or inputs are invalid
     */
    public boolean checkDoctorAvailability(String doctorId, String date,
                                           String startTime, String endTime)
            throws HospitalException {
        Doctor doctor = searchDoctorByIdInternal(doctorId);
        if (doctor == null) {
            throw new HospitalException("Doctor with ID " + doctorId
                    + " does not exist.");
        }
        validateRequiredFields(date, startTime, endTime);
        LocalDate scheduleDate = parseDate(date);
        LocalTime start = parseTime(startTime);
        LocalTime end = parseTime(endTime);

        if (!start.isBefore(end)) {
            throw new HospitalException("Start time must be earlier than end time.");
        }

        return !hasScheduleOverlap(doctor, scheduleDate, start, end);
    }

    // ==================== Phase 4: Appointment Management ====================

    /**
     * Books a new appointment.
     * <p>
     * Business rules:
     * <ul>
     *     <li>Patient and doctor must exist.</li>
     *     <li>Selected schedule must belong to the selected doctor.</li>
     *     <li>Appointment IDs must be unique.</li>
     *     <li>Only available future schedules can be booked.</li>
     *     <li>Prevent double booking of the same schedule.</li>
     *     <li>Prevent overlapping appointments for the same patient.</li>
     * </ul>
     *
     * @param appointmentId the unique identifier of the appointment
     * @param patientId     the ID of the patient
     * @param doctorId      the ID of the doctor
     * @param scheduleId    the ID of the schedule slot
     * @throws HospitalException if any business rule is violated or array is full
     */
    public void bookAppointment(String appointmentId, String patientId,
                                String doctorId, String scheduleId)
            throws HospitalException {
        validateRequiredFields(appointmentId, patientId, doctorId, scheduleId);

        // Appointment ID must be unique
        if (searchAppointmentByIdInternal(appointmentId) != null) {
            throw new HospitalException("Duplicate appointment ID: "
                    + appointmentId + " already exists.");
        }

        // Patient must exist
        Patient patient = searchPatientByIdInternal(patientId);
        if (patient == null) {
            throw new HospitalException("Patient with ID " + patientId
                    + " does not exist.");
        }

        // Doctor must exist
        Doctor doctor = searchDoctorByIdInternal(doctorId);
        if (doctor == null) {
            throw new HospitalException("Doctor with ID " + doctorId
                    + " does not exist.");
        }

        // Schedule must exist
        Schedule schedule = searchScheduleByIdInternal(scheduleId);
        if (schedule == null) {
            throw new HospitalException("Schedule with ID " + scheduleId
                    + " does not exist.");
        }

        // Schedule must belong to the selected doctor
        if (schedule.getDoctor() == null
                || !schedule.getDoctor().getId().equalsIgnoreCase(doctorId)) {
            throw new HospitalException("Schedule " + scheduleId
                    + " does not belong to Doctor " + doctorId + ".");
        }

        // Schedule must be available
        if (!schedule.isAvailable()) {
            throw new HospitalException("Schedule " + scheduleId
                    + " is already booked.");
        }

        // Schedule must be in the future
        LocalDate scheduleDate = parseDate(schedule.getDate());
        LocalTime start = parseTime(schedule.getStartTime());
        LocalTime end = parseTime(schedule.getEndTime());
        LocalDate today = LocalDate.now();
        LocalTime now = LocalTime.now();
        if (scheduleDate.isBefore(today)
                || (scheduleDate.isEqual(today) && !end.isAfter(now))) {
            throw new HospitalException("Cannot book a schedule in the past.");
        }

        // Prevent double booking of the same schedule
        if (isScheduleBooked(scheduleId)) {
            throw new HospitalException("Schedule " + scheduleId
                    + " is already booked by another appointment.");
        }

        // Prevent overlapping appointments for the same patient
        if (hasPatientOverlap(patient, scheduleDate, start, end)) {
            throw new HospitalException("Patient " + patient.getName()
                    + " already has an appointment overlapping this time slot.");
        }

        if (appointmentCount >= appointments.length) {
            throw new HospitalException("Appointment list is full.");
        }

        Appointment appointment = new Appointment(appointmentId, patient, doctor,
                schedule, STATUS_BOOKED);
        appointments[appointmentCount] = appointment;
        appointmentCount++;
        schedule.setAvailable(false);
    }

    /**
     * Cancels an appointment by setting its status to CANCELLED and releasing
     * the reserved schedule.
     *
     * @param appointmentId the ID of the appointment to cancel
     * @throws HospitalException if the appointment does not exist or is already cancelled
     */
    public void cancelAppointment(String appointmentId) throws HospitalException {
        if (appointmentId == null || appointmentId.trim().isEmpty()) {
            throw new HospitalException("Appointment ID cannot be empty.");
        }
        Appointment appointment = searchAppointmentByIdInternal(appointmentId);
        if (appointment == null) {
            throw new HospitalException("Appointment with ID " + appointmentId
                    + " does not exist.");
        }
        if (STATUS_CANCELLED.equalsIgnoreCase(appointment.getStatus())) {
            throw new HospitalException("Appointment " + appointmentId
                    + " is already cancelled. Repeated cancellation is not allowed.");
        }
        appointment.setStatus(STATUS_CANCELLED);
        if (appointment.getSchedule() != null) {
            appointment.getSchedule().setAvailable(true);
        }
    }

    /**
     * Reschedules an existing appointment to a new schedule slot.
     * <p>
     * Validates the new schedule before changing the existing appointment.
     * The old schedule slot is released and the new one is reserved.
     *
     * @param appointmentId the ID of the appointment to reschedule
     * @param newScheduleId the ID of the new schedule slot
     * @throws HospitalException if validation fails or records do not exist
     */
    public void rescheduleAppointment(String appointmentId, String newScheduleId)
            throws HospitalException {
        if (appointmentId == null || appointmentId.trim().isEmpty()) {
            throw new HospitalException("Appointment ID cannot be empty.");
        }
        if (newScheduleId == null || newScheduleId.trim().isEmpty()) {
            throw new HospitalException("New schedule ID cannot be empty.");
        }

        Appointment appointment = searchAppointmentByIdInternal(appointmentId);
        if (appointment == null) {
            throw new HospitalException("Appointment with ID " + appointmentId
                    + " does not exist.");
        }
        if (STATUS_CANCELLED.equalsIgnoreCase(appointment.getStatus())) {
            throw new HospitalException("Cannot reschedule a cancelled appointment.");
        }

        Schedule newSchedule = searchScheduleByIdInternal(newScheduleId);
        if (newSchedule == null) {
            throw new HospitalException("New schedule with ID " + newScheduleId
                    + " does not exist.");
        }

        // New schedule must belong to the same doctor
        if (appointment.getDoctor() == null
                || !newSchedule.getDoctor().getId()
                .equalsIgnoreCase(appointment.getDoctor().getId())) {
            throw new HospitalException("New schedule does not belong to the same doctor.");
        }

        // New schedule must be available
        if (!newSchedule.isAvailable()) {
            throw new HospitalException("New schedule " + newScheduleId
                    + " is already booked.");
        }

        // New schedule must be in the future
        LocalDate newDate = parseDate(newSchedule.getDate());
        LocalTime newStart = parseTime(newSchedule.getStartTime());
        LocalTime newEnd = parseTime(newSchedule.getEndTime());
        LocalDate today = LocalDate.now();
        LocalTime now = LocalTime.now();
        if (newDate.isBefore(today)
                || (newDate.isEqual(today) && !newEnd.isAfter(now))) {
            throw new HospitalException("Cannot reschedule to a past schedule.");
        }

        // Prevent overlapping appointments for the same patient
        if (hasPatientOverlapExcluding(appointment, newDate, newStart, newEnd)) {
            throw new HospitalException("Patient already has an appointment "
                    + "overlapping the new time slot.");
        }

        // Release old schedule and book new one
        if (appointment.getSchedule() != null) {
            appointment.getSchedule().setAvailable(true);
        }
        appointment.setSchedule(newSchedule);
        newSchedule.setAvailable(false);
    }

    /**
     * Returns all appointments as an array.
     *
     * @return array of all appointments (may be empty)
     */
    public Appointment[] getAllAppointments() {
        Appointment[] result = new Appointment[appointmentCount];
        for (int i = 0; i < appointmentCount; i++) {
            result[i] = appointments[i];
        }
        return result;
    }

    /**
     * Displays all appointments (console output).
     */
    public void viewAllAppointments() {
        if (appointmentCount == 0) {
            System.out.println("\nNo appointments booked.");
            return;
        }
        System.out.println("\n=== All Appointments ===");
        for (int i = 0; i < appointmentCount; i++) {
            appointments[i].getDetailsString();
        }
    }

    /**
     * Searches for an appointment by ID using a loop.
     *
     * @param id the ID of the appointment to find
     * @return the matching Appointment
     * @throws HospitalException if the ID is empty or no appointment exists
     */
    public Appointment searchAppointmentById(String id) throws HospitalException {
        if (id == null || id.trim().isEmpty()) {
            throw new HospitalException("Appointment ID cannot be empty.");
        }
        for (int i = 0; i < appointmentCount; i++) {
            if (appointments[i].getAppointmentId().equalsIgnoreCase(id)) {
                return appointments[i];
            }
        }
        throw new HospitalException("Appointment with ID " + id + " does not exist.");
    }

    /**
     * Returns appointments for a specific patient as an array.
     *
     * @param patientId the ID of the patient
     * @return array of appointments for the patient (may be empty)
     * @throws HospitalException if the patient does not exist
     */
    public Appointment[] getAppointmentsByPatient(String patientId) throws HospitalException {
        Patient patient = searchPatientByIdInternal(patientId);
        if (patient == null) {
            throw new HospitalException("Patient with ID " + patientId
                    + " does not exist.");
        }
        Appointment[] result = new Appointment[appointmentCount];
        int found = 0;
        for (int i = 0; i < appointmentCount; i++) {
            if (appointments[i].getPatient() != null
                    && appointments[i].getPatient().getId().equalsIgnoreCase(patientId)) {
                result[found] = appointments[i];
                found++;
            }
        }
        Appointment[] trimmed = new Appointment[found];
        for (int i = 0; i < found; i++) {
            trimmed[i] = result[i];
        }
        return trimmed;
    }

    /**
     * Returns appointments for a specific doctor as an array.
     *
     * @param doctorId the ID of the doctor
     * @return array of appointments for the doctor (may be empty)
     * @throws HospitalException if the doctor does not exist
     */
    public Appointment[] getAppointmentsByDoctor(String doctorId) throws HospitalException {
        Doctor doctor = searchDoctorByIdInternal(doctorId);
        if (doctor == null) {
            throw new HospitalException("Doctor with ID " + doctorId
                    + " does not exist.");
        }
        Appointment[] result = new Appointment[appointmentCount];
        int found = 0;
        for (int i = 0; i < appointmentCount; i++) {
            if (appointments[i].getDoctor() != null
                    && appointments[i].getDoctor().getId().equalsIgnoreCase(doctorId)) {
                result[found] = appointments[i];
                found++;
            }
        }
        Appointment[] trimmed = new Appointment[found];
        for (int i = 0; i < found; i++) {
            trimmed[i] = result[i];
        }
        return trimmed;
    }

    /**
     * Displays all appointments for a specific patient (console output).
     *
     * @param patientId the ID of the patient
     * @throws HospitalException if the patient does not exist
     */
    public void viewAppointmentsByPatient(String patientId) throws HospitalException {
        Patient patient = searchPatientByIdInternal(patientId);
        if (patient == null) {
            throw new HospitalException("Patient with ID " + patientId
                    + " does not exist.");
        }
        boolean found = false;
        System.out.println("\n=== Appointments for Patient " + patientId
                + " (" + patient.getName() + ") ===");
        for (int i = 0; i < appointmentCount; i++) {
            if (appointments[i].getPatient() != null
                    && appointments[i].getPatient().getId().equalsIgnoreCase(patientId)) {
                appointments[i].getDetailsString();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No appointments found for this patient.");
        }
    }

    /**
     * Displays all appointments for a specific doctor (console output).
     *
     * @param doctorId the ID of the doctor
     * @throws HospitalException if the doctor does not exist
     */
    public void viewAppointmentsByDoctor(String doctorId) throws HospitalException {
        Doctor doctor = searchDoctorByIdInternal(doctorId);
        if (doctor == null) {
            throw new HospitalException("Doctor with ID " + doctorId
                    + " does not exist.");
        }
        boolean found = false;
        System.out.println("\n=== Appointments for Doctor " + doctorId
                + " (" + doctor.getName() + ") ===");
        for (int i = 0; i < appointmentCount; i++) {
            if (appointments[i].getDoctor() != null
                    && appointments[i].getDoctor().getId().equalsIgnoreCase(doctorId)) {
                appointments[i].getDetailsString();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No appointments found for this doctor.");
        }
    }

    // ==================== Polymorphism through Person references ===========

    /**
     * Displays the details of a person using a Person reference (console output).
     * <p>
     * Demonstrates <b>polymorphism</b>: the actual {@code getDetailsString()}
     * method invoked depends on the runtime type (Patient or Doctor), even
     * though the parameter is declared as the abstract {@code Person} type.
     *
     * @param person the person whose details to display
     * @throws HospitalException if the person is null
     */
    public void displayPersonDetails(Person person) throws HospitalException {
        if (person == null) {
            throw new HospitalException("Person cannot be null.");
        }
        person.getDetailsString();
    }

    // ==================== Count getters ===================================

    public int getPatientCount() {
        return patientCount;
    }

    public int getDoctorCount() {
        return doctorCount;
    }

    public int getScheduleCount() {
        return scheduleCount;
    }

    public int getAppointmentCount() {
        return appointmentCount;
    }

    // ==================== Private helpers =================================

    private Patient searchPatientByIdInternal(String id) {
        for (int i = 0; i < patientCount; i++) {
            if (patients[i].getId().equalsIgnoreCase(id)) {
                return patients[i];
            }
        }
        return null;
    }

    private Doctor searchDoctorByIdInternal(String id) {
        for (int i = 0; i < doctorCount; i++) {
            if (doctors[i].getId().equalsIgnoreCase(id)) {
                return doctors[i];
            }
        }
        return null;
    }

    private Schedule searchScheduleByIdInternal(String id) {
        for (int i = 0; i < scheduleCount; i++) {
            if (schedules[i].getScheduleId().equalsIgnoreCase(id)) {
                return schedules[i];
            }
        }
        return null;
    }

    private Appointment searchAppointmentByIdInternal(String id) {
        for (int i = 0; i < appointmentCount; i++) {
            if (appointments[i].getAppointmentId().equalsIgnoreCase(id)) {
                return appointments[i];
            }
        }
        return null;
    }

    /**
     * Validates that none of the given fields are null or empty.
     */
    private void validateRequiredFields(String... fields) throws HospitalException {
        for (String field : fields) {
            if (field == null || field.trim().isEmpty()) {
                throw new HospitalException("Required field cannot be empty.");
            }
        }
    }

    /**
     * Validates that the patient age is within a valid range (1 to 120).
     */
    private void validateAge(int age) throws HospitalException {
        if (age <= 0 || age > 120) {
            throw new HospitalException("Invalid patient age: " + age
                    + ". Age must be between 1 and 120.");
        }
    }

    /**
     * Parses a date string in yyyy-MM-dd format.
     */
    private LocalDate parseDate(String date) throws HospitalException {
        try {
            return LocalDate.parse(date, DateTimeFormatter.ISO_LOCAL_DATE);
        } catch (DateTimeParseException e) {
            throw new HospitalException("Invalid date format: " + date
                    + ". Use yyyy-MM-dd.");
        }
    }

    /**
     * Parses a time string in HH:mm format.
     */
    private LocalTime parseTime(String time) throws HospitalException {
        try {
            return LocalTime.parse(time, DateTimeFormatter.ofPattern("HH:mm"));
        } catch (DateTimeParseException e) {
            throw new HospitalException("Invalid time format: " + time
                    + ". Use HH:mm.");
        }
    }

    /**
     * Checks whether a doctor has a schedule that overlaps the given slot.
     */
    private boolean hasScheduleOverlap(Doctor doctor, LocalDate date,
                                       LocalTime start, LocalTime end)
            throws HospitalException {
        for (int i = 0; i < scheduleCount; i++) {
            Schedule s = schedules[i];
            if (s.getDoctor() != null
                    && s.getDoctor().getId().equalsIgnoreCase(doctor.getId())
                    && s.getDate().equals(date.toString())) {
                LocalTime sStart = parseTime(s.getStartTime());
                LocalTime sEnd = parseTime(s.getEndTime());
                // Overlap check: intervals [start, end) and [sStart, sEnd)
                if (start.isBefore(sEnd) && sStart.isBefore(end)) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Checks whether a schedule is already booked by an appointment.
     */
    private boolean isScheduleBooked(String scheduleId) {
        for (int i = 0; i < appointmentCount; i++) {
            Appointment ap = appointments[i];
            if (ap.getSchedule() != null
                    && ap.getSchedule().getScheduleId().equalsIgnoreCase(scheduleId)
                    && STATUS_BOOKED.equalsIgnoreCase(ap.getStatus())) {
                return true;
            }
        }
        return false;
    }

    /**
     * Checks whether a patient has an appointment overlapping the given slot.
     */
    private boolean hasPatientOverlap(Patient patient, LocalDate date,
                                      LocalTime start, LocalTime end)
            throws HospitalException {
        for (int i = 0; i < appointmentCount; i++) {
            Appointment ap = appointments[i];
            if (ap.getPatient() != null
                    && ap.getPatient().getId().equalsIgnoreCase(patient.getId())
                    && STATUS_BOOKED.equalsIgnoreCase(ap.getStatus())
                    && ap.getSchedule() != null
                    && ap.getSchedule().getDate().equals(date.toString())) {
                LocalTime aStart = parseTime(ap.getSchedule().getStartTime());
                LocalTime aEnd = parseTime(ap.getSchedule().getEndTime());
                if (start.isBefore(aEnd) && aStart.isBefore(end)) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Checks whether a patient has an appointment overlapping the given slot,
     * excluding the specified appointment (used during rescheduling).
     */
    private boolean hasPatientOverlapExcluding(Appointment exclude, LocalDate date,
                                               LocalTime start, LocalTime end)
            throws HospitalException {
        for (int i = 0; i < appointmentCount; i++) {
            Appointment ap = appointments[i];
            if (ap == exclude) {
                continue;
            }
            if (ap.getPatient() != null
                    && ap.getPatient().getId().equalsIgnoreCase(
                    exclude.getPatient().getId())
                    && STATUS_BOOKED.equalsIgnoreCase(ap.getStatus())
                    && ap.getSchedule() != null
                    && ap.getSchedule().getDate().equals(date.toString())) {
                LocalTime aStart = parseTime(ap.getSchedule().getStartTime());
                LocalTime aEnd = parseTime(ap.getSchedule().getEndTime());
                if (start.isBefore(aEnd) && aStart.isBefore(end)) {
                    return true;
                }
            }
        }
        return false;
    }
}
