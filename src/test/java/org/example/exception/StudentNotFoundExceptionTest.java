package org.example.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test untuk StudentNotFoundException.
 */
class StudentNotFoundExceptionTest {

    @Test
    void testConstructorWithMessage() {
        String expectedMessage = "Mahasiswa dengan NIM '230209047' tidak ditemukan";
        StudentNotFoundException exception = new StudentNotFoundException(expectedMessage);

        assertNotNull(exception);
        assertEquals(expectedMessage, exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void testConstructorWithMessageAndCause() {
        String expectedMessage = "Gagal mengambil data mahasiswa";
        Throwable expectedCause = new RuntimeException("Koneksi database terputus");

        StudentNotFoundException exception = new StudentNotFoundException(expectedMessage, expectedCause);

        assertNotNull(exception);
        assertEquals(expectedMessage, exception.getMessage());
        assertSame(expectedCause, exception.getCause());
    }

    @Test
    void testExceptionIsThrowable() {
        String expectedMessage = "NIM tidak terdaftar dalam sistem";

        StudentNotFoundException thrownException = assertThrows(
                StudentNotFoundException.class,
                () -> {
                    throw new StudentNotFoundException(expectedMessage);
                },
                "Seharusnya melempar StudentNotFoundException"
        );

        assertEquals(expectedMessage, thrownException.getMessage());
    }
}