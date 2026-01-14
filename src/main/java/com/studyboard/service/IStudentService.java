package com.studyboard.service;

import com.studyboard.entity.Student;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Service interface for Student entity operations.
 * Defines the contract for student business logic.
 */
public interface IStudentService {

    /**
     * Creates a new student.
     *
     * @param student the student to create
     * @return the created student
     * @throws IllegalArgumentException if username or email already exists
     */
    Student createStudent(Student student);

    /**
     * Finds a student by ID.
     *
     * @param id the student ID
     * @return an Optional containing the student if found
     */
    Optional<Student> findById(Long id);

    /**
     * Finds a student by username.
     *
     * @param username the username to search for
     * @return an Optional containing the student if found
     */
    Optional<Student> findByUsername(String username);

    /**
     * Finds a student by email.
     *
     * @param email the email to search for
     * @return an Optional containing the student if found
     */
    Optional<Student> findByEmail(String email);

    /**
     * Finds all students.
     *
     * @return a list of all students
     */
    List<Student> findAll();

    /**
     * Finds all students with a budget greater than or equal to the specified amount.
     *
     * @param minBudget the minimum budget
     * @return a list of students matching the criteria
     */
    List<Student> findByMinimumBudget(BigDecimal minBudget);

    /**
     * Updates an existing student.
     *
     * @param student the student to update
     * @return the updated student
     * @throws IllegalArgumentException if student not found
     */
    Student updateStudent(Student student);

    /**
     * Deletes a student by ID.
     *
     * @param id the student ID
     * @throws IllegalArgumentException if student not found
     */
    void deleteStudent(Long id);
}
