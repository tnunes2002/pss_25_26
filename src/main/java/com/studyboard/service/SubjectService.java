package com.studyboard.service;

import com.studyboard.entity.Subject;
import com.studyboard.repository.SubjectRepository;
import com.studyboard.utils.ErrorMessages;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Service class for Subject entity.
 * Handles business logic for subject operations including prerequisite management.
 */
@Service
@Transactional
public class SubjectService implements ISubjectService {

    private final SubjectRepository subjectRepository;

    public SubjectService(SubjectRepository subjectRepository) {
        this.subjectRepository = subjectRepository;
    }

    /**
     * Creates a new subject.
     *
     * @param subject the subject to create
     * @return the created subject
     * @throws IllegalArgumentException if name already exists
     */
    public Subject createSubject(Subject subject) {
        if (subjectRepository.findByName(subject.getName()).isPresent()) {
            throw new IllegalArgumentException(ErrorMessages.SUBJECT_NAME_ALREADY_EXISTS);
        }
        return subjectRepository.save(subject);
    }

    /**
     * Finds a subject by ID.
     *
     * @param id the subject ID
     * @return an Optional containing the subject if found
     */
    @Transactional(readOnly = true)
    public Optional<Subject> findById(Long id) {
        return subjectRepository.findById(id);
    }

    /**
     * Finds a subject by name.
     *
     * @param name the name to search for
     * @return an Optional containing the subject if found
     */
    @Transactional(readOnly = true)
    public Optional<Subject> findByName(String name) {
        return subjectRepository.findByName(name);
    }

    /**
     * Finds all subjects.
     *
     * @return a list of all subjects
     */
    @Transactional(readOnly = true)
    public List<Subject> findAll() {
        return subjectRepository.findAll();
    }

    /**
     * Finds all subjects by category.
     *
     * @param category the category to search for
     * @return a list of subjects matching the category
     */
    @Transactional(readOnly = true)
    public List<Subject> findByCategory(String category) {
        return subjectRepository.findByCategory(category);
    }

    /**
     * Finds all subjects that have the specified subject as a prerequisite.
     *
     * @param prerequisiteId the ID of the prerequisite subject
     * @return a list of subjects that require the specified prerequisite
     */
    @Transactional(readOnly = true)
    public List<Subject> findByPrerequisiteId(Long prerequisiteId) {
        return subjectRepository.findByPrerequisiteId(prerequisiteId);
    }

    /**
     * Adds a prerequisite relationship between two subjects.
     *
     * @param subjectId the ID of the subject
     * @param prerequisiteId the ID of the prerequisite subject
     * @throws IllegalArgumentException if either subject not found or if creating circular dependency
     */
    public void addPrerequisite(Long subjectId, Long prerequisiteId) {
        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new IllegalArgumentException(ErrorMessages.SUBJECT_NOT_FOUND));
        Subject prerequisite = subjectRepository.findById(prerequisiteId)
                .orElseThrow(() -> new IllegalArgumentException(ErrorMessages.PREREQUISITE_SUBJECT_NOT_FOUND));

        if (subjectId.equals(prerequisiteId)) {
            throw new IllegalArgumentException(ErrorMessages.SUBJECT_CANNOT_BE_ITS_OWN_PREREQUISITE);
        }

        if (subject.getPrerequisites().contains(prerequisite)) {
            throw new IllegalArgumentException(ErrorMessages.PREREQUISITE_ALREADY_EXISTS);
        }

        subject.getPrerequisites().add(prerequisite);
        subjectRepository.save(subject);
    }

    /**
     * Removes a prerequisite relationship between two subjects.
     *
     * @param subjectId the ID of the subject
     * @param prerequisiteId the ID of the prerequisite subject to remove
     * @throws IllegalArgumentException if either subject not found
     */
    public void removePrerequisite(Long subjectId, Long prerequisiteId) {
        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new IllegalArgumentException(ErrorMessages.SUBJECT_NOT_FOUND));
        Subject prerequisite = subjectRepository.findById(prerequisiteId)
                .orElseThrow(() -> new IllegalArgumentException(ErrorMessages.PREREQUISITE_SUBJECT_NOT_FOUND));

        subject.getPrerequisites().remove(prerequisite);
        subjectRepository.save(subject);
    }

    /**
     * Updates an existing subject.
     *
     * @param subject the subject to update
     * @return the updated subject
     * @throws IllegalArgumentException if subject not found
     */
    public Subject updateSubject(Subject subject) {
        if (!subjectRepository.existsById(subject.getId())) {
            throw new IllegalArgumentException(ErrorMessages.SUBJECT_NOT_FOUND);
        }
        return subjectRepository.save(subject);
    }

    /**
     * Deletes a subject by ID.
     *
     * @param id the subject ID
     * @throws IllegalArgumentException if subject not found
     */
    public void deleteSubject(Long id) {
        if (!subjectRepository.existsById(id)) {
            throw new IllegalArgumentException(ErrorMessages.SUBJECT_NOT_FOUND);
        }
        subjectRepository.deleteById(id);
    }
}
