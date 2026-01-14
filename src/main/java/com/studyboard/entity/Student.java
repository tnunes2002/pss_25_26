package com.studyboard.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Entity that represents a student user of the platform.
 * Extends {@link User} adding budget and booking information.
 */
@Entity
@Table(name = "students")
public class Student extends User {

    @ElementCollection
    @CollectionTable(name = "student_preferred_subjects", joinColumns = @JoinColumn(name = "student_id"))
    @Column(name = "subject")
    private List<String> preferredSubjects = new ArrayList<>();

    @Column(precision = 10, scale = 2)
    private BigDecimal budget;

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Booking> bookings = new ArrayList<>();

    /**
     * Default constructor required by JPA.
     */
    public Student() {
        super();
    }

    /**
     * Returns the list of preferred subjects for this student.
     *
     * @return preferred subjects
     */
    public List<String> getPreferredSubjects() {
        return preferredSubjects;
    }

    /**
     * Sets the list of preferred subjects for this student.
     *
     * @param preferredSubjects preferred subjects
     */
    public void setPreferredSubjects(List<String> preferredSubjects) {
        this.preferredSubjects = preferredSubjects;
    }

    /**
     * Returns the available budget for this student.
     *
     * @return budget
     */
    public BigDecimal getBudget() {
        return budget;
    }

    /**
     * Sets the available budget for this student.
     *
     * @param budget budget
     */
    public void setBudget(BigDecimal budget) {
        this.budget = budget;
    }

    /**
     * Returns the bookings made by this student.
     *
     * @return list of bookings
     */
    public List<Booking> getBookings() {
        return bookings;
    }

    /**
     * Sets the bookings made by this student.
     *
     * @param bookings list of bookings
     */
    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Student student = (Student) o;
        return Objects.equals(getId(), student.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), getId());
    }
}
