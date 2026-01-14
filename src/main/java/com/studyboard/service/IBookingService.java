package com.studyboard.service;

import com.studyboard.entity.Booking;
import java.util.List;
import java.util.Optional;

/**
 * Service interface for Booking entity operations.
 * Defines the contract for booking business logic.
 */
public interface IBookingService {
    /**
     * Creates a new booking.
     * @param booking the booking to create
     * @return the created booking
     * @throws IllegalArgumentException if validation fails
     */
    Booking createBooking(Booking booking);

    /**
     * Finds a booking by ID.
     * @param id the booking ID
     * @return an Optional containing the booking if found
     */
    Optional<Booking> findById(Long id);

    /**
     * Finds all bookings.
     * @return a list of all bookings
     */
    List<Booking> findAll();

    /**
     * Finds all bookings by student ID.
     * @param studentId the student ID
     * @return a list of bookings for the specified student
     */
    List<Booking> findByStudentId(Long studentId);

    /**
     * Finds all bookings by tutor ID.
     * @param tutorId the tutor ID
     * @return a list of bookings for the specified tutor
     */
    List<Booking> findByTutorId(Long tutorId);

    /**
     * Updates an existing booking.
     * @param booking the booking to update
     * @return the updated booking
     * @throws IllegalArgumentException if booking not found
     */
    Booking updateBooking(Booking booking);

    /**
     * Deletes a booking by ID.
     * @param id the booking ID
     * @throws IllegalArgumentException if booking not found
     */
    void deleteBooking(Long id);
}
