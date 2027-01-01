package com.hospital.manager.model;

import com.hospital.manager.interfaces.Searchable;

/**
 * Represents a patient in the hospital system.
 * <p>
 * Demonstrates <b>inheritance</b> by extending {@link Person} and
 * <b>polymorphism</b> by implementing {@link Searchable} and overriding
 * {@code getDetailsString()} and {@code matches()}.
 */
public class Patient extends Person implements Searchable {

    private int age;
    private String gender;
    private String medicalHistory;

    /**
     * Constructs a Patient with the given details.
     *
     * @param id             the unique identifier of the patient
     * @param name           the full name of the patient
     * @param phoneNumber    the contact phone number of the patient
     * @param age            the age of the patient
     * @param gender         the gender of the patient
     * @param medicalHistory brief medical history of the patient
     */
    public Patient(String id, String name, String phoneNumber,
                   int age, String gender, String medicalHistory) {
        super(id, name, phoneNumber);
        this.age = age;
        this.gender = gender;
        this.medicalHistory = medicalHistory;
    }

    // --- Getters and Setters (Encapsulation) ---

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getMedicalHistory() {
        return medicalHistory;
    }

    public void setMedicalHistory(String medicalHistory) {
        this.medicalHistory = medicalHistory;
    }

    /**
     * Returns the details of the patient as a formatted string.
     */
    @Override
    public String getDetailsString() {
        return "----- Patient Details -----\n"
                + "Patient ID     : " + getId() + "\n"
                + "Name           : " + getName() + "\n"
                + "Phone          : " + getPhoneNumber() + "\n"
                + "Age            : " + age + "\n"
                + "Gender         : " + gender + "\n"
                + "Medical History: " + medicalHistory + "\n"
                + "---------------------------";
    }

    /**
     * Checks whether this patient matches the given search keyword.
     * A match is found if the keyword is contained in the patient's name,
     * ID, gender, age, or medical history.
     *
     * @param keyword the text to search for
     * @return {@code true} if a match is found, otherwise {@code false}
     */
    @Override
    public boolean matches(String keyword) {
        if (keyword == null || keyword.isEmpty()) {
            return false;
        }
        String lower = keyword.toLowerCase();
        return getName().toLowerCase().contains(lower)
                || getId().toLowerCase().contains(lower)
                || gender.toLowerCase().contains(lower)
                || String.valueOf(age).contains(lower)
                || (medicalHistory != null
                && medicalHistory.toLowerCase().contains(lower));
    }
}
