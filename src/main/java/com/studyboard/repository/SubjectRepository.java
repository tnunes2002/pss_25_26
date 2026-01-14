package com.studyboard.repository;

import com.studyboard.entity.Subject;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Subject entity.
 * Provides database operations for managing subjects and their prerequisites.
 */
@Repository
public interface SubjectRepository extends BaseRepository<Subject, Long> {

    /**
     * Finds a subject by its name.
     *
     * @param name the name of the subject
     * @return an Optional containing the subject if found
     */
    Optional<Subject> findByName(String name);

    /**
     * Finds all subjects in a specific category.
     *
     * @param category the category to search for
     * @return a list of subjects in the specified category
     */
    List<Subject> findByCategory(String category);

    /**
     * Finds all subjects that have a specific prerequisite.
     *
     * @param prerequisiteId the ID of the prerequisite subject
     * @return a list of subjects that require the specified prerequisite
     */
    @Query("SELECT s FROM Subject s JOIN s.prerequisites p WHERE p.id = :prerequisiteId")
    List<Subject> findByPrerequisiteId(@Param("prerequisiteId") Long prerequisiteId);
}
