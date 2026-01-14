package com.studyboard.service;

import com.studyboard.entity.Student;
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
 * Test class for StudentService.
 * Tests CRUD operations and business logic for student management.
 */
@SpringBootTest
@Transactional
public class StudentServiceTest {

    @Autowired
    private StudyBoardFacade facade;

    private Student testStudent;

    @BeforeEach
    public void setUp() {
        // Usa il facade per preparare lo stato
        // Se disponibile, puoi aggiungere un metodo facade.deleteAllStudents();

        testStudent = facade.generateTestStudent();
    }

    @Test
    public void testCreateStudent() {
        Student created = facade.createStudent(testStudent);

        assertNotNull(created);
        assertNotNull(created.getId());
        assertEquals("testuser", created.getUsername());
        assertEquals("test@example.com", created.getEmail());
        assertEquals(new BigDecimal("500.00"), created.getBudget());
    }

    @Test
    public void testCreateStudentWithDuplicateUsername() {
        facade.createStudent(testStudent);

        Student duplicate = facade.generateStudent("testuser", "different@example.com", "password123", new BigDecimal("300.00"));

        assertThrows(IllegalArgumentException.class, () -> {
            facade.createStudent(duplicate);
        });
    }

    @Test
    public void testCreateStudentWithDuplicateEmail() {
        facade.createStudent(testStudent);

        Student duplicate = facade.generateStudent("differentuser", "test@example.com", "password123", new BigDecimal("300.00"));

        assertThrows(IllegalArgumentException.class, () -> {
            facade.createStudent(duplicate);
        });
    }

    @Test
    public void testFindById() {
        Student created = facade.createStudent(testStudent);

        Optional<Student> found = facade.findStudentById(created.getId());

        assertTrue(found.isPresent());
        assertEquals(created.getId(), found.get().getId());
        assertEquals("testuser", found.get().getUsername());
    }

    @Test
    public void testFindByUsername() {
        facade.createStudent(testStudent);

        Optional<Student> found = facade.findStudentByUsername("testuser");

        assertTrue(found.isPresent());
        assertEquals("testuser", found.get().getUsername());
    }

    @Test
    public void testFindByEmail() {
        facade.createStudent(testStudent);

        Optional<Student> found = facade.findStudentByEmail("test@example.com");

        assertTrue(found.isPresent());
        assertEquals("test@example.com", found.get().getEmail());
    }

    @Test
    public void testFindAll() {
        facade.createStudent(testStudent);

        Student student2 = facade.generateStudent("testuser2", "test2@example.com", "password123", new BigDecimal("700.00"));
        facade.createStudent(student2);

        List<Student> students = facade.findAllStudents();

        assertEquals(2, students.size());
    }

    @Test
    public void testFindByMinimumBudget() {
        facade.createStudent(testStudent);

        Student student2 = facade.generateStudent("richuser", "rich@example.com", "password123", new BigDecimal("1000.00"));
        facade.createStudent(student2);

        List<Student> students = facade.findStudentsByMinimumBudget(new BigDecimal("600.00"));

        assertEquals(1, students.size());
        assertEquals("richuser", students.get(0).getUsername());
    }

    @Test
    public void testUpdateStudent() {
        Student created = facade.createStudent(testStudent);

        created.setBudget(new BigDecimal("800.00"));
        Student updated = facade.updateStudent(created);

        assertEquals(new BigDecimal("800.00"), updated.getBudget());
    }

    @Test
    public void testUpdateNonExistentStudent() {
        Student nonExistent = facade.generateStudent("nonexistent", "nonexistent@example.com", "password", new BigDecimal("0.00"));
        nonExistent.setId(999L);

        assertThrows(IllegalArgumentException.class, () -> {
            facade.updateStudent(nonExistent);
        });
    }

    @Test
    public void testDeleteStudent() {
        Student created = facade.createStudent(testStudent);
        Long id = created.getId();

        facade.deleteStudent(id);

        Optional<Student> found = facade.findStudentById(id);
        assertFalse(found.isPresent());
    }

    @Test
    public void testDeleteNonExistentStudent() {
        assertThrows(IllegalArgumentException.class, () -> {
            facade.deleteStudent(999L);
        });
    }
}
