package model;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CentralLibrary {
    private static final Path BOOKS_FILE = Path.of("src", "main", "resources", "books.txt");
    private static final Path MEMBERS_FILE = Path.of("src", "main", "resources", "members.txt");

    private final List<Book> books = new ArrayList<>();
    private final List<LibraryMemberBase> members = new ArrayList<>();

    public void loadBooks() throws Exception {
        books.clear();
        try (BufferedReader br = openReader(BOOKS_FILE, "books.txt")) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] p = line.split(",");
                if (p.length < 5) {
                    continue;
                }

                String id = p[0].trim();
                String title = p[1].trim();
                String author = p[2].trim();
                String genre = p[3].trim();
                String type = p[4].trim();

                try {
                    if (type.equalsIgnoreCase("Printed") && p.length > 5) {
                        books.add(new PrintedBook(id, title, author, genre, Integer.parseInt(p[5].trim())));
                    } else if (type.equalsIgnoreCase("EBook") && p.length > 5) {
                        books.add(new EBook(id, title, author, genre, Double.parseDouble(p[5].trim())));
                    } else {
                        books.add(new Book(id, title, author, genre));
                    }
                } catch (NumberFormatException ignored) {
                    // Skip malformed numeric fields and keep loading valid rows.
                }
            }
        }
    }

    public void loadMembers() throws Exception {
        members.clear();
        try (BufferedReader br = openReader(MEMBERS_FILE, "members.txt")) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] p = line.split(",");
                if (p.length < 3) {
                    continue;
                }

                String id = p[0].trim();
                String name = p.length > 1 ? p[1].trim() : "";
                String type = p.length > 2 ? p[2].trim() : "";

                try {
                    if (type.equalsIgnoreCase("Student") && p.length > 3) {
                        members.add(new StudentMember(id, name, p[3].trim()));
                    } else if (type.equalsIgnoreCase("Premium") && p.length > 3) {
                        members.add(new PremiumMember(id, name, Integer.parseInt(p[3].trim())));
                    }
                } catch (NumberFormatException ignored) {
                    // Skip malformed numeric fields and keep loading valid rows.
                }
            }
        }
    }

    public Book findBook(String barcode) {
        return books.stream().filter(b -> b.getId().equals(barcode)).findFirst().orElse(null);
    }

    public LibraryMemberBase findMember(String id) {
        return members.stream().filter(m -> m.getMemberId().equals(id)).findFirst().orElse(null);
    }

    public List<Book> getBooks() {
        return Collections.unmodifiableList(books);
    }

    public List<LibraryMemberBase> getMembers() {
        return Collections.unmodifiableList(members);
    }

    private BufferedReader openReader(Path filePath, String classpathResource) throws IOException {
        if (Files.exists(filePath)) {
            return Files.newBufferedReader(filePath, StandardCharsets.UTF_8);
        }

        InputStream inputStream = getClass().getClassLoader().getResourceAsStream(classpathResource);
        if (inputStream == null) {
            throw new FileNotFoundException(classpathResource + " not found on disk or classpath");
        }

        return new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
    }
}
