package com.hospital.manager.model;

/**
 * Abstract base class representing a person in the hospital system.
 * <p>
 * Demonstrates <b>abstraction</b>: it defines common attributes (id, name,
 * phone number) and an abstract {@code displayDetails()} method that every
 * subclass must implement. It cannot be instantiated directly.
 */
public abstract class Person {

    private String id;
    private String name;
    private String phoneNumber;

    /**
     * Constructs a Person with the given details.
     *
     * @param id           the unique identifier of the person
     * @param name         the full name of the person
     * @param phoneNumber  the contact phone number of the person
     */
    public Person(String id, String name, String phoneNumber) {
        this.id = id;
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    // --- Getters and Setters (Encapsulation) ---

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    /**
     * Returns the details of the person as a formatted string.
     * <p>
     * This is an abstract method, so every subclass must provide its own
     * implementation.
     */
    public abstract String getDetailsString();

    /**
     * Returns a short string representation of the person.
     */
    @Override
    public String toString() {
        return id + " - " + name;
    }
}
