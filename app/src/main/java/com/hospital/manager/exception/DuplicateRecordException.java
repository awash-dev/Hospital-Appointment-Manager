package com.hospital.manager.exception;

/**
 * Thrown when attempting to add a record with an ID that already exists.
 */
public class DuplicateRecordException extends HospitalException {

    public DuplicateRecordException(String message) {
        super(message);
    }
}
