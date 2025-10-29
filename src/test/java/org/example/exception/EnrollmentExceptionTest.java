package org.example.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test untuk EnrollmentException.
 */
class EnrollmentExceptionTest {

    @Test
    void testConstructorWithMessage() {
        String expectedMessage = "Mahasiswa telah mengambil mata kuliah ini sebelumnya";
        EnrollmentException exception = new EnrollmentException(expectedMessage);

        assertNotNull(exception);
        assertEquals(expectedMessage, exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void testConstructorWithMessageAndCause() {
        String expectedMessage = "Gagal mendaftarkan mata kuliah karena error sistem";
        Throwable expectedCause = new RuntimeException("Koneksi ke SIAKAD gagal");

        EnrollmentException exception = new EnrollmentException(expectedMessage, expectedCause);

        assertNotNull(exception);
        assertEquals(expectedMessage, exception.getMessage());
        assertSame(expectedCause, exception.getCause());
    }

    @Test
    void testExceptionIsThrowable() {
        String expectedMessage = "Prerequisite mata kuliah belum terpenuhi";

        EnrollmentException thrownException = assertThrows(
                EnrollmentException.class,
                () -> {
                    throw new EnrollmentException(expectedMessage);
                },
                "Seharusnya melempar EnrollmentException"
        );

        assertEquals(expectedMessage, thrownException.getMessage());
    }
}