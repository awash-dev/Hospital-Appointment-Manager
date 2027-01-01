package com.hospital.manager.model;

/**
 * Represents a booked appointment in the hospital system.
 * <p>
 * Demonstrates <b>object relationships</b> (aggregation): an Appointment is
 * associated with a Patient, a Doctor, and a Schedule. It also tracks the
 * current status of the appointment (BOOKED, CANCELLED).
 */
public class Appointment {

    private String appointmentId;
    private Patient patient;
    private Doctor doctor;
    private Schedule schedule;
    private String status;

    /**
     * Constructs an Appointment with the given details.
     *
     * @param appointmentId  the unique identifier of the appointment
     * @param patient        the patient who booked the appointment
     * @param doctor         the doctor the appointment is with
     * @param schedule       the schedule slot of the appointment
     * @param status         the current status of the appointment
     */
    public Appointment(String appointmentId, Patient patient, Doctor doctor,
                       Schedule schedule, String status) {
        this.appointmentId = appointmentId;
        this.patient = patient;
        this.doctor = doctor;
        this.schedule = schedule;
        this.status = status;
    }

    // --- Getters and Setters (Encapsulation) ---

    public String getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(String appointmentId) {
        this.appointmentId = appointmentId;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public Schedule getSchedule() {
        return schedule;
    }

    public void setSchedule(Schedule schedule) {
        this.schedule = schedule;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * Returns the appointment details as a formatted string.
     */
    public String getDetailsString() {
        return "----- Appointment Details -----\n"
                + "Appointment ID : " + appointmentId + "\n"
                + "Status         : " + status + "\n"
                + "Patient        : " + (patient != null ? patient.getName() : "Not assigned") + "\n"
                + "Doctor         : " + (doctor != null ? doctor.getName() : "Not assigned") + "\n"
                + "Schedule ID    : " + (schedule != null ? schedule.getScheduleId() : "Not assigned") + "\n"
                + "Date           : " + (schedule != null ? schedule.getDate() : "N/A") + "\n"
                + "Time           : " + (schedule != null
                ? schedule.getStartTime() + " - " + schedule.getEndTime() : "N/A") + "\n"
                + "-------------------------------";
    }
}
