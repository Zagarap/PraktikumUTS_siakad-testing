package org.example.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test untuk class Student.
 */
class StudentTest {

    @Test
    void testDefaultConstructorInitializesCorrectly() {
        Student student = new Student();

        assertNotNull(student);
        assertNull(student.getStudentId());
        assertNull(student.getName());
        assertNull(student.getEmail());
        assertNull(student.getMajor());
        assertEquals(0, student.getSemester());
        assertEquals(0.0, student.getGpa());
        assertNull(student.getAcademicStatus());
    }

    @Test
    void testParameterizedConstructorAssignsValues() {
        String studentId = "230209047";
        String name = "Ihza Awaludin";
        String email = "ihza@example.com";
        String major = "Cyber Security";
        int semester = 5;
        double gpa = 3.85;
        String status = "ACTIVE";

        Student student = new Student(studentId, name, email, major, semester, gpa, status);

        assertEquals(studentId, student.getStudentId());
        assertEquals(name, student.getName());
        assertEquals(email, student.getEmail());
        assertEquals(major, student.getMajor());
        assertEquals(semester, student.getSemester());
        assertEquals(gpa, student.getGpa());
        assertEquals(status, student.getAcademicStatus());
    }

    @Test
    void testSettersAndGettersWorkAsExpected() {
        Student student = new Student();

        String studentId = "123456789";
        String name = "Budi Santoso";
        String email = "budi@example.com";
        String major = "Informatics";
        int semester = 3;
        double gpa = 3.5;
        String status = "PROBATION";

        student.setStudentId(studentId);
        student.setName(name);
        student.setEmail(email);
        student.setMajor(major);
        student.setSemester(semester);
        student.setGpa(gpa);
        student.setAcademicStatus(status);

        assertEquals(studentId, student.getStudentId());
        assertEquals(name, student.getName());
        assertEquals(email, student.getEmail());
        assertEquals(major, student.getMajor());
        assertEquals(semester, student.getSemester());
        assertEquals(gpa, student.getGpa());
        assertEquals(status, student.getAcademicStatus());
    }
}