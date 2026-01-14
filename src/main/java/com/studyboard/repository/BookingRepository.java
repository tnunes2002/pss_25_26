package com.studyboard.repository;

import com.studyboard.entity.Booking;
import com.studyboard.entity.Booking.BookingStatus;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository interface for Booking entity.
 * Provides database operations for managing bookings between students and listings.
 */
@Repository
public interface BookingRepository extends BaseRepository<Booking, Long> {

    /**
     * Finds all bookings made by a specific student.
     *
     * @param studentId the ID of the student
     * @return a list of bookings made by the student
     */
    List<Booking> findByStudentId(Long studentId);

    /**
     * Finds all bookings for a specific listing.
     *
     * @param listingId the ID of the listing
     * @return a list of bookings for the listing
     */
    List<Booking> findByListingId(Long listingId);

    /**
     * Finds all bookings with a specific status.
     *
     * @param status the booking status to search for
     * @return a list of bookings with the specified status
     */
    List<Booking> findByStatus(BookingStatus status);

    /**
     * Finds all bookings by a specific student with a specific status.
     *
     * @param studentId the ID of the student
     * @param status the booking status
     * @return a list of bookings matching the criteria
     */
    @Query("SELECT b FROM Booking b WHERE b.student.id = :studentId AND b.status = :status")
    List<Booking> findByStudentIdAndStatus(@Param("studentId") Long studentId, @Param("status") BookingStatus status);

    /**
     * Finds all bookings for listings owned by a specific tutor.
     *
     * @param tutorId the ID of the tutor
     * @return a list of bookings for the tutor's listings
     */
    @Query("SELECT b FROM Booking b WHERE b.listing.tutor.id = :tutorId")
    List<Booking> findByTutorId(@Param("tutorId") Long tutorId);

    /**
     * Finds all bookings scheduled within a specific date range.
     *
     * @param startDate the start of the date range
     * @param endDate the end of the date range
     * @return a list of bookings scheduled in the specified range
     */
    @Query("SELECT b FROM Booking b WHERE b.scheduledDate BETWEEN :startDate AND :endDate")
    List<Booking> findByScheduledDateBetween(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);
}
