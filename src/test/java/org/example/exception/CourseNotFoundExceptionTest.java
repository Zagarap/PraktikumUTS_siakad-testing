package org.example.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test untuk CourseNotFoundException.
 */
class CourseNotFoundExceptionTest {

    @Test
    void testConstructorWithMessage() {
        String expectedMessage = "Mata kuliah dengan kode IF-101 tidak ditemukan";
        CourseNotFoundException exception = new CourseNotFoundException(expectedMessage);

        assertNotNull(exception);
        assertEquals(expectedMessage, exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void testConstructorWithMessageAndCause() {
        String expectedMessage = "Gagal mengambil data mata kuliah";
        Throwable expectedCause = new RuntimeException("Database error");

        CourseNotFoundException exception = new CourseNotFoundException(expectedMessage, expectedCause);

        assertNotNull(exception);
        assertEquals(expectedMessage, exception.getMessage());
        assertSame(expectedCause, exception.getCause());
    }

    @Test
    void testExceptionIsThrowable() {
        String expectedMessage = "Mata kuliah tidak ada";

        CourseNotFoundException thrownException = assertThrows(
                CourseNotFoundException.class,
                () -> {
                    throw new CourseNotFoundException(expectedMessage);
                },
                "Seharusnya melempar CourseNotFoundException"
        );

        assertEquals(expectedMessage, thrownException.getMessage());
    }
}