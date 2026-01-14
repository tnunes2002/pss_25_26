package com.studyboard.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Entity that represents a tutoring listing created by a {@link Tutor}
 * and associated with one or more {@link Subject} instances.
 */
@Entity
@Table(name = "listings")
public class Listing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title is required")
    @Column(nullable = false)
    private String title;

    @Column(length = 2000)
    private String description;

    @NotNull(message = "Price is required")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(name = "created_date", nullable = false)
    private LocalDateTime createdDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ListingStatus status = ListingStatus.ACTIVE;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tutor_id", nullable = false)
    private Tutor tutor;

    @ManyToMany
    @JoinTable(
        name = "listing_subjects",
        joinColumns = @JoinColumn(name = "listing_id"),
        inverseJoinColumns = @JoinColumn(name = "subject_id")
    )
    private List<Subject> subjects = new ArrayList<>();

    @OneToMany(mappedBy = "listing", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Booking> bookings = new ArrayList<>();

    /**
     * Default constructor required by JPA.
     */
    public Listing() {
    }

    /**
     * Returns the unique identifier of the listing.
     *
     * @return listing id
     */
    public Long getId() {
        return id;
    }

    /**
     * Sets the unique identifier of the listing.
     *
     * @param id listing id
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Returns the title of the listing.
     *
     * @return listing title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the title of the listing.
     *
     * @param title listing title
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Returns the description of the listing.
     *
     * @return description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the description of the listing.
     *
     * @param description description
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Returns the price of the tutoring session.
     *
     * @return price
     */
    public BigDecimal getPrice() {
        return price;
    }

    /**
     * Sets the price of the tutoring session.
     *
     * @param price price
     */
    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    /**
     * Returns the creation date of the listing.
     *
     * @return creation date/time
     */
    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    /**
     * Sets the creation date of the listing.
     *
     * @param createdDate creation date/time
     */
    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    /**
     * Returns the current status of the listing.
     *
     * @return listing status
     */
    public ListingStatus getStatus() {
        return status;
    }

    /**
     * Sets the current status of the listing.
     *
     * @param status listing status
     */
    public void setStatus(ListingStatus status) {
        this.status = status;
    }

    /**
     * Returns the tutor that owns this listing.
     *
     * @return tutor
     */
    public Tutor getTutor() {
        return tutor;
    }

    /**
     * Sets the tutor that owns this listing.
     *
     * @param tutor tutor
     */
    public void setTutor(Tutor tutor) {
        this.tutor = tutor;
    }

    /**
     * Returns the subjects associated with this listing.
     *
     * @return list of subjects
     */
    public List<Subject> getSubjects() {
        return subjects;
    }

    /**
     * Sets the subjects associated with this listing.
     *
     * @param subjects list of subjects
     */
    public void setSubjects(List<Subject> subjects) {
        this.subjects = subjects;
    }

    /**
     * Returns the bookings created for this listing.
     *
     * @return list of bookings
     */
    public List<Booking> getBookings() {
        return bookings;
    }

    /**
     * Sets the bookings created for this listing.
     *
     * @param bookings list of bookings
     */
    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }

    /**
     * Lifecycle callback that sets the creation date when the
     * entity is first persisted.
     */
    @PrePersist
    protected void onCreate() {
        createdDate = LocalDateTime.now();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Listing listing = (Listing) o;
        return Objects.equals(id, listing.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    /**
     * Possible statuses for a listing lifecycle.
     */
    public enum ListingStatus {
        /** Listing is active and visible. */
        ACTIVE,
        /** Listing is temporarily inactive. */
        INACTIVE,
        /** Listing is closed and no longer bookable. */
        CLOSED
    }
}
