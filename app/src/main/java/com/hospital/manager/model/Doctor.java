package com.hospital.manager.model;

import com.hospital.manager.interfaces.Searchable;

/**
 * Represents a doctor in the hospital system.
 * <p>
 * Demonstrates <b>inheritance</b> by extending {@link Person} and
 * <b>polymorphism</b> by implementing {@link Searchable} and overriding
 * {@code getDetailsString()} and {@code matches()}.
 */
public class Doctor extends Person implements Searchable {

    private String specialization;
    private String qualification;
    private int experienceYears;

    /**
     * Constructs a Doctor with the given details.
     *
     * @param id               the unique identifier of the doctor
     * @param name             the full name of the doctor
     * @param phoneNumber      the contact phone number of the doctor
     * @param specialization   the medical specialization of the doctor
     * @param qualification    the doctor's qualification
     * @param experienceYears  years of experience
     */
    public Doctor(String id, String name, String phoneNumber,
                  String specialization, String qualification,
                  int experienceYears) {
        super(id, name, phoneNumber);
        this.specialization = specialization;
        this.qualification = qualification;
        this.experienceYears = experienceYears;
    }

    // --- Getters and Setters (Encapsulation) ---

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }

    public int getExperienceYears() {
        return experienceYears;
    }

    public void setExperienceYears(int experienceYears) {
        this.experienceYears = experienceYears;
    }

    /**
     * Returns the details of the doctor as a formatted string.
     */
    @Override
    public String getDetailsString() {
        return "----- Doctor Details -----\n"
                + "Doctor ID      : " + getId() + "\n"
                + "Name           : " + getName() + "\n"
                + "Phone          : " + getPhoneNumber() + "\n"
                + "Specialization : " + specialization + "\n"
                + "Qualification  : " + qualification + "\n"
                + "Experience     : " + experienceYears + " year(s)\n"
                + "--------------------------";
    }

    /**
     * Checks whether this doctor matches the given search keyword.
     * A match is found if the keyword is contained in the doctor's name,
     * ID, specialization, or qualification.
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
                || specialization.toLowerCase().contains(lower)
                || (qualification != null
                && qualification.toLowerCase().contains(lower));
    }
}
