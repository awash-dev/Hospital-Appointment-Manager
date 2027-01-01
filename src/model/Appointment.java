package model;

/**
 * Represents a booked appointment in the hospital system.
 * <p>
 * Demonstrates <b>object relationships</b> (aggregation): an Appointment is
 * associated with a Patient, a Doctor, and a Schedule. It also tracks the
 * current status of the appointment (Scheduled, Completed, Cancelled).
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
     * Displays the full appointment details including patient, doctor and
     * schedule information.
     */
    public void displayDetails() {
        System.out.println("----- Appointment Details -----");
        System.out.println("Appointment ID : " + appointmentId);
        System.out.println("Status         : " + status);
        System.out.println("Patient        : "
                + (patient != null ? patient.getName() : "Not assigned"));
        System.out.println("Doctor         : "
                + (doctor != null ? doctor.getName() : "Not assigned"));
        System.out.println("Schedule ID    : "
                + (schedule != null ? schedule.getScheduleId() : "Not assigned"));
        System.out.println("Date           : "
                + (schedule != null ? schedule.getDate() : "N/A"));
        System.out.println("Time           : "
                + (schedule != null
                        ? schedule.getStartTime() + " - " + schedule.getEndTime()
                        : "N/A"));
        System.out.println("-------------------------------");
    }
}
