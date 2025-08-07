import com.library.main.book.entity.Book;
import com.library.main.book.persistence.impl.BookRepository;
import com.library.main.command.impl.ShowStorageCommand;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ShowStorageCommandTest {
    private ShowStorageCommand showStorageCommand;
    private Scanner scanner;

    @BeforeEach
    public void setUp() {
        // Create a mock Scanner
        scanner = new Scanner(System.in);

        // Create ShowStorageCommand instance
         showStorageCommand = new ShowStorageCommand("Show storage", scanner);
    }

    @Test
    public void testGetDescription() {
        // Act
        String description = showStorageCommand.getDescription();

        // Assert
        assertEquals("Show storage", description);
    }

    @Test
    public void testExecute_StorageNotEmpty() {
        // Arrange
        String input = "close";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in); // Redirect System.in to provide input

        // Redirect System.out to capture console output
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        // Mock BookRepository
        List<Book> books = new ArrayList<>();
        books.add(new Book("Title 1", "Author 1", 2022, "Genre 1", 10.0));
        books.add(new Book("Title 2", "Author 2", 2023, "Genre 2", 20.0));
        BookRepository<Book> bookRepository = new BookRepository<>(books);

        ShowStorageCommand showStorageCommand = new ShowStorageCommand("Show storage", new Scanner(System.in));

        // Act
        showStorageCommand.execute(bookRepository);

        // Assert
        String expectedOutput = "Show storage\n1. Book{ title='Title 1', author='Author 1', publishYear=2022, genre='Genre 1', price='10.0' }\n" +
                "2. Book{ title='Title 2', author='Author 2', publishYear=2023, genre='Genre 2', price='20.0' }\n" +
                "Page 1 of 1\n" +
                "Total books: 2\n" +
                "Books shown: 2\n" +
                "Only one page available. Type 'close' to exit:\n";

        assertEquals(expectedOutput, outContent.toString().replaceAll("\\R","\n"));
    }

    @Test
    public void testExecute_StorageEmpty() {
        // Arrange
        String input = "close";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in); // Redirect System.in to provide input

        // Redirect System.out to capture console output
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        // Mock BookRepository
        BookRepository<Book> bookRepository = new BookRepository<>();

        ShowStorageCommand showStorageCommand = new ShowStorageCommand("Show storage", new Scanner(System.in));

        // Act
        showStorageCommand.execute(bookRepository);

        // Assert
        String expectedOutput = "Show storage\nStorage is empty.\n";
        assertEquals(expectedOutput, outContent.toString().replaceAll("\\R","\n"));
    }

    @Test
    public void testExecute_NextPageInput_MultiplePages() {
        // Arrange
        String input = "next\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in); // Redirect System.in to provide input

        // Redirect System.out to capture console output
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        // Mock BookRepository with more than one page of books
        List<Book> books = createBookList(10); // Create a list of 10 books
        BookRepository<Book> bookRepository = new BookRepository<>(books);

        // Act
        showStorageCommand.execute(bookRepository);

        // Assert
        // Check if the message "Already on the last page." is not present in the output
        assertEquals(false, outContent.toString().contains("Already on the last page."));
    }

//    @Test
//    public void testExecute_NextPage_CurrentPageNotLastPage() {
//        // Arrange
//        String input = "next\n";
//        InputStream in = new ByteArrayInputStream(input.getBytes());
//        System.setIn(in); // Redirect System.in to provide input
//
//        // Redirect System.out to capture console output
//        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
//        System.setOut(new PrintStream(outContent));
//
//        // Mock BookRepository with more than one page of books
//        List<Book> books = createBookList(10); // Create a list of 10 books
//        BookRepository<Book> bookRepository = new BookRepository<>(books);
//
//        // Act
//        showStorageCommand.execute(bookRepository);
//
//        // Assert
//        // Check if currentPage is incremented
//        String output = outContent.toString();
//        assertTrue(output.contains("Page 2"));
//    }
//
//    // Test for when currentPage is the last page
//    @Test
//    public void testExecute_NextPage_CurrentPageLastPage() {
//        // Arrange
//        String input = "next\n";
//        InputStream in = new ByteArrayInputStream(input.getBytes());
//        System.setIn(in); // Redirect System.in to provide input
//
//        // Redirect System.out to capture console output
//        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
//        System.setOut(new PrintStream(outContent));
//
//        // Mock BookRepository with more than one page of books
//        List<Book> books = createBookList(10); // Create a list of 10 books
//        BookRepository<Book> bookRepository = new BookRepository<>(books);
//
//        // Set currentPage to the last page
//        int totalPages = (int) Math.ceil((double) books.size() / 5); // Assuming pageSize = 5
//        int currentPage = totalPages - 1;
//
//        // Act
//        showStorageCommand.execute(bookRepository);
//
//        // Assert
//        // Check if the message "Already on the last page." is printed
//        assertTrue(outContent.toString().contains("Already on the last page."));
//    }


    // Helper method to create a list of books for testing
    private List<Book> createBookList(int numBooks) {
        List<Book> books = new ArrayList<>();
        for (int i = 0; i < numBooks; i++) {
            books.add(new Book("Title " + (i + 1), "Author " + (i + 1), 2022 + i, "Genre " + (i + 1), 10.0 * (i + 1)));
        }
        return books;
    }

}
