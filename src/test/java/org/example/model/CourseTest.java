package org.example.model;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test untuk class Course.
 */
class CourseTest {

    @Test
    void testDefaultConstructorInitializesCorrectly() {
        Course course = new Course();

        assertNotNull(course, "Objek course seharusnya tidak null");
        assertNull(course.getCourseCode(), "CourseCode seharusnya null");
        assertEquals(0, course.getCredits(), "Credits seharusnya 0");

        assertNotNull(course.getPrerequisites(), "List prerequisites seharusnya tidak null");
        assertTrue(course.getPrerequisites().isEmpty(), "List prerequisites seharusnya kosong");
    }

    @Test
    void testParameterizedConstructorAssignsValues() {
        Course course = new Course("CS101", "Intro to CS", 3, 50, 45, "Dr. Ada");

        assertEquals("CS101", course.getCourseCode());
        assertEquals("Intro to CS", course.getCourseName());
        assertEquals(3, course.getCredits());
        assertEquals(50, course.getCapacity());
        assertEquals(45, course.getEnrolledCount());
        assertEquals("Dr. Ada", course.getLecturer());

        assertNotNull(course.getPrerequisites(), "List prerequisites seharusnya tidak null");
        assertTrue(course.getPrerequisites().isEmpty());
    }

    @Test
    void testSettersAndGettersWorkAsExpected() {
        Course course = new Course();

        course.setCourseCode("PHYS101");
        course.setCourseName("Physics I");
        course.setCredits(4);
        course.setCapacity(100);
        course.setEnrolledCount(95);
        course.setLecturer("Prof. Newton");

        assertEquals("PHYS101", course.getCourseCode());
        assertEquals("Physics I", course.getCourseName());
        assertEquals(4, course.getCredits());
        assertEquals(100, course.getCapacity());
        assertEquals(95, course.getEnrolledCount());
        assertEquals("Prof. Newton", course.getLecturer());
    }

    @Test
    void testAddPrerequisiteAppendsToList() {
        Course course = new Course();

        course.addPrerequisite("MATH100");
        course.addPrerequisite("CHEM100");

        assertEquals(2, course.getPrerequisites().size());
        assertEquals("MATH100", course.getPrerequisites().get(0));
        assertEquals("CHEM100", course.getPrerequisites().get(1));
    }

    @Test
    void testSetPrerequisitesReplacesList() {
        Course course = new Course();
        course.addPrerequisite("OLD101"); // Data lama

        List<String> newList = new ArrayList<>();
        newList.add("NEW201");
        newList.add("NEW202");

        course.setPrerequisites(newList); // Ganti list

        assertEquals(2, course.getPrerequisites().size());
        assertEquals("NEW201", course.getPrerequisites().get(0));
        assertSame(newList, course.getPrerequisites(), "Objek list seharusnya sama");
    }

    @Test
    void testAddPrerequisiteHandlesNullList() {
        Course course = new Course();
        course.setPrerequisites(null); // Set list jadi null untuk pengujian

        // Method harus bisa membuat list baru tanpa error
        assertDoesNotThrow(() -> course.addPrerequisite("SAFE101"));

        assertNotNull(course.getPrerequisites());
        assertEquals(1, course.getPrerequisites().size());
        assertEquals("SAFE101", course.getPrerequisites().get(0));
    }
}