package com.studyboard.repository;

import com.studyboard.entity.Student;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Student entity.
 * Provides database operations for managing students.
 */
@Repository
public interface StudentRepository extends BaseRepository<Student, Long> {

    /**
     * Finds a student by username.
     *
     * @param username the username to search for
     * @return an Optional containing the student if found
     */
    Optional<Student> findByUsername(String username);

    /**
     * Finds a student by email address.
     *
     * @param email the email to search for
     * @return an Optional containing the student if found
     */
    Optional<Student> findByEmail(String email);

    /**
     * Finds all students with a budget greater than or equal to the specified amount.
     *
     * @param minBudget the minimum budget
     * @return a list of students matching the criteria
     */
    List<Student> findByBudgetGreaterThanEqual(BigDecimal minBudget);
}
