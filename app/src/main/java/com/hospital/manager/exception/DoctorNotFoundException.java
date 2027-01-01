package com.hospital.manager.exception;

/**
 * Thrown when a requested doctor cannot be found in the system.
 */
public class DoctorNotFoundException extends HospitalException {

    public DoctorNotFoundException(String message) {
        super(message);
    }
}
