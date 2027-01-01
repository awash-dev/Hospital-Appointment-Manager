package com.hospital.manager.model;

/**
 * Represents a doctor's schedule (an available time slot).
 * <p>
 * Demonstrates an <b>object relationship</b>: a Schedule is associated with a
 * Doctor (aggregation), meaning a schedule belongs to a specific doctor.
 */
public class Schedule {

    private String scheduleId;
    private Doctor doctor;
    private String date;
    private String startTime;
    private String endTime;
    private boolean isAvailable;

    /**
     * Constructs a Schedule with the given details.
     *
     * @param scheduleId  the unique identifier of the schedule
     * @param doctor      the doctor this schedule belongs to
     * @param date        the date of the appointment slot
     * @param startTime   the start time of the slot
     * @param endTime     the end time of the slot
     */
    public Schedule(String scheduleId, Doctor doctor, String date,
                    String startTime, String endTime) {
        this.scheduleId = scheduleId;
        this.doctor = doctor;
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.isAvailable = true;
    }

    // --- Getters and Setters (Encapsulation) ---

    public String getScheduleId() {
        return scheduleId;
    }

    public void setScheduleId(String scheduleId) {
        this.scheduleId = scheduleId;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    /**
     * Returns the schedule details as a formatted string.
     */
    public String getDetailsString() {
        return "----- Schedule Details -----\n"
                + "Schedule ID : " + scheduleId + "\n"
                + "Doctor      : " + (doctor != null ? doctor.getName() : "Not assigned") + "\n"
                + "Date        : " + date + "\n"
                + "Time        : " + startTime + " - " + endTime + "\n"
                + "Status      : " + (isAvailable ? "Available" : "Booked") + "\n"
                + "----------------------------";
    }
}
