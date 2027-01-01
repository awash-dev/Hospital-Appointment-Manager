package com.hospital.manager.exception;

/**
 * Base custom exception for the hospital appointment system.
 * <p>
 * Thrown when an error occurs during hospital operations, such as trying to
 * add a duplicate record, booking an appointment for a non-existent patient or
 * doctor, or attempting to cancel an appointment that does not exist.
 */
public class HospitalException extends Exception {

    /**
     * Constructs a HospitalException with the specified detail message.
     *
     * @param message the detail message describing the error
     */
    public HospitalException(String message) {
        super(message);
    }
}
