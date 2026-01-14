package com.studyboard.service;

import com.studyboard.entity.Tutor;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Service interface for Tutor entity operations.
 * Defines the contract for tutor business logic.
 */
public interface ITutorService {

    /**
     * Creates a new tutor.
     *
     * @param tutor the tutor to create
     * @return the created tutor
     * @throws IllegalArgumentException if username or email already exists
     */
    Tutor createTutor(Tutor tutor);

    /**
     * Finds a tutor by ID.
     *
     * @param id the tutor ID
     * @return an Optional containing the tutor if found
     */
    Optional<Tutor> findById(Long id);

    /**
     * Finds a tutor by username.
     *
     * @param username the username to search for
     * @return an Optional containing the tutor if found
     */
    Optional<Tutor> findByUsername(String username);

    /**
     * Finds a tutor by email.
     *
     * @param email the email to search for
     * @return an Optional containing the tutor if found
     */
    Optional<Tutor> findByEmail(String email);

    /**
     * Finds all tutors.
     *
     * @return a list of all tutors
     */
    List<Tutor> findAll();

    /**
     * Finds all tutors with an hourly rate less than or equal to the specified amount.
     *
     * @param maxRate the maximum hourly rate
     * @return a list of tutors matching the criteria
     */
    List<Tutor> findByMaximumRate(BigDecimal maxRate);

    /**
     * Updates an existing tutor.
     *
     * @param tutor the tutor to update
     * @return the updated tutor
     * @throws IllegalArgumentException if tutor not found
     */
    Tutor updateTutor(Tutor tutor);

    /**
     * Deletes a tutor by ID.
     *
     * @param id the tutor ID
     * @throws IllegalArgumentException if tutor not found
     */
    void deleteTutor(Long id);

    /**
     * Deletes all tutors.
     */
    void deleteAll();
}
