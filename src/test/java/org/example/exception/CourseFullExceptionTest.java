package org.example.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test untuk CourseFullException.
 */
class CourseFullExceptionTest {

    @Test
    void testConstructorWithMessage() {
        String expectedMessage = "Mata kuliah PBO sudah penuh";
        CourseFullException exception = new CourseFullException(expectedMessage);

        assertNotNull(exception);
        assertEquals(expectedMessage, exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void testConstructorWithMessageAndCause() {
        String expectedMessage = "Gagal mendaftar mata kuliah";
        Throwable expectedCause = new RuntimeException("Koneksi database gagal");

        CourseFullException exception = new CourseFullException(expectedMessage, expectedCause);

        assertNotNull(exception);
        assertEquals(expectedMessage, exception.getMessage());
        assertSame(expectedCause, exception.getCause());
    }

    @Test
    void testExceptionIsThrowable() {
        String expectedMessage = "Kelas telah mencapai kapasitas maksimum";

        CourseFullException thrownException = assertThrows(
                CourseFullException.class,
                () -> {
                    throw new CourseFullException(expectedMessage);
                },
                "Seharusnya melempar CourseFullException"
        );

        assertEquals(expectedMessage, thrownException.getMessage());
    }
}