package model;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class LibraryLogger {
    private static final String LOG_PATH_OVERRIDE = "library.log.path";
    private static final Path PROJECT_LOG_PATH = Paths.get("src", "main", "resources", "logs.txt");
    private static final Path FALLBACK_LOG_PATH = Paths.get(
            System.getProperty("user.home"),
            ".library-system",
            "logs.txt"
    );

    public static void log(String message) {
        try {
            Path logPath = getLogPath();
            Path parent = logPath.getParent();
            if (parent != null) Files.createDirectories(parent);
            Files.write(logPath, (message + System.lineSeparator()).getBytes(StandardCharsets.UTF_8),
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.out.println("Log error: " + e.getMessage());
        }
    }

    public static List<String> readLogs() throws IOException {
        Path logPath = getLogPath();
        if (!Files.exists(logPath)) {
            return List.of();
        }
        return Files.readAllLines(logPath, StandardCharsets.UTF_8);
    }

    public static void clearLogs() throws IOException {
        Path logPath = getLogPath();
        Path parent = logPath.getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }
        Files.writeString(
                logPath,
                "",
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING
        );
    }

    public static Path getLogPath() {
        String override = System.getProperty(LOG_PATH_OVERRIDE);
        if (override != null && !override.isBlank()) {
            return Paths.get(override);
        }

        if (Files.exists(PROJECT_LOG_PATH) || Files.exists(PROJECT_LOG_PATH.getParent())) {
            return PROJECT_LOG_PATH;
        }

        return FALLBACK_LOG_PATH;
    }
}
