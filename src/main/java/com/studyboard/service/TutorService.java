package com.studyboard.service;

import com.studyboard.entity.Tutor;
import com.studyboard.repository.TutorRepository;
import com.studyboard.utils.ErrorMessages;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Service class for Tutor entity.
 * Handles business logic for tutor operations.
 */
@Service
@Transactional
public class TutorService implements ITutorService {

    private final TutorRepository tutorRepository;

    public TutorService(TutorRepository tutorRepository) {
        this.tutorRepository = tutorRepository;
    }

    /**
     * Creates a new tutor.
     *
     * @param tutor the tutor to create
     * @return the created tutor
     * @throws IllegalArgumentException if username or email already exists
     */
    public Tutor createTutor(Tutor tutor) {
        if (tutorRepository.findByUsername(tutor.getUsername()).isPresent()) {
            throw new IllegalArgumentException(ErrorMessages.USERNAME_ALREADY_EXISTS);
        }
        if (tutorRepository.findByEmail(tutor.getEmail()).isPresent()) {
            throw new IllegalArgumentException(ErrorMessages.EMAIL_ALREADY_EXISTS);
        }
        return tutorRepository.save(tutor);
    }

    /**
     * Finds a tutor by ID.
     *
     * @param id the tutor ID
     * @return an Optional containing the tutor if found
     */
    @Transactional(readOnly = true)
    public Optional<Tutor> findById(Long id) {
        return tutorRepository.findById(id);
    }

    /**
     * Finds a tutor by username.
     *
     * @param username the username to search for
     * @return an Optional containing the tutor if found
     */
    @Transactional(readOnly = true)
    public Optional<Tutor> findByUsername(String username) {
        return tutorRepository.findByUsername(username);
    }

    /**
     * Finds a tutor by email.
     *
     * @param email the email to search for
     * @return an Optional containing the tutor if found
     */
    @Transactional(readOnly = true)
    public Optional<Tutor> findByEmail(String email) {
        return tutorRepository.findByEmail(email);
    }

    /**
     * Finds all tutors.
     *
     * @return a list of all tutors
     */
    @Transactional(readOnly = true)
    public List<Tutor> findAll() {
        return tutorRepository.findAll();
    }

    /**
     * Finds all tutors with an hourly rate less than or equal to the specified amount.
     *
     * @param maxRate the maximum hourly rate
     * @return a list of tutors matching the criteria
     */
    @Transactional(readOnly = true)
    public List<Tutor> findByMaximumRate(BigDecimal maxRate) {
        return tutorRepository.findByHourlyRateLessThanEqual(maxRate);
    }

    /**
     * Updates an existing tutor.
     *
     * @param tutor the tutor to update
     * @return the updated tutor
     * @throws IllegalArgumentException if tutor not found
     */
    public Tutor updateTutor(Tutor tutor) {
        if (!tutorRepository.existsById(tutor.getId())) {
            throw new IllegalArgumentException(ErrorMessages.TUTOR_NOT_FOUND);
        }
        return tutorRepository.save(tutor);
    }

    /**
     * Deletes a tutor by ID.
     *
     * @param id the tutor ID
     * @throws IllegalArgumentException if tutor not found
     */
    public void deleteTutor(Long id) {
        if (!tutorRepository.existsById(id)) {
            throw new IllegalArgumentException(ErrorMessages.TUTOR_NOT_FOUND);
        }
        tutorRepository.deleteById(id);
    }

    /**
     * Deletes all tutors.
     */
    public void deleteAll() {
        tutorRepository.deleteAll();   
    }
}
