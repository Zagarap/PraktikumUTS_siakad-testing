package org.example.model;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test untuk class Enrollment.
 */
class EnrollmentTest {

    @Test
    void testDefaultConstructorInitializesCorrectly() {
        Enrollment enrollment = new Enrollment();

        assertNotNull(enrollment);
        assertNull(enrollment.getEnrollmentId());
        assertNull(enrollment.getStudentId());
        assertNull(enrollment.getCourseCode());
        assertNull(enrollment.getEnrollmentDate());
        assertNull(enrollment.getStatus());
    }

    @Test
    void testParameterizedConstructorAssignsValues() {
        LocalDateTime testDate = LocalDateTime.now();
        String enrollmentId = "ENR-001";
        String studentId = "S-12345";
        String courseCode = "CS-101";
        String status = "APPROVED";

        Enrollment enrollment = new Enrollment(enrollmentId, studentId, courseCode, testDate, status);

        assertEquals(enrollmentId, enrollment.getEnrollmentId());
        assertEquals(studentId, enrollment.getStudentId());
        assertEquals(courseCode, enrollment.getCourseCode());
        assertEquals(testDate, enrollment.getEnrollmentDate());
        assertEquals(status, enrollment.getStatus());
    }

    @Test
    void testSettersAndGettersWorkAsExpected() {
        Enrollment enrollment = new Enrollment();

        LocalDateTime testDate = LocalDateTime.of(2025, 10, 29, 9, 0, 0);
        String enrollmentId = "ENR-002";
        String studentId = "S-67890";
        String courseCode = "MATH-201";
        String status = "PENDING";

        enrollment.setEnrollmentId(enrollmentId);
        enrollment.setStudentId(studentId);
        enrollment.setCourseCode(courseCode);
        enrollment.setEnrollmentDate(testDate);
        enrollment.setStatus(status);

        assertEquals(enrollmentId, enrollment.getEnrollmentId());
        assertEquals(studentId, enrollment.getStudentId());
        assertEquals(courseCode, enrollment.getCourseCode());
        assertEquals(testDate, enrollment.getEnrollmentDate());
        assertEquals(status, enrollment.getStatus());
    }
}