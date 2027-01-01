package com.hospital.manager.exception;

/**
 * Thrown when a requested patient cannot be found in the system.
 */
public class PatientNotFoundException extends HospitalException {

    public PatientNotFoundException(String message) {
        super(message);
    }
}
