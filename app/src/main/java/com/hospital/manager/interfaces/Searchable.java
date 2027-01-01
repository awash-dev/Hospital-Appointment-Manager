package com.hospital.manager.interfaces;

/**
 * Defines a contract for objects that can be searched by a keyword.
 * <p>
 * Demonstrates <b>polymorphism</b> through interface implementation: both
 * {@link com.hospital.manager.model.Patient} and
 * {@link com.hospital.manager.model.Doctor} implement this interface,
 * allowing them to be searched uniformly.
 */
public interface Searchable {

    /**
     * Checks whether this object matches the given search keyword.
     *
     * @param keyword the text to search for
     * @return {@code true} if the object matches the keyword, otherwise
     *         {@code false}
     */
    boolean matches(String keyword);
}
