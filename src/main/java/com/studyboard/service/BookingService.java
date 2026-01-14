package com.studyboard.service;

import com.studyboard.entity.Booking;
import com.studyboard.repository.BookingRepository;
import com.studyboard.utils.ErrorMessages;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Service class for Booking entity.
 * Handles business logic for booking operations.
 */
@Service
@Transactional
public class BookingService implements IBookingService {

    private final BookingRepository bookingRepository;
    /**
     * Creates a new BookingService with the given repository.
     *
     * @param bookingRepository repository used to access booking data
     */
    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    /**
     * Creates a new booking.
     * @param booking the booking to create
     * @return the created booking
     * @throws IllegalArgumentException if validation fails
     */
    public Booking createBooking(Booking booking) {
        // Add validation logic if needed
        return bookingRepository.save(booking);
    }

    /**
     * Finds a booking by ID.
     * @param id the booking ID
     * @return an Optional containing the booking if found
     */
    @Transactional(readOnly = true)
    public Optional<Booking> findById(Long id) {
        return bookingRepository.findById(id);
    }

    /**
     * Finds all bookings.
     * @return a list of all bookings
     */
    @Transactional(readOnly = true)
    public List<Booking> findAll() {
        return bookingRepository.findAll();
    }

    /**
     * Finds all bookings by student ID.
     * @param studentId the student ID
     * @return a list of bookings for the specified student
     */
    @Transactional(readOnly = true)
    public List<Booking> findByStudentId(Long studentId) {
        return bookingRepository.findByStudentId(studentId);
    }

    /**
     * Finds all bookings by tutor ID.
     * @param tutorId the tutor ID
     * @return a list of bookings for the specified tutor
     */
    @Transactional(readOnly = true)
    public List<Booking> findByTutorId(Long tutorId) {
        return bookingRepository.findByTutorId(tutorId);
    }

    /**
     * Updates an existing booking.
     * @param booking the booking to update
     * @return the updated booking
     * @throws IllegalArgumentException if booking not found
     */
    public Booking updateBooking(Booking booking) {
        if (!bookingRepository.existsById(booking.getId())) {
            throw new IllegalArgumentException(ErrorMessages.BOOKING_NOT_FOUND);
        }
        return bookingRepository.save(booking);
    }

    /**
     * Deletes a booking by ID.
     * @param id the booking ID
     * @throws IllegalArgumentException if booking not found
     */
    public void deleteBooking(Long id) {
        if (!bookingRepository.existsById(id)) {
            throw new IllegalArgumentException(ErrorMessages.BOOKING_NOT_FOUND);
        }
        bookingRepository.deleteById(id);
    }
}
