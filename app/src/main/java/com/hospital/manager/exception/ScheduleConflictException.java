package com.hospital.manager.exception;

/**
 * Thrown when a scheduling conflict occurs, for example when a doctor already
 * has an appointment at the requested time or a schedule slot is unavailable.
 */
public class ScheduleConflictException extends HospitalException {

    public ScheduleConflictException(String message) {
        super(message);
    }
}
