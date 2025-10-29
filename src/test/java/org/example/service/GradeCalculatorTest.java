package org.example.service;

import org.example.model.CourseGrade;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test untuk GradeCalculator.
 * Menguji semua 3 method: calculateGPA, determineAcademicStatus, dan calculateMaxCredits.
 */
class GradeCalculatorTest {

    private GradeCalculator calculator;

    @BeforeEach
    void setUp() {
        // Inisialisasi instance baru sebelum setiap test
        calculator = new GradeCalculator();
    }

    // --- Pengujian untuk calculateGPA ---
    @Nested
    @DisplayName("Tests for calculateGPA()")
    class CalculateGPATests {

        @Test
        @DisplayName("Menghitung IPK normal dengan pembulatan")
        void testCalculateGPANormal() {
            // (A=4.0 * 3 SKS) + (B=3.0 * 3 SKS) + (C=2.0 * 2 SKS)
            // Total Poin = 12 + 9 + 4 = 25
            // Total SKS = 3 + 3 + 2 = 8
            // IPK = 25 / 8 = 3.125 -> dibulatkan jadi 3.13
            List<CourseGrade> grades = List.of(
                    new CourseGrade("Kalkulus", 3, 4.0),
                    new CourseGrade("Fisika", 3, 3.0),
                    new CourseGrade("Agama", 2, 2.0)
            );

            double gpa = calculator.calculateGPA(grades);

            // Menggunakan delta 0.001 untuk toleransi floating point
            assertEquals(3.13, gpa, 0.001);
        }

        @Test
        @DisplayName("Menghitung IPK dengan pembulatan ke atas")
        void testCalculateGPARoundingUp() {
            // (A=4.0 * 3 SKS) + (B=3.0 * 4 SKS)
            // Total Poin = 12 + 12 = 24
            // Total SKS = 3 + 4 = 7
            // IPK = 24 / 7 = 3.42857... -> dibulatkan jadi 3.43
            List<CourseGrade> grades = List.of(
                    new CourseGrade("Kalkulus", 3, 4.0),
                    new CourseGrade("Fisika", 4, 3.0)
            );
            double gpa = calculator.calculateGPA(grades);
            assertEquals(3.43, gpa, 0.001);
        }

        @Test
        @DisplayName("Harus return 0.0 jika list grades kosong")
        void testCalculateGPAEmptyList() {
            List<CourseGrade> grades = new ArrayList<>();
            double gpa = calculator.calculateGPA(grades);
            assertEquals(0.0, gpa);
        }

        @Test
        @DisplayName("Harus return 0.0 jika list grades null")
        void testCalculateGPANullList() {
            double gpa = calculator.calculateGPA(null);
            assertEquals(0.0, gpa);
        }

        @Test
        @DisplayName("Harus return 0.0 jika total SKS adalah 0")
        void testCalculateGPAZeroCredits() {
            List<CourseGrade> grades = List.of(
                    new CourseGrade("Seminar", 0, 4.0)
            );
            double gpa = calculator.calculateGPA(grades);
            assertEquals(0.0, gpa);
        }

        @Test
        @DisplayName("Harus melempar exception jika grade point > 4.0")
        void testCalculateGPAInvalidGradeHigh() {
            List<CourseGrade> grades = List.of(
                    new CourseGrade("Kalkulus", 3, 4.1)
            );

            // Memastikan bahwa exception dilempar
            assertThrows(IllegalArgumentException.class, () -> calculator.calculateGPA(grades));
        }

        @Test
        @DisplayName("Harus melempar exception jika grade point < 0")
        void testCalculateGPAInvalidGradeLow() {
            List<CourseGrade> grades = List.of(
                    new CourseGrade("Kalkulus", 3, -0.5)
            );

            assertThrows(IllegalArgumentException.class, () -> calculator.calculateGPA(grades));
        }
    }

    // --- Pengujian untuk determineAcademicStatus (Boundary Conditions) ---
    @Nested
    @DisplayName("Tests for determineAcademicStatus()")
    class DetermineStatusTests {

        // Aturan Semester 1-2
        @Test
        void testStatusSem1_GPA_2_0_ShouldBeActive() {
            assertEquals("ACTIVE", calculator.determineAcademicStatus(2.0, 1));
        }

        @Test
        void testStatusSem2_GPA_1_99_ShouldBeProbation() {
            assertEquals("PROBATION", calculator.determineAcademicStatus(1.99, 2));
        }

        // Aturan Semester 3-4
        @Test
        void testStatusSem3_GPA_2_25_ShouldBeActive() {
            assertEquals("ACTIVE", calculator.determineAcademicStatus(2.25, 3));
        }

        @Test
        void testStatusSem4_GPA_2_24_ShouldBeProbation() {
            assertEquals("PROBATION", calculator.determineAcademicStatus(2.24, 4));
        }

        @Test
        void testStatusSem3_GPA_2_0_ShouldBeProbation() {
            assertEquals("PROBATION", calculator.determineAcademicStatus(2.0, 3));
        }

        @Test
        void testStatusSem4_GPA_1_99_ShouldBeSuspended() {
            assertEquals("SUSPENDED", calculator.determineAcademicStatus(1.99, 4));
        }

        // Aturan Semester 5+
        @Test
        void testStatusSem5_GPA_2_5_ShouldBeActive() {
            assertEquals("ACTIVE", calculator.determineAcademicStatus(2.5, 5));
        }

        @Test
        void testStatusSem8_GPA_2_49_ShouldBeProbation() {
            assertEquals("PROBATION", calculator.determineAcademicStatus(2.49, 8));
        }

        @Test
        void testStatusSem5_GPA_2_0_ShouldBeProbation() {
            assertEquals("PROBATION", calculator.determineAcademicStatus(2.0, 5));
        }

        @Test
        void testStatusSem8_GPA_1_99_ShouldBeSuspended() {
            assertEquals("SUSPENDED", calculator.determineAcademicStatus(1.99, 8));
        }

        // Exception Handling
        @Test
        void testStatusInvalidGPAShouldThrowException() {
            assertThrows(IllegalArgumentException.class, () -> calculator.determineAcademicStatus(4.1, 1));
            assertThrows(IllegalArgumentException.class, () -> calculator.determineAcademicStatus(-0.1, 1));
        }

        @Test
        void testStatusInvalidSemesterShouldThrowException() {
            assertThrows(IllegalArgumentException.class, () -> calculator.determineAcademicStatus(3.0, 0));
            assertThrows(IllegalArgumentException.class, () -> calculator.determineAcademicStatus(3.0, -1));
        }
    }

    // --- Pengujian untuk calculateMaxCredits (Boundary Conditions) ---
    @Nested
    @DisplayName("Tests for calculateMaxCredits()")
    class CalculateCreditsTests {

        @Test
        void testCreditsForGPA_3_0_ShouldBe24() {
            assertEquals(24, calculator.calculateMaxCredits(3.0));
        }

        @Test
        void testCreditsForGPA_4_0_ShouldBe24() {
            assertEquals(24, calculator.calculateMaxCredits(4.0));
        }

        @Test
        void testCreditsForGPA_2_99_ShouldBe21() {
            assertEquals(21, calculator.calculateMaxCredits(2.99));
        }

        @Test
        void testCreditsForGPA_2_5_ShouldBe21() {
            assertEquals(21, calculator.calculateMaxCredits(2.5));
        }

        @Test
        void testCreditsForGPA_2_49_ShouldBe18() {
            assertEquals(18, calculator.calculateMaxCredits(2.49));
        }

        @Test
        void testCreditsForGPA_2_0_ShouldBe18() {
            assertEquals(18, calculator.calculateMaxCredits(2.0));
        }

        @Test
        void testCreditsForGPA_1_99_ShouldBe15() {
            assertEquals(15, calculator.calculateMaxCredits(1.99));
        }

        @Test
        void testCreditsForGPA_0_0_ShouldBe15() {
            assertEquals(15, calculator.calculateMaxCredits(0.0));
        }

        @Test
        void testCreditsInvalidGPAShouldThrowException() {
            assertThrows(IllegalArgumentException.class, () -> calculator.calculateMaxCredits(4.1));
            assertThrows(IllegalArgumentException.class, () -> calculator.calculateMaxCredits(-0.1));
        }
    }
}