package org.example.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test untuk PrerequisiteNotMetException.
 */
class PrerequisiteNotMetExceptionTest {

    @Test
    void testConstructorWithMessage() {
        String expectedMessage = "Prasyarat 'Dasar Pemrograman' belum diambil";
        PrerequisiteNotMetException exception = new PrerequisiteNotMetException(expectedMessage);

        assertNotNull(exception);
        assertEquals(expectedMessage, exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void testConstructorWithMessageAndCause() {
        String expectedMessage = "Gagal memvalidasi prasyarat";
        Throwable expectedCause = new RuntimeException("Error transkrip");

        PrerequisiteNotMetException exception = new PrerequisiteNotMetException(expectedMessage, expectedCause);

        assertNotNull(exception);
        assertEquals(expectedMessage, exception.getMessage());
        assertSame(expectedCause, exception.getCause());
    }

    @Test
    void testExceptionIsThrowable() {
        String expectedMessage = "Nilai 'PBO' minimal B";

        PrerequisiteNotMetException thrownException = assertThrows(
                PrerequisiteNotMetException.class,
                () -> {
                    throw new PrerequisiteNotMetException(expectedMessage);
                },
                "Seharusnya melempar PrerequisiteNotMetException"
        );

        assertEquals(expectedMessage, thrownException.getMessage());
    }
}