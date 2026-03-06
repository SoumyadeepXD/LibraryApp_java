package model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class CentralLibraryTest {
    @Test
    void loadsBooksAndMembersFromStandardResources() throws Exception {
        CentralLibrary library = new CentralLibrary();

        library.loadBooks();
        library.loadMembers();

        assertNotNull(library.findBook("101"));
        assertInstanceOf(PrintedBook.class, library.findBook("101"));
        assertNotNull(library.findBook("102"));
        assertInstanceOf(EBook.class, library.findBook("102"));
        assertNotNull(library.findMember("M001"));
        assertInstanceOf(StudentMember.class, library.findMember("M001"));
        assertNotNull(library.findMember("M002"));
        assertInstanceOf(PremiumMember.class, library.findMember("M002"));
    }
}
