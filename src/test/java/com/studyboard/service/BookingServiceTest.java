package com.studyboard.service;

import com.studyboard.entity.Booking;
import com.studyboard.entity.Booking.BookingStatus;
import com.studyboard.entity.Listing;
import com.studyboard.entity.Student;
import com.studyboard.entity.Tutor;
import com.studyboard.entity.Listing.ListingStatus;
import com.studyboard.facade.StudyBoardFacade;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for BookingService.
 * Tests CRUD operations and business logic for booking management.
 */
@SpringBootTest
@Transactional
public class BookingServiceTest {

    @Autowired
    private StudyBoardFacade facade;

    private Student testStudent;
    private Tutor testTutor;
    private Listing testListing;

    @BeforeEach
    public void setUp() {
        // Create a default student
        testStudent = facade.createTestStudent();

        // Create a tutor and listing for bookings
        testTutor = facade.generateTutor("tutoruser", "tutor@example.com", "password123",
                "PhD in Mathematics", new BigDecimal("50.00"), "Experienced math tutor");
        testTutor = facade.createTutor(testTutor);

        testListing = facade.generateListing("Math Tutoring", "Expert math tutoring",
                new BigDecimal("45.00"), testTutor, ListingStatus.ACTIVE);
        testListing = facade.createListing(testListing);
    }

    @Test
    public void testCreateBooking() {
        Booking booking = facade.generateBooking(testStudent, testListing,
                LocalDateTime.now().plusDays(1), BookingStatus.PENDING);

        Booking created = facade.createBooking(booking);

        assertNotNull(created);
        assertNotNull(created.getId());
        assertNotNull(created.getBookingDate());
        assertEquals(BookingStatus.PENDING, created.getStatus());
        assertEquals(testStudent.getId(), created.getStudent().getId());
        assertEquals(testListing.getId(), created.getListing().getId());
    }

    @Test
    public void testFindById() {
        Booking booking = facade.generateBooking(testStudent, testListing,
                LocalDateTime.now().plusDays(1), BookingStatus.CONFIRMED);
        Booking created = facade.createBooking(booking);

        Optional<Booking> found = facade.findBookingById(created.getId());

        assertTrue(found.isPresent());
        assertEquals(created.getId(), found.get().getId());
        assertEquals(BookingStatus.CONFIRMED, found.get().getStatus());
    }

    @Test
    public void testFindAll() {
        Booking booking1 = facade.generateBooking(testStudent, testListing,
                LocalDateTime.now().plusDays(1), BookingStatus.PENDING);
        facade.createBooking(booking1);

        Booking booking2 = facade.generateBooking(testStudent, testListing,
                LocalDateTime.now().plusDays(2), BookingStatus.CONFIRMED);
        facade.createBooking(booking2);

        List<Booking> bookings = facade.findAllBookings();

        assertTrue(bookings.size() >= 2);
    }

    @Test
    public void testFindByStudentId() {
        Booking booking1 = facade.generateBooking(testStudent, testListing,
                LocalDateTime.now().plusDays(1), BookingStatus.PENDING);
        facade.createBooking(booking1);

        Student otherStudent = facade.generateStudent("other", "other@example.com",
                "password123", new BigDecimal("300.00"));
        otherStudent = facade.createStudent(otherStudent);

        Booking booking2 = facade.generateBooking(otherStudent, testListing,
                LocalDateTime.now().plusDays(2), BookingStatus.CONFIRMED);
        facade.createBooking(booking2);

        List<Booking> studentBookings = facade.findBookingsByStudentId(testStudent.getId());

        assertEquals(1, studentBookings.size());
        assertEquals(testStudent.getId(), studentBookings.get(0).getStudent().getId());
    }

    @Test
    public void testFindByTutorId() {
        Booking booking1 = facade.generateBooking(testStudent, testListing,
                LocalDateTime.now().plusDays(1), BookingStatus.PENDING);
        facade.createBooking(booking1);

        Tutor otherTutor = facade.generateTutor("tutor2", "tutor2@example.com", "password123",
                null, new BigDecimal("60.00"), null);
        otherTutor = facade.createTutor(otherTutor);

        Listing otherListing = facade.generateListing("Physics Tutoring", null,
                new BigDecimal("55.00"), otherTutor, ListingStatus.ACTIVE);
        otherListing = facade.createListing(otherListing);

        Booking booking2 = facade.generateBooking(testStudent, otherListing,
                LocalDateTime.now().plusDays(2), BookingStatus.CONFIRMED);
        facade.createBooking(booking2);

        List<Booking> tutorBookings = facade.findBookingsByTutorId(testTutor.getId());

        assertEquals(1, tutorBookings.size());
        assertEquals(testListing.getId(), tutorBookings.get(0).getListing().getId());
    }

    @Test
    public void testUpdateBooking() {
        Booking booking = facade.generateBooking(testStudent, testListing,
                LocalDateTime.now().plusDays(1), BookingStatus.PENDING);
        Booking created = facade.createBooking(booking);

        created.setStatus(BookingStatus.CANCELLED);
        Booking updated = facade.updateBooking(created);

        assertEquals(BookingStatus.CANCELLED, updated.getStatus());
    }

    @Test
    public void testUpdateNonExistentBooking() {
        Booking nonExistent = facade.generateBooking(testStudent, testListing,
                LocalDateTime.now().plusDays(1), BookingStatus.PENDING);
        nonExistent.setId(999L);

        assertThrows(IllegalArgumentException.class, () -> {
            facade.updateBooking(nonExistent);
        });
    }

    @Test
    public void testDeleteBooking() {
        Booking booking = facade.generateBooking(testStudent, testListing,
                LocalDateTime.now().plusDays(1), BookingStatus.PENDING);
        Booking created = facade.createBooking(booking);
        Long id = created.getId();

        facade.deleteBooking(id);

        Optional<Booking> found = facade.findBookingById(id);
        assertFalse(found.isPresent());
    }

    @Test
    public void testDeleteNonExistentBooking() {
        assertThrows(IllegalArgumentException.class, () -> {
            facade.deleteBooking(999L);
        });
    }
}
