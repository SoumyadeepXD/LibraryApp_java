package model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LibraryLoggerTest {
    @TempDir
    Path tempDir;

    @Test
    void writesReadsAndClearsLogs() throws IOException {
        Path logPath = tempDir.resolve("logs.txt");
        System.setProperty("library.log.path", logPath.toString());

        try {
            LibraryLogger.clearLogs();
            LibraryLogger.log("Issued: Book 101 to Member M001");

            assertEquals(1, LibraryLogger.readLogs().size());
            assertTrue(LibraryLogger.readLogs().get(0).contains("Issued: Book 101"));

            LibraryLogger.clearLogs();
            assertTrue(LibraryLogger.readLogs().isEmpty());
        } finally {
            System.clearProperty("library.log.path");
        }
    }
}
