package com.studyboard.service;

import com.studyboard.entity.Listing;
import com.studyboard.entity.Listing.ListingStatus;
import com.studyboard.entity.Subject;
import com.studyboard.entity.Tutor;
import com.studyboard.facade.StudyBoardFacade;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for ListingService.
 * Tests CRUD operations and business logic for listing management including subject associations.
 */
@SpringBootTest
@Transactional
public class ListingServiceTest {

    @Autowired
    private StudyBoardFacade facade;

    private Tutor testTutor;
    private Listing testListing;
    private Subject testSubject;

    @BeforeEach
    public void setUp() {
        testTutor = facade.generateTutor("tutoruser", "tutor@example.com", "password123", "PhD in Mathematics", new BigDecimal("50.00"), "Experienced math tutor");
        testTutor = facade.createTutor(testTutor);

        testSubject = facade.createSubject("Mathematics", "Science");

        testListing = facade.generateListing("Math Tutoring", "Expert math tutoring", new BigDecimal("45.00"), testTutor, ListingStatus.ACTIVE);
    }

    @Test
    public void testCreateListing() {
        Listing created = facade.createListing(testListing);

        assertNotNull(created);
        assertNotNull(created.getId());
        assertEquals("Math Tutoring", created.getTitle());
        assertEquals(new BigDecimal("45.00"), created.getPrice());
        assertEquals(testTutor.getId(), created.getTutor().getId());
        assertNotNull(created.getCreatedDate());
    }

    @Test
    public void testCreateListingWithoutTutor() {
        testListing.setTutor(null);

        assertThrows(IllegalArgumentException.class, () -> {
            facade.createListing(testListing);
        });
    }

    @Test
    public void testFindById() {
        Listing created = facade.createListing(testListing);

        Optional<Listing> found = facade.findListingById(created.getId());

        assertTrue(found.isPresent());
        assertEquals(created.getId(), found.get().getId());
        assertEquals("Math Tutoring", found.get().getTitle());
    }

    @Test
    public void testFindAll() {
        facade.createListing(testListing);

        Listing listing2 = facade.generateListing("Physics Tutoring", "Expert physics tutoring", new BigDecimal("50.00"), testTutor, ListingStatus.ACTIVE);
        facade.createListing(listing2);

        List<Listing> listings = facade.findAllListings();

        assertEquals(2, listings.size());
    }

    @Test
    public void testFindByTutorId() {
        facade.createListing(testListing);

        Tutor tutor2 = facade.generateTutor("tutor2", "tutor2@example.com", "password123", null, new BigDecimal("60.00"), null);
        tutor2 = facade.createTutor(tutor2);

        Listing listing2 = facade.generateListing("Physics Tutoring", null, new BigDecimal("55.00"), tutor2, ListingStatus.ACTIVE);
        facade.createListing(listing2);

        List<Listing> tutorListings = facade.findListingsByTutorId(testTutor.getId());

        assertEquals(1, tutorListings.size());
        assertEquals("Math Tutoring", tutorListings.get(0).getTitle());
    }

    @Test
    public void testFindByStatus() {
        facade.createListing(testListing);

        Listing listing2 = facade.generateListing("Inactive Listing", null, new BigDecimal("40.00"), testTutor, ListingStatus.INACTIVE);
        facade.createListing(listing2);

        List<Listing> activeListings = facade.findListingsByStatus(ListingStatus.ACTIVE);
        List<Listing> inactiveListings = facade.findListingsByStatus(ListingStatus.INACTIVE);

        assertEquals(1, activeListings.size());
        assertEquals(1, inactiveListings.size());
        assertEquals("Math Tutoring", activeListings.get(0).getTitle());
    }

    @Test
    public void testFindByMaxPrice() {
        facade.createListing(testListing);

        Listing expensiveListing = facade.generateListing("Premium Tutoring", null, new BigDecimal("100.00"), testTutor, ListingStatus.ACTIVE);
        facade.createListing(expensiveListing);

        List<Listing> affordableListings = facade.findListingsByMaxPrice(new BigDecimal("50.00"));

        assertEquals(1, affordableListings.size());
        assertEquals("Math Tutoring", affordableListings.get(0).getTitle());
    }

    @Test
    public void testAddSubjectToListing() {
        Listing created = facade.createListing(testListing);

        facade.addSubjectToListing(created.getId(), testSubject.getId());

        Optional<Listing> found = facade.findListingById(created.getId());
        assertTrue(found.isPresent());
        assertEquals(1, found.get().getSubjects().size());
        assertTrue(found.get().getSubjects().contains(testSubject));
    }

    @Test
    public void testAddDuplicateSubjectToListing() {
        Listing created = facade.createListing(testListing);

        facade.addSubjectToListing(created.getId(), testSubject.getId());

        assertThrows(IllegalArgumentException.class, () -> {
            facade.addSubjectToListing(created.getId(), testSubject.getId());
        });
    }

    @Test
    public void testAddSubjectToNonExistentListing() {
        assertThrows(IllegalArgumentException.class, () -> {
            facade.addSubjectToListing(999L, testSubject.getId());
        });
    }

    @Test
    public void testAddNonExistentSubjectToListing() {
        Listing created = facade.createListing(testListing);

        assertThrows(IllegalArgumentException.class, () -> {
            facade.addSubjectToListing(created.getId(), 999L);
        });
    }

    @Test
    public void testRemoveSubjectFromListing() {
        Listing created = facade.createListing(testListing);
        facade.addSubjectToListing(created.getId(), testSubject.getId());

        facade.removeSubjectFromListing(created.getId(), testSubject.getId());

        Optional<Listing> found = facade.findListingById(created.getId());
        assertTrue(found.isPresent());
        assertEquals(0, found.get().getSubjects().size());
    }

    @Test
    public void testFindBySubjectId() {
        Listing created1 = facade.createListing(testListing);
        facade.addSubjectToListing(created1.getId(), testSubject.getId());

        Listing listing2 = facade.generateListing("Advanced Math", null, new BigDecimal("60.00"), testTutor, ListingStatus.ACTIVE);
        Listing created2 = facade.createListing(listing2);
        facade.addSubjectToListing(created2.getId(), testSubject.getId());

        Subject physics = facade.createSubject("Physics", "Science");

        Listing listing3 = facade.generateListing("Physics Tutoring", null, new BigDecimal("50.00"), testTutor, ListingStatus.ACTIVE);
        Listing created3 = facade.createListing(listing3);
        facade.addSubjectToListing(created3.getId(), physics.getId());

        List<Listing> mathListings = facade.findListingsBySubjectId(testSubject.getId());

        assertEquals(2, mathListings.size());
    }

    @Test
    public void testUpdateListing() {
        Listing created = facade.createListing(testListing);

        created.setPrice(new BigDecimal("55.00"));
        Listing updated = facade.updateListing(created);

        assertEquals(new BigDecimal("55.00"), updated.getPrice());
    }

    @Test
    public void testUpdateNonExistentListing() {
        Listing nonExistent = facade.generateListing("Nonexistent", null, new BigDecimal("50.00"), testTutor, ListingStatus.ACTIVE);
        nonExistent.setId(999L);

        assertThrows(IllegalArgumentException.class, () -> {
            facade.updateListing(nonExistent);
        });
    }

    @Test
    public void testUpdateListingStatus() {
        Listing created = facade.createListing(testListing);

        Listing updated = facade.updateListingStatus(created.getId(), ListingStatus.CLOSED);

        assertEquals(ListingStatus.CLOSED, updated.getStatus());
    }

    @Test
    public void testUpdateStatusOfNonExistentListing() {
        assertThrows(IllegalArgumentException.class, () -> {
            facade.updateListingStatus(999L, ListingStatus.CLOSED);
        });
    }

    @Test
    public void testDeleteListing() {
        Listing created = facade.createListing(testListing);
        Long id = created.getId();

        facade.deleteListing(id);

        Optional<Listing> found = facade.findListingById(id);
        assertFalse(found.isPresent());
    }

    @Test
    public void testDeleteNonExistentListing() {
        assertThrows(IllegalArgumentException.class, () -> {
            facade.deleteListing(999L);
        });
    }
}
