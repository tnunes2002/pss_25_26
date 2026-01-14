package com.studyboard.repository;

import com.studyboard.entity.Tutor;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Tutor entity.
 * Provides database operations for managing tutors.
 */
@Repository
public interface TutorRepository extends BaseRepository<Tutor, Long> {

    /**
     * Finds a tutor by username.
     *
     * @param username the username to search for
     * @return an Optional containing the tutor if found
     */
    Optional<Tutor> findByUsername(String username);

    /**
     * Finds a tutor by email address.
     *
     * @param email the email to search for
     * @return an Optional containing the tutor if found
     */
    Optional<Tutor> findByEmail(String email);

    /**
     * Finds all tutors with an hourly rate less than or equal to the specified amount.
     *
     * @param maxRate the maximum hourly rate
     * @return a list of tutors matching the criteria
     */
    List<Tutor> findByHourlyRateLessThanEqual(BigDecimal maxRate);
}
