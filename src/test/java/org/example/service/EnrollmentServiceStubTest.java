package org.example.service;

import org.example.exception.*;
import org.example.model.Course;
import org.example.model.Student;
import org.example.repository.CourseRepository;
import org.example.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pengujian EnrollmentService menggunakan STUB
 * Fokus: validateCreditLimit() dan dropCourse()
 */
public class EnrollmentServiceStubTest {

    private EnrollmentService enrollmentService;
    private StudentRepository studentRepoStub;
    private CourseRepository courseRepoStub;
    private NotificationService notificationStub;
    private GradeCalculator gradeStub;

    @BeforeEach
    public void setup() {
        // Stub StudentRepository
        studentRepoStub = new StudentRepository() {
            @Override
            public Student findById(String id) {
                if (id.equals("S001")) {
                    Student s = new Student();
                    s.setStudentId("S001");
                    s.setName("Andi");
                    s.setEmail("andi@example.com");
                    s.setGpa(3.7);
                    s.setAcademicStatus("ACTIVE");
                    return s;
                }
                return null;
            }

            @Override
            public void update(Student student) {
                // Tidak melakukan apa-apa pada stub
            }

            @Override
            public List<Course> getCompletedCourses(String studentId) {
                // Kembalikan list kosong (tidak ada mata kuliah yang sudah diselesaikan)
                return Collections.emptyList();
            }
        };

        // Stub CourseRepository
        courseRepoStub = new CourseRepository() {
            @Override
            public Course findByCourseCode(String code) {
                if (code.equals("CS101")) {
                    Course c = new Course();
                    c.setCourseCode("CS101");
                    c.setCourseName("Pemrograman Java");
                    c.setEnrolledCount(10);
                    c.setCapacity(30);
                    return c;
                }
                return null;
            }

            @Override
            public void update(Course course) {
                // Tidak melakukan apa-apa (stub)
            }

            @Override
            public boolean isPrerequisiteMet(String studentId, String courseCode) {
                // Anggap semua prasyarat sudah terpenuhi
                return true;
            }
        };

        // Stub NotificationService
        notificationStub = new NotificationService() {
            @Override
            public void sendEmail(String to, String subject, String body) {
                System.out.println("Email terkirim ke " + to + ": " + subject);
            }

            @Override
            public void sendSMS(String number, String message) {
                // Tidak digunakan di pengujian ini
            }
        };

        // Stub GradeCalculator
        gradeStub = new GradeCalculator() {
            @Override
            public int calculateMaxCredits(double gpa) {
                // Logika sederhana: jika GPA ≥ 3.5 maka boleh ambil 24 SKS, jika tidak 18 SKS
                return (gpa >= 3.5) ? 24 : 18;
            }
        };

        // Inject semua dependency ke EnrollmentService
        enrollmentService = new EnrollmentService(
                studentRepoStub, courseRepoStub, notificationStub, gradeStub);
    }

    @Test
    public void testValidateCreditLimit_WithinLimit_ShouldReturnTrue() {
        boolean result = enrollmentService.validateCreditLimit("S001", 20);
        assertTrue(result, "Mahasiswa dengan GPA tinggi seharusnya boleh ambil 20 SKS");
    }

    @Test
    public void testValidateCreditLimit_ExceedLimit_ShouldReturnFalse() {
        boolean result = enrollmentService.validateCreditLimit("S001", 25);
        assertFalse(result, "Mahasiswa tidak boleh ambil lebih dari batas maksimal");
    }

    @Test
    public void testValidateCreditLimit_StudentNotFound_ShouldThrowException() {
        assertThrows(StudentNotFoundException.class,
                () -> enrollmentService.validateCreditLimit("INVALID", 10));
    }

    @Test
    public void testDropCourse_Success_ShouldNotThrowException() {
        assertDoesNotThrow(() ->
                enrollmentService.dropCourse("S001", "CS101"));
    }
}
