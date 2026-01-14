package com.studyboard.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entity that represents a booking of a tutoring session
 * between a {@link Student} and a {@link Listing}.
 */
@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "booking_date", nullable = false)
    private LocalDateTime bookingDate;

    @NotNull(message = "Scheduled date is required")
    @Column(name = "scheduled_date", nullable = false)
    private LocalDateTime scheduledDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookingStatus status = BookingStatus.PENDING;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "listing_id", nullable = false)
    private Listing listing;

    /**
     * Default constructor required by JPA.
     */
    public Booking() {
    }

    /**
     * Returns the unique identifier of the booking.
     *
     * @return booking id
     */
    public Long getId() {
        return id;
    }

    /**
     * Sets the unique identifier of the booking.
     *
     * @param id booking id
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Returns the creation date of the booking.
     *
     * @return creation date/time of the booking
     */
    public LocalDateTime getBookingDate() {
        return bookingDate;
    }

    /**
     * Sets the creation date of the booking.
     *
     * @param bookingDate creation date/time of the booking
     */
    public void setBookingDate(LocalDateTime bookingDate) {
        this.bookingDate = bookingDate;
    }

    /**
     * Returns the scheduled date of the tutoring session.
     *
     * @return scheduled date/time
     */
    public LocalDateTime getScheduledDate() {
        return scheduledDate;
    }

    /**
     * Sets the scheduled date of the tutoring session.
     *
     * @param scheduledDate scheduled date/time
     */
    public void setScheduledDate(LocalDateTime scheduledDate) {
        this.scheduledDate = scheduledDate;
    }

    /**
     * Returns the current status of the booking.
     *
     * @return booking status
     */
    public BookingStatus getStatus() {
        return status;
    }

    /**
     * Sets the current status of the booking.
     *
     * @param status booking status
     */
    public void setStatus(BookingStatus status) {
        this.status = status;
    }

    /**
     * Returns the student who made the booking.
     *
     * @return student
     */
    public Student getStudent() {
        return student;
    }

    /**
     * Sets the student who made the booking.
     *
     * @param student student
     */
    public void setStudent(Student student) {
        this.student = student;
    }

    /**
     * Returns the listing associated with this booking.
     *
     * @return listing
     */
    public Listing getListing() {
        return listing;
    }

    /**
     * Sets the listing associated with this booking.
     *
     * @param listing listing
     */
    public void setListing(Listing listing) {
        this.listing = listing;
    }

    /**
     * Lifecycle callback that sets the booking date when the
     * entity is first persisted.
     */
    @PrePersist
    protected void onCreate() {
        bookingDate = LocalDateTime.now();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Booking booking = (Booking) o;
        return Objects.equals(id, booking.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    /**
     * Possible statuses for a booking lifecycle.
     */
    public enum BookingStatus {
        /** Booking has been created but not yet confirmed. */
        PENDING,
        /** Booking has been confirmed. */
        CONFIRMED,
        /** The tutoring session has been completed. */
        COMPLETED,
        /** Booking has been cancelled. */
        CANCELLED
    }
}
