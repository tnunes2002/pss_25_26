package com.studyboard.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

/**
 * Base repository interface that extends JpaRepository.
 * Provides common CRUD operations for all entity repositories.
 *
 * @param <T> the entity type
 * @param <ID> the entity identifier type
 */
@NoRepositoryBean
public interface BaseRepository<T, ID> extends JpaRepository<T, ID> {
}
