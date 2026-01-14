package com.studyboard.utils;

/**
 * Centralized error message constants used across services.
 */
public final class ErrorMessages {

    private ErrorMessages() {
        // Utility class
    }

    /**
     * Error message used when a username is already taken.
     */
    public static final String USERNAME_ALREADY_EXISTS = "Username already exists";
    /**
     * Error message used when an email is already registered.
     */
    public static final String EMAIL_ALREADY_EXISTS = "Email already exists";
    /**
     * Error message used when a student cannot be found.
     */
    public static final String STUDENT_NOT_FOUND = "Student not found";
    /**
     * Error message used when a tutor cannot be found.
     */
    public static final String TUTOR_NOT_FOUND = "Tutor not found";
    /**
     * Error message used when a subject name is already in use.
     */
    public static final String SUBJECT_NAME_ALREADY_EXISTS = "Subject name already exists";
    /**
     * Error message used when a subject cannot be found.
     */
    public static final String SUBJECT_NOT_FOUND = "Subject not found";
    /**
     * Error message used when a prerequisite subject cannot be found.
     */
    public static final String PREREQUISITE_SUBJECT_NOT_FOUND = "Prerequisite subject not found";
    /**
     * Error message used when a subject is set as its own prerequisite.
     */
    public static final String SUBJECT_CANNOT_BE_ITS_OWN_PREREQUISITE = "A subject cannot be its own prerequisite";
    /**
     * Error message used when a prerequisite relationship already exists.
     */
    public static final String PREREQUISITE_ALREADY_EXISTS = "Prerequisite already exists";
    /**
     * Error message used when a tutor is required for a listing.
     */
    public static final String TUTOR_REQUIRED_FOR_LISTING = "Tutor is required for listing";
    /**
     * Error message used when a listing cannot be found.
     */
    public static final String LISTING_NOT_FOUND = "Listing not found";
    /**
     * Error message used when a subject is already associated with a listing.
     */
    public static final String SUBJECT_ALREADY_ADDED_TO_LISTING = "Subject already added to listing";
    /**
     * Error message used when a booking cannot be found.
     */
    public static final String BOOKING_NOT_FOUND = "Booking not found";
}
