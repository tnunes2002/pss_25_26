package com.studyboard.repository;

import com.studyboard.entity.Listing;
import com.studyboard.entity.Listing.ListingStatus;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

/**
 * Repository interface for Listing entity.
 * Provides database operations for managing tutoring listings.
 */
@Repository
public interface ListingRepository extends BaseRepository<Listing, Long> {

    /**
     * Finds all listings with a specific status.
     *
     * @param status the listing status to search for
     * @return a list of listings with the specified status
     */
    List<Listing> findByStatus(ListingStatus status);

    /**
     * Finds all listings created by a specific tutor.
     *
     * @param tutorId the ID of the tutor
     * @return a list of listings created by the tutor
     */
    List<Listing> findByTutorId(Long tutorId);

    /**
     * Finds all listings with a price less than or equal to the specified amount.
     *
     * @param maxPrice the maximum price
     * @return a list of listings matching the price criteria
     */
    List<Listing> findByPriceLessThanEqual(BigDecimal maxPrice);

    /**
     * Finds all listings for a specific subject.
     *
     * @param subjectId the ID of the subject
     * @return a list of listings that include the specified subject
     */
    @Query("SELECT l FROM Listing l JOIN l.subjects s WHERE s.id = :subjectId")
    List<Listing> findBySubjectId(@Param("subjectId") Long subjectId);

    /**
     * Finds all listings for a specific subject with a specific status.
     *
     * @param subjectId the ID of the subject
     * @param status the listing status
     * @return a list of listings matching the criteria
     */
    @Query("SELECT l FROM Listing l JOIN l.subjects s WHERE s.id = :subjectId AND l.status = :status")
    List<Listing> findBySubjectIdAndStatus(@Param("subjectId") Long subjectId, @Param("status") ListingStatus status);

    /**
     * Finds all listings that teach a specific subject by name.
     *
     * @param subjectName the name of the subject
     * @return a list of listings for the specified subject
     */
    @Query("SELECT l FROM Listing l JOIN l.subjects s WHERE s.name = :subjectName")
    List<Listing> findBySubjectName(@Param("subjectName") String subjectName);
}
