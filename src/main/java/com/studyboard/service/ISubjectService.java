package com.studyboard.service;

import com.studyboard.entity.Subject;

import java.util.List;
import java.util.Optional;

/**
 * Service interface for Subject entity operations.
 * Defines the contract for subject business logic including prerequisite management.
 */
public interface ISubjectService {

    /**
     * Creates a new subject.
     *
     * @param subject the subject to create
     * @return the created subject
     * @throws IllegalArgumentException if name already exists
     */
    Subject createSubject(Subject subject);

    /**
     * Finds a subject by ID.
     *
     * @param id the subject ID
     * @return an Optional containing the subject if found
     */
    Optional<Subject> findById(Long id);

    /**
     * Finds a subject by name.
     *
     * @param name the name to search for
     * @return an Optional containing the subject if found
     */
    Optional<Subject> findByName(String name);

    /**
     * Finds all subjects.
     *
     * @return a list of all subjects
     */
    List<Subject> findAll();

    /**
     * Finds all subjects by category.
     *
     * @param category the category to search for
     * @return a list of subjects matching the category
     */
    List<Subject> findByCategory(String category);

    /**
     * Finds all subjects that have the specified subject as a prerequisite.
     *
     * @param prerequisiteId the ID of the prerequisite subject
     * @return a list of subjects that require the specified prerequisite
     */
    List<Subject> findByPrerequisiteId(Long prerequisiteId);

    /**
     * Adds a prerequisite relationship between two subjects.
     *
     * @param subjectId the ID of the subject
     * @param prerequisiteId the ID of the prerequisite subject
     * @throws IllegalArgumentException if either subject not found or if creating circular dependency
     */
    void addPrerequisite(Long subjectId, Long prerequisiteId);

    /**
     * Removes a prerequisite relationship between two subjects.
     *
     * @param subjectId the ID of the subject
     * @param prerequisiteId the ID of the prerequisite subject to remove
     * @throws IllegalArgumentException if either subject not found
     */
    void removePrerequisite(Long subjectId, Long prerequisiteId);

    /**
     * Updates an existing subject.
     *
     * @param subject the subject to update
     * @return the updated subject
     * @throws IllegalArgumentException if subject not found
     */
    Subject updateSubject(Subject subject);

    /**
     * Deletes a subject by ID.
     *
     * @param id the subject ID
     * @throws IllegalArgumentException if subject not found
     */
    void deleteSubject(Long id);
}
