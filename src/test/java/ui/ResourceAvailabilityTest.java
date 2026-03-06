package ui;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class ResourceAvailabilityTest {
    @Test
    void exposesUiLayoutsFromStandardClasspathLocations() {
        assertNotNull(LibraryApp.class.getResource("/ui/dashboard.fxml"));
        assertNotNull(LibraryApp.class.getResource("/ui/books.fxml"));
        assertNotNull(LibraryApp.class.getResource("/ui/members.fxml"));
        assertNotNull(LibraryApp.class.getResource("/ui/issue_return.fxml"));
        assertNotNull(LibraryApp.class.getResource("/ui/logs.fxml"));
        assertNotNull(LibraryApp.class.getResource("/ui/style.css"));
    }
}
