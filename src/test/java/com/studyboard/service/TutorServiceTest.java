package com.studyboard.service;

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
 * Test class for TutorService.
 * Tests CRUD operations and business logic for tutor management.
 */
@SpringBootTest
@Transactional
public class TutorServiceTest {
    @Autowired
    private StudyBoardFacade facade;

    private Tutor testTutor;

    @BeforeEach
    public void setUp() {
        facade.deleteAllTutorRepository();
        testTutor = facade.generateTestTutor();
    }

    @Test
    public void testCreateTutor() {
        Tutor created = facade.createTutor(testTutor);

        assertNotNull(created);
        assertNotNull(created.getId());

        Long id = created.getId();
        Optional<Tutor> found = facade.findById(id);

        assertTrue(found.isPresent());
        assertEquals(id, found.get().getId());

        assertEquals("tutoruser", created.getUsername());
        assertEquals("tutor@example.com", created.getEmail());
        assertEquals(new BigDecimal("50.00"), created.getHourlyRate());
        assertEquals("PhD in Mathematics", created.getQualifications());
    }

    @Test
    public void testCreateTutorWithDuplicateUsername() {
        facade.createTutor(testTutor);

        Tutor duplicate = facade.generateTutor("tutoruser", "different@example.com", "password123", null, new BigDecimal("40.00"), null);

        assertThrows(IllegalArgumentException.class, () -> {
            facade.createTutor(duplicate);
        });
    }

    @Test
    public void testCreateTutorWithDuplicateEmail() {
        facade.createTutor(testTutor);

        Tutor duplicate = facade.generateTutor("differentuser", "tutor@example.com", "password123", null, new BigDecimal("40.00"), null);

        assertThrows(IllegalArgumentException.class, () -> {
            facade.createTutor(duplicate);
        });
    }

    @Test
    public void testFindById() {
        Tutor created = facade.createTutor(testTutor);

        Optional<Tutor> found = facade.findById(created.getId());

        assertTrue(found.isPresent());
        assertEquals(created.getId(), found.get().getId());
        assertEquals("tutoruser", found.get().getUsername());
    }

    @Test
    public void testFindByUsername() {
        facade.createTutor(testTutor);
        Optional<Tutor> found = facade.findByUsername("tutoruser");

        assertTrue(found.isPresent());
        assertEquals("tutoruser", found.get().getUsername());
    }

    @Test
    public void testFindByEmail() {
        facade.createTutor(testTutor);

        Optional<Tutor> found = facade.findByEmail("tutor@example.com");

        assertTrue(found.isPresent());
        assertEquals("tutor@example.com", found.get().getEmail());
    }

    @Test
    public void testFindAll() {
        facade.createTutor(testTutor);

        Tutor tutor2 = facade.generateTutor("tutor2", "tutor2@example.com", "password123", null, new BigDecimal("60.00"), null);
        facade.createTutor(tutor2);

        List<Tutor> tutors = facade.findAll();

        assertEquals(2, tutors.size());
    }

    @Test
    public void testFindByMaximumRate() {
        facade.createTutor(testTutor);

        Tutor expensiveTutor = facade.generateTutor("expensive", "expensive@example.com", "password123", null, new BigDecimal("100.00"), null);
        facade.createTutor(expensiveTutor);

        List<Tutor> tutors = facade.findByMaximumRate(new BigDecimal("60.00"));
        assertEquals(1, tutors.size());
        assertEquals("tutoruser", tutors.get(0).getUsername());
    }

    @Test
    public void testUpdateTutor() {
        Tutor created = facade.createTutor(testTutor);

        created.setHourlyRate(new BigDecimal("70.00"));
        Tutor updated = facade.updateTutor(created);

        assertEquals(new BigDecimal("70.00"), updated.getHourlyRate());
    }

    @Test
    public void testUpdateNonExistentTutor() {
        Tutor nonExistent = new Tutor();
        nonExistent.setId(999L);
        nonExistent.setUsername("nonexistent");
        nonExistent.setEmail("nonexistent@example.com");
        nonExistent.setPassword("password");

        assertThrows(IllegalArgumentException.class, () -> {
            facade.updateTutor(nonExistent);
        });
    }

    @Test
    public void testDeleteTutor() {
        Tutor created = facade.createTutor(testTutor);
        Long id = created.getId();

        facade.deleteTutor(id);

        Optional<Tutor> found = facade.findById(id);
        assertFalse(found.isPresent());
    }

    @Test
    public void testDeleteNonExistentTutor() {
        assertThrows(IllegalArgumentException.class, () -> {
            facade.deleteTutor(999L);
        });
    }
}
