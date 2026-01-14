package com.studyboard.facade;

import com.studyboard.entity.*;
import com.studyboard.service.IBookingService;
import com.studyboard.service.IListingService;
import com.studyboard.service.IStudentService;
import com.studyboard.service.ISubjectService;
import com.studyboard.service.ITutorService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Facade class for StudyBoard application.
 * Provides high-level operations coordinating multiple services.
 */
@Component
@Transactional
public class StudyBoardFacade {
    @Autowired
    private final IStudentService studentService;
    @Autowired
    private final ITutorService tutorService;
    @Autowired
    private final ISubjectService subjectService;
    @Autowired
    private final IBookingService bookingService;
    @Autowired
    private final IListingService listingService;

    public StudyBoardFacade(IStudentService studentService,
                           ITutorService tutorService,
                           ISubjectService subjectService,
                           IBookingService bookingService,
                           IListingService listingService) {
        this.studentService = studentService;
        this.tutorService = tutorService;
        this.subjectService = subjectService;
        this.bookingService = bookingService;
        this.listingService = listingService;
    }

    /**
     * Registers a new student in the system.
     *
     * @param username the username
     * @param email the email
     * @param password the password
     * @param budget the student budget
     * @return the created student
     */
    public Student registerStudent(String username, String email, String password, BigDecimal budget) {
        Student student = new Student();
        student.setUsername(username);
        student.setEmail(email);
        student.setPassword(password);
        student.setBudget(budget);
        return studentService.createStudent(student);
    }

    /**
     * Creates a default test student (test setup helper, not persisted).
     *
     * @return a non-persisted student instance
     */
    public Student generateTestStudent() {
        Student student = new Student();
        student.setUsername("testuser");
        student.setEmail("test@example.com");
        student.setPassword("password123");
        student.setBudget(new BigDecimal("500.00"));
        return student;
    }

    /**
     * Generates a student with the given attributes (not persisted).
     *
     * @param username the username
     * @param email    the email
     * @param password the password
     * @param budget   the student budget
     * @return a non-persisted student instance
     */
    public Student generateStudent(String username, String email, String password, BigDecimal budget) {
        Student student = new Student();
        student.setUsername(username);
        student.setEmail(email);
        student.setPassword(password);
        student.setBudget(budget);
        return student;
    }

    /**
     * Creates a new student via the student service.
     *
     * @param student the student to create
     * @return the created student
     */
    public Student createStudent(Student student) {
        return studentService.createStudent(student);
    }

    /**
     * Finds a student by ID via the student service.
     *
     * @param id the student ID
     * @return an Optional containing the student if found
     */
    public Optional<Student> findStudentById(Long id) {
        return studentService.findById(id);
    }

    /**
     * Finds a student by username via the student service.
     *
     * @param username the username
     * @return an Optional containing the student if found
     */
    public Optional<Student> findStudentByUsername(String username) {
        return studentService.findByUsername(username);
    }

    /**
     * Finds a student by email via the student service.
     *
     * @param email the email
     * @return an Optional containing the student if found
     */
    public Optional<Student> findStudentByEmail(String email) {
        return studentService.findByEmail(email);
    }

    /**
     * Finds all students via the student service.
     *
     * @return list of all students
     */
    public List<Student> findAllStudents() {
        return studentService.findAll();
    }

    /**
     * Finds students with budget greater than or equal to the given minimum.
     *
     * @param minBudget minimum budget
     * @return list of matching students
     */
    public List<Student> findStudentsByMinimumBudget(BigDecimal minBudget) {
        return studentService.findByMinimumBudget(minBudget);
    }

    /**
     * Updates an existing student via the student service.
     *
     * @param student the student to update
     * @return the updated student
     */
    public Student updateStudent(Student student) {
        return studentService.updateStudent(student);
    }

    /**
     * Deletes a student by ID via the student service.
     *
     * @param id the student ID
     */
    public void deleteStudent(Long id) {
        studentService.deleteStudent(id);
    }

    /**
     * Deletes all tutors (test setup helper).
     */
    public void deleteAllTutorRepository() {
        tutorService.deleteAll();
    }

    /**
     * Creates a default test tutor (test setup helper, not persisted).
     *
     * @return a non-persisted tutor instance
     */
    public Tutor generateTestTutor() {
        Tutor testTutor = new Tutor();
        testTutor.setUsername("tutoruser");
        testTutor.setEmail("tutor@example.com");
        testTutor.setPassword("password123");
        testTutor.setQualifications("PhD in Mathematics");
        testTutor.setHourlyRate(new BigDecimal("50.00"));
        testTutor.setBio("Experienced math tutor");

        return testTutor;
    }

    /**
     * Creates a new tutor via the tutor service.
     *
     * @param tutor the tutor to create
     * @return the created tutor
     */
    public Tutor createTutor(Tutor tutor) {
        return tutorService.createTutor(tutor);
    }

    /**
     * Creates a new booking.
     * @param booking the booking to create
     * @return the created booking
     */
    public Booking createBooking(Booking booking) {
        return bookingService.createBooking(booking);
    }

    /**
     * Creates and persists a default test student via the student service.
     *
     * @return the persisted test student
     */
    public Student createTestStudent() {
        Student testStudent = new Student();
        testStudent.setUsername("studentuser");
        testStudent.setEmail("student@example.com");
        testStudent.setPassword("password123");
        testStudent = studentService.createStudent(testStudent);
        return testStudent;
    }   

    /**
     * Finds a booking by ID.
     * @param id the booking ID
     * @return an Optional containing the booking if found
     */
    public Optional<Booking> findBookingById(Long id) {
        return bookingService.findById(id);
    }

    /**
     * Finds all bookings.
     * @return a list of all bookings
     */
    public List<Booking> findAllBookings() {
        return bookingService.findAll();
    }

    /**
     * Finds all bookings by student ID.
     * @param studentId the student ID
     * @return a list of bookings for the specified student
     */
    public List<Booking> findBookingsByStudentId(Long studentId) {
        return bookingService.findByStudentId(studentId);
    }

    /**
     * Finds all bookings by tutor ID.
     * @param tutorId the tutor ID
     * @return a list of bookings for the specified tutor
     */
    public List<Booking> findBookingsByTutorId(Long tutorId) {
        return bookingService.findByTutorId(tutorId);
    }

    /**
     * Updates an existing booking.
     * @param booking the booking to update
     * @return the updated booking
     */
    public Booking updateBooking(Booking booking) {
        return bookingService.updateBooking(booking);
    }

    /**
     * Deletes a booking by ID.
     * @param id the booking ID
     */
    public void deleteBooking(Long id) {
        bookingService.deleteBooking(id);
    }

    /**
     * Generates a booking with the given attributes (not persisted).
     *
     * @param student       the student who made the booking
     * @param listing       the listing being booked
     * @param scheduledDate the scheduled date/time of the lesson
     * @param status        the initial booking status
     * @return a new Booking entity (not yet saved)
     */
    public Booking generateBooking(Student student, Listing listing,
                                   java.time.LocalDateTime scheduledDate,
                                   Booking.BookingStatus status) {
        Booking booking = new Booking();
        booking.setStudent(student);
        booking.setListing(listing);
        booking.setScheduledDate(scheduledDate);
        booking.setStatus(status);
        return booking;
    }

    /**
     * Registers a new tutor in the system.
     *
     * @param username the username
     * @param email the email
     * @param password the password
     * @param qualifications the tutor qualifications
     * @param hourlyRate the hourly rate
     * @param bio the tutor bio
     * @return the created tutor
     */
    public Tutor generateTutor(String username, String email, String password, String qualifications, BigDecimal hourlyRate, String bio) {
        Tutor tutor = new Tutor();
        tutor.setUsername(username);
        tutor.setEmail(email);
        tutor.setPassword(password);
        tutor.setQualifications(qualifications);
        tutor.setHourlyRate(hourlyRate);
        tutor.setBio(bio);
        return tutor;
    }

    /**
     * Creates a new subject in the system.
     *
     * @param name the subject name
     * @param category the subject category
     * @return the created subject
     */
    public Subject createSubject(String name, String category) {
        Subject subject = new Subject();
        subject.setName(name);
        subject.setCategory(category);
        return subjectService.createSubject(subject);
    }

    /**
     * Creates a new subject in the system from an existing entity.
     *
     * @param subject the subject to create
     * @return the created subject
     */
    public Subject createSubject(Subject subject) {
        return subjectService.createSubject(subject);
    }

    /**
     * Adds a prerequisite relationship between two subjects.
     *
     * @param subjectId the ID of the subject
     * @param prerequisiteId the ID of the prerequisite subject
     */
    public void addPrerequisiteToSubject(Long subjectId, Long prerequisiteId) {
        subjectService.addPrerequisite(subjectId, prerequisiteId);
    }

    /**
     * Generates a subject with the given attributes (not persisted).
     *
     * @param name     subject name
     * @param category subject category
     * @return a non-persisted subject instance
     */
    public Subject generateSubject(String name, String category) {
        Subject subject = new Subject();
        subject.setName(name);
        subject.setCategory(category);
        return subject;
    }

    /**
     * Finds a subject by ID via the subject service.
     *
     * @param id the subject ID
     * @return an Optional containing the subject if found
     */
    public Optional<Subject> findSubjectById(Long id) {
        return subjectService.findById(id);
    }

    /**
     * Finds a subject by name via the subject service.
     */
    public Optional<Subject> findSubjectByName(String name) {
        return subjectService.findByName(name);
    }

    /**
     * Finds all subjects via the subject service.
     */
    public List<Subject> findAllSubjects() {
        return subjectService.findAll();
    }

    /**
     * Finds subjects by category via the subject service.
     */
    public List<Subject> findSubjectsByCategory(String category) {
        return subjectService.findByCategory(category);
    }

    /**
     * Finds subjects that depend on the given prerequisite subject.
     */
    public List<Subject> findSubjectsByPrerequisiteId(Long prerequisiteId) {
        return subjectService.findByPrerequisiteId(prerequisiteId);
    }

    /**
     * Removes a prerequisite relationship between two subjects.
     */
    public void removePrerequisiteFromSubject(Long subjectId, Long prerequisiteId) {
        subjectService.removePrerequisite(subjectId, prerequisiteId);
    }

    /**
     * Updates an existing subject via the subject service.
     */
    public Subject updateSubject(Subject subject) {
        return subjectService.updateSubject(subject);
    }

    /**
     * Deletes a subject by ID via the subject service.
     */
    public void deleteSubject(Long id) {
        subjectService.deleteSubject(id);
    }

    /**
     * Finds a tutor by ID via the tutor service.
     */
    public Optional<Tutor> findById(Long id) {
        return tutorService.findById(id);
    }

    /**
     * Finds a tutor by username via the tutor service.
     */
    public Optional<Tutor> findByUsername(String username) {
        return tutorService.findByUsername(username);
    }

    /**
     * Finds a tutor by email via the tutor service.
     */
    public Optional<Tutor> findByEmail(String email) {
        return tutorService.findByEmail(email);
    }

    /**
     * Finds all tutors via the tutor service.
     */
    public List<Tutor> findAll() {
        return tutorService.findAll();
    }

    /**
     * Finds tutors with hourly rate less than or equal to the given maximum.
     */
    public List<Tutor> findByMaximumRate(BigDecimal maxRate) {
        return tutorService.findByMaximumRate(maxRate);
    }

    /**
     * Updates an existing tutor via the tutor service.
     */
    public Tutor updateTutor(Tutor tutor) {
        return tutorService.updateTutor(tutor);
    }

    /**
     * Deletes a tutor by ID via the tutor service.
     */
    public void deleteTutor(Long id) {
        tutorService.deleteTutor(id);
    }

    // LISTING FACADE METHODS

    /**
     * Generates a listing with the given attributes (not persisted).
     */
    public Listing generateListing(String title, String description, BigDecimal price, Tutor tutor, Listing.ListingStatus status) {
        Listing listing = new Listing();
        listing.setTitle(title);
        listing.setDescription(description);
        listing.setPrice(price);
        listing.setTutor(tutor);
        listing.setStatus(status);
        return listing;
    }

    /**
     * Creates a new listing via the listing service.
     */
    public Listing createListing(Listing listing) {
        return listingService.createListing(listing);
    }

    /**
     * Finds a listing by ID via the listing service.
     */
    public Optional<Listing> findListingById(Long id) {
        return listingService.findById(id);
    }

    /**
     * Finds all listings via the listing service.
     */
    public List<Listing> findAllListings() {
        return listingService.findAll();
    }

    /**
     * Finds listings by tutor ID via the listing service.
     */
    public List<Listing> findListingsByTutorId(Long tutorId) {
        return listingService.findByTutorId(tutorId);
    }

    /**
     * Finds listings by status via the listing service.
     */
    public List<Listing> findListingsByStatus(Listing.ListingStatus status) {
        return listingService.findByStatus(status);
    }

    /**
     * Finds listings with price less than or equal to the given maximum.
     */
    public List<Listing> findListingsByMaxPrice(BigDecimal maxPrice) {
        return listingService.findByMaxPrice(maxPrice);
    }

    /**
     * Finds listings that include the given subject.
     */
    public List<Listing> findListingsBySubjectId(Long subjectId) {
        return listingService.findBySubjectId(subjectId);
    }

    /**
     * Adds a subject to a listing via the listing service.
     */
    public void addSubjectToListing(Long listingId, Long subjectId) {
        listingService.addSubjectToListing(listingId, subjectId);
    }

    /**
     * Removes a subject from a listing via the listing service.
     */
    public void removeSubjectFromListing(Long listingId, Long subjectId) {
        listingService.removeSubjectFromListing(listingId, subjectId);
    }

    /**
     * Updates an existing listing via the listing service.
     */
    public Listing updateListing(Listing listing) {
        return listingService.updateListing(listing);
    }

    /**
     * Updates the status of a listing via the listing service.
     */
    public Listing updateListingStatus(Long listingId, Listing.ListingStatus status) {
        return listingService.updateListingStatus(listingId, status);
    }

    /**
     * Deletes a listing by ID via the listing service.
     */
    public void deleteListing(Long id) {
        listingService.deleteListing(id);
    }
}
