package com.studyboard.service;

import com.studyboard.entity.Subject;
import com.studyboard.facade.StudyBoardFacade;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for SubjectService.
 * Tests CRUD operations and business logic for subject management including prerequisite relationships.
 */
@SpringBootTest
@Transactional
public class SubjectServiceTest {

    @Autowired
    private StudyBoardFacade facade;

    private Subject testSubject;

    @BeforeEach
    public void setUp() {
        testSubject = facade.generateSubject("Mathematics", "Science");
    }

    @Test
    public void testCreateSubject() {
        Subject created = facade.createSubject(testSubject);

        assertNotNull(created);
        assertNotNull(created.getId());
        assertEquals("Mathematics", created.getName());
        assertEquals("Science", created.getCategory());
    }

    @Test
    public void testCreateSubjectWithDuplicateName() {
        facade.createSubject(testSubject);

        Subject duplicate = facade.generateSubject("Mathematics", "Science");

        assertThrows(IllegalArgumentException.class, () -> {
            facade.createSubject(duplicate);
        });
    }

    @Test
    public void testFindById() {
        Subject created = facade.createSubject(testSubject);

        Optional<Subject> found = facade.findSubjectById(created.getId());

        assertTrue(found.isPresent());
        assertEquals(created.getId(), found.get().getId());
        assertEquals("Mathematics", found.get().getName());
    }

    @Test
    public void testFindByName() {
        facade.createSubject(testSubject);

        Optional<Subject> found = facade.findSubjectByName("Mathematics");

        assertTrue(found.isPresent());
        assertEquals("Mathematics", found.get().getName());
    }

    @Test
    public void testFindAll() {
        facade.createSubject(testSubject);

        Subject subject2 = facade.generateSubject("Physics", "Science");
        facade.createSubject(subject2);

        List<Subject> subjects = facade.findAllSubjects();

        assertEquals(2, subjects.size());
    }

    @Test
    public void testFindByCategory() {
        facade.createSubject(testSubject);

        Subject subject2 = facade.generateSubject("Physics", "Science");
        facade.createSubject(subject2);

        Subject subject3 = facade.generateSubject("History", "Humanities");
        facade.createSubject(subject3);

        List<Subject> scienceSubjects = facade.findSubjectsByCategory("Science");

        assertEquals(2, scienceSubjects.size());
    }

    @Test
    public void testAddPrerequisite() {
        Subject created = facade.createSubject(testSubject);

        Subject prerequisite = facade.generateSubject("Algebra", "Science");
        Subject createdPrerequisite = facade.createSubject(prerequisite);

        facade.addPrerequisiteToSubject(created.getId(), createdPrerequisite.getId());

        Optional<Subject> found = facade.findSubjectById(created.getId());
        assertTrue(found.isPresent());
        assertEquals(1, found.get().getPrerequisites().size());
        assertTrue(found.get().getPrerequisites().contains(createdPrerequisite));
    }

    @Test
    public void testAddPrerequisiteToSelf() {
        Subject created = facade.createSubject(testSubject);

        assertThrows(IllegalArgumentException.class, () -> {
            facade.addPrerequisiteToSubject(created.getId(), created.getId());
        });
    }

    @Test
    public void testAddDuplicatePrerequisite() {
        Subject created = facade.createSubject(testSubject);

        Subject prerequisite = facade.generateSubject("Algebra", "Science");
        Subject createdPrerequisite = facade.createSubject(prerequisite);

        facade.addPrerequisiteToSubject(created.getId(), createdPrerequisite.getId());

        assertThrows(IllegalArgumentException.class, () -> {
            facade.addPrerequisiteToSubject(created.getId(), createdPrerequisite.getId());
        });
    }

    @Test
    public void testAddPrerequisiteWithNonExistentSubject() {
        Subject prerequisite = facade.generateSubject("Algebra", "Science");
        Subject createdPrerequisite = facade.createSubject(prerequisite);

        assertThrows(IllegalArgumentException.class, () -> {
            facade.addPrerequisiteToSubject(999L, createdPrerequisite.getId());
        });
    }

    @Test
    public void testAddPrerequisiteWithNonExistentPrerequisite() {
        Subject created = facade.createSubject(testSubject);

        assertThrows(IllegalArgumentException.class, () -> {
            facade.addPrerequisiteToSubject(created.getId(), 999L);
        });
    }

    @Test
    public void testFindByPrerequisiteId() {
        Subject prerequisite = facade.generateSubject("Algebra", "Science");
        Subject createdPrerequisite = facade.createSubject(prerequisite);

        Subject subject1 = facade.generateSubject("Calculus I", "Science");
        Subject created1 = facade.createSubject(subject1);

        Subject subject2 = facade.generateSubject("Calculus II", "Science");
        Subject created2 = facade.createSubject(subject2);

        facade.addPrerequisiteToSubject(created1.getId(), createdPrerequisite.getId());
        facade.addPrerequisiteToSubject(created2.getId(), createdPrerequisite.getId());

        List<Subject> dependents = facade.findSubjectsByPrerequisiteId(createdPrerequisite.getId());

        assertEquals(2, dependents.size());
    }

    @Test
    public void testRemovePrerequisite() {
        Subject created = facade.createSubject(testSubject);

        Subject prerequisite = facade.generateSubject("Algebra", "Science");
        Subject createdPrerequisite = facade.createSubject(prerequisite);

        facade.addPrerequisiteToSubject(created.getId(), createdPrerequisite.getId());
        facade.removePrerequisiteFromSubject(created.getId(), createdPrerequisite.getId());

        Optional<Subject> found = facade.findSubjectById(created.getId());
        assertTrue(found.isPresent());
        assertEquals(0, found.get().getPrerequisites().size());
    }

    @Test
    public void testUpdateSubject() {
        Subject created = facade.createSubject(testSubject);

        created.setCategory("Advanced Science");
        Subject updated = facade.updateSubject(created);

        assertEquals("Advanced Science", updated.getCategory());
    }

    @Test
    public void testUpdateNonExistentSubject() {
        Subject nonExistent = facade.generateSubject("Nonexistent", "None");
        nonExistent.setId(999L);

        assertThrows(IllegalArgumentException.class, () -> {
            facade.updateSubject(nonExistent);
        });
    }

    @Test
    public void testDeleteSubject() {
        Subject created = facade.createSubject(testSubject);
        Long id = created.getId();

        facade.deleteSubject(id);

        Optional<Subject> found = facade.findSubjectById(id);
        assertFalse(found.isPresent());
    }

    @Test
    public void testDeleteNonExistentSubject() {
        assertThrows(IllegalArgumentException.class, () -> {
            facade.deleteSubject(999L);
        });
    }
}
