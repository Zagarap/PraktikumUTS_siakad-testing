package org.example.service;

import org.example.exception.*;
import org.example.model.Course;
import org.example.model.Enrollment;
import org.example.model.Student;
import org.example.repository.CourseRepository;
import org.example.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Pengujian EnrollmentService menggunakan MOCK
 */
public class EnrollmentServiceMockTest {

    @Mock
    private StudentRepository studentRepository;
    @Mock
    private CourseRepository courseRepository;
    @Mock
    private NotificationService notificationService;

    private GradeCalculator gradeCalculator;
    private EnrollmentService enrollmentService;
    private Student student;
    private Course course;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
        gradeCalculator = new GradeCalculator();

        enrollmentService = new EnrollmentService(
                studentRepository,
                courseRepository,
                notificationService,
                gradeCalculator
        );

        // Inisialisasi data dummy untuk tes
        student = new Student();
        student.setStudentId("S001");
        student.setEmail("andi@example.com");
        student.setAcademicStatus("ACTIVE");

        course = new Course();
        course.setCourseCode("CS101");
        course.setCourseName("Pemrograman Java");
        course.setEnrolledCount(10);
        course.setCapacity(30);
    }

    @Nested
    @DisplayName("Tests for enrollCourse()")
    class EnrollCourseTests {

        @Test
        @DisplayName("Sukses: Pendaftaran berhasil")
        public void testEnrollCourse_Success() {
            when(studentRepository.findById("S001")).thenReturn(student);
            when(courseRepository.findByCourseCode("CS101")).thenReturn(course);
            when(courseRepository.isPrerequisiteMet("S001", "CS101")).thenReturn(true);

            Enrollment result = enrollmentService.enrollCourse("S001", "CS101");

            assertNotNull(result);
            assertEquals("S001", result.getStudentId());
            assertEquals("CS101", result.getCourseCode());

            verify(notificationService, times(1))
                    .sendEmail(eq("andi@example.com"), anyString(), contains("You have been enrolled in: Pemrograman Java"));

            verify(courseRepository, times(1)).update(course);
        }

        @Test
        @DisplayName("Gagal: Mahasiswa tidak ditemukan")
        public void testEnrollCourse_StudentNotFound() {
            when(studentRepository.findById("INVALID")).thenReturn(null);

            assertThrows(StudentNotFoundException.class,
                    () -> enrollmentService.enrollCourse("INVALID", "CS101"));

            verify(notificationService, never()).sendEmail(anyString(), anyString(), anyString());
        }

        @Test
        @DisplayName("Gagal: Mata kuliah tidak ditemukan")
        public void testEnrollCourse_CourseNotFound() {
            when(studentRepository.findById("S001")).thenReturn(student);
            when(courseRepository.findByCourseCode("INVALID")).thenReturn(null);

            assertThrows(CourseNotFoundException.class,
                    () -> enrollmentService.enrollCourse("S001", "INVALID"));
        }

        @Test
        @DisplayName("Gagal: Kelas sudah penuh")
        public void testEnrollCourse_CourseFull() {
            course.setEnrolledCount(30);
            course.setCapacity(30);

            when(studentRepository.findById("S001")).thenReturn(student);
            when(courseRepository.findByCourseCode("CS101")).thenReturn(course);

            assertThrows(CourseFullException.class,
                    () -> enrollmentService.enrollCourse("S001", "CS101"));
        }

        @Test
        @DisplayName("Gagal: Status mahasiswa SUSPENDED")
        public void testEnrollCourse_StudentIsSuspended() {
            student.setAcademicStatus("SUSPENDED");

            when(studentRepository.findById("S001")).thenReturn(student);
            when(courseRepository.findByCourseCode("CS101")).thenReturn(course);

            assertThrows(EnrollmentException.class,
                    () -> enrollmentService.enrollCourse("S001", "CS101"));
        }

        @Test
        @DisplayName("Gagal: Prasyarat tidak terpenuhi")
        public void testEnrollCourse_PrerequisiteNotMet() {
            when(studentRepository.findById("S001")).thenReturn(student);
            when(courseRepository.findByCourseCode("CS101")).thenReturn(course);
            when(courseRepository.isPrerequisiteMet("S001", "CS101")).thenReturn(false);

            assertThrows(PrerequisiteNotMetException.class,
                    () -> enrollmentService.enrollCourse("S001", "CS101"));
        }
    }

    @Nested
    @DisplayName("Tests for dropCourse()")
    class DropCourseTests {

        @Test
        @DisplayName("Sukses: Drop mata kuliah berhasil")
        public void testDropCourse_Success() {
            when(studentRepository.findById("S001")).thenReturn(student);
            when(courseRepository.findByCourseCode("CS101")).thenReturn(course);

            enrollmentService.dropCourse("S001", "CS101");

            verify(courseRepository, times(1)).update(course);

            verify(notificationService, times(1))
                    .sendEmail(eq("andi@example.com"), anyString(), contains("You have dropped: Pemrograman Java"));
        }

        @Test
        @DisplayName("Gagal: Mahasiswa tidak ditemukan")
        public void testDropCourse_StudentNotFound() {
            when(studentRepository.findById("INVALID")).thenReturn(null);

            assertThrows(StudentNotFoundException.class,
                    () -> enrollmentService.dropCourse("INVALID", "CS101"));

            verify(notificationService, never()).sendEmail(anyString(), anyString(), anyString());
        }

        @Test
        @DisplayName("Gagal: Mata kuliah tidak ditemukan")
        public void testDropCourse_CourseNotFound() {
            when(studentRepository.findById("S001")).thenReturn(student);
            when(courseRepository.findByCourseCode("INVALID")).thenReturn(null);

            assertThrows(CourseNotFoundException.class,
                    () -> enrollmentService.dropCourse("S001", "INVALID"));
        }
    }
}