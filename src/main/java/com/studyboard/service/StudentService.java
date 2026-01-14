package com.studyboard.service;

import com.studyboard.entity.Student;
import com.studyboard.repository.StudentRepository;
import com.studyboard.utils.ErrorMessages;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Service class for Student entity.
 * Handles business logic for student operations.
 */
@Service
@Transactional
public class StudentService implements IStudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    /**
     * Creates a new student.
     *
     * @param student the student to create
     * @return the created student
     * @throws IllegalArgumentException if username or email already exists
     */
    public Student createStudent(Student student) {
        if (studentRepository.findByUsername(student.getUsername()).isPresent()) {
            throw new IllegalArgumentException(ErrorMessages.USERNAME_ALREADY_EXISTS);
        }
        if (studentRepository.findByEmail(student.getEmail()).isPresent()) {
            throw new IllegalArgumentException(ErrorMessages.EMAIL_ALREADY_EXISTS);
        }
        return studentRepository.save(student);
    }

    /**
     * Finds a student by ID.
     *
     * @param id the student ID
     * @return an Optional containing the student if found
     */
    @Transactional(readOnly = true)
    public Optional<Student> findById(Long id) {
        return studentRepository.findById(id);
    }

    /**
     * Finds a student by username.
     *
     * @param username the username to search for
     * @return an Optional containing the student if found
     */
    @Transactional(readOnly = true)
    public Optional<Student> findByUsername(String username) {
        return studentRepository.findByUsername(username);
    }

    /**
     * Finds a student by email.
     *
     * @param email the email to search for
     * @return an Optional containing the student if found
     */
    @Transactional(readOnly = true)
    public Optional<Student> findByEmail(String email) {
        return studentRepository.findByEmail(email);
    }

    /**
     * Finds all students.
     *
     * @return a list of all students
     */
    @Transactional(readOnly = true)
    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    /**
     * Finds all students with a budget greater than or equal to the specified amount.
     *
     * @param minBudget the minimum budget
     * @return a list of students matching the criteria
     */
    @Transactional(readOnly = true)
    public List<Student> findByMinimumBudget(BigDecimal minBudget) {
        return studentRepository.findByBudgetGreaterThanEqual(minBudget);
    }

    /**
     * Updates an existing student.
     *
     * @param student the student to update
     * @return the updated student
     * @throws IllegalArgumentException if student not found
     */
    public Student updateStudent(Student student) {
        if (!studentRepository.existsById(student.getId())) {
            throw new IllegalArgumentException(ErrorMessages.STUDENT_NOT_FOUND);
        }
        return studentRepository.save(student);
    }

    /**
     * Deletes a student by ID.
     *
     * @param id the student ID
     * @throws IllegalArgumentException if student not found
     */
    public void deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new IllegalArgumentException(ErrorMessages.STUDENT_NOT_FOUND);
        }
        studentRepository.deleteById(id);
    }
}
