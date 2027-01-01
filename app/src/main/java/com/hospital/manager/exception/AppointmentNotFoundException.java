package com.hospital.manager.exception;

/**
 * Thrown when a requested appointment cannot be found in the system.
 */
public class AppointmentNotFoundException extends HospitalException {

    public AppointmentNotFoundException(String message) {
        super(message);
    }
}
