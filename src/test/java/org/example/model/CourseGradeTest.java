package org.example.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test untuk class CourseGrade.
 */
class CourseGradeTest {

    @Test
    void testDefaultConstructorInitializesCorrectly() {
        CourseGrade grade = new CourseGrade();

        assertNotNull(grade);
        assertNull(grade.getCourseCode(), "CourseCode seharusnya null");
        assertEquals(0, grade.getCredits(), "Credits seharusnya 0");
        assertEquals(0.0, grade.getGradePoint(), "GradePoint seharusnya 0.0");
    }

    @Test
    void testParameterizedConstructorAssignsValues() {
        CourseGrade grade = new CourseGrade("CS101", 3, 4.0); // Nilai A

        assertNotNull(grade);
        assertEquals("CS101", grade.getCourseCode());
        assertEquals(3, grade.getCredits());
        assertEquals(4.0, grade.getGradePoint());
    }

    @Test
    void testSettersAndGettersWorkAsExpected() {
        CourseGrade grade = new CourseGrade();

        grade.setCourseCode("MATH200");
        grade.setCredits(4);
        grade.setGradePoint(3.0); // Nilai B

        assertEquals("MATH200", grade.getCourseCode());
        assertEquals(4, grade.getCredits());
        assertEquals(3.0, grade.getGradePoint());
    }

    @Test
    void testGradePointCanBeSetToZero() {
        CourseGrade grade = new CourseGrade("FAILED101", 3, 1.0); // Nilai D

        grade.setGradePoint(0.0); // Ganti jadi E

        assertEquals(0.0, grade.getGradePoint());
    }
}