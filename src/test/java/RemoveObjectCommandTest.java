import com.library.main.book.entity.Book;
import com.library.main.book.persistence.impl.BookRepository;
import com.library.main.command.impl.RemoveObjectCommand;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RemoveObjectCommandTest {
    private final ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();
    private final PrintStream standardOut = System.out;

    @BeforeEach
    public void setUp() {
        System.setOut(new PrintStream(outputStreamCaptor));
    }

    @Test
    public void testExecute_ValidInput() {
        // Arrange
        List<Book> books = new ArrayList<>();
        Book book = new Book("Title", "Author", 2022, "Genre", 19.99);
        books.add(book);
        BookRepository<Book> bookRepository = new BookRepository<>(books);
        RemoveObjectCommand removeObjectCommand = new RemoveObjectCommand("Remove a Book");

        // Act
        removeObjectCommand.execute(bookRepository, "1");

        // Assert
        assertEquals(0, bookRepository.getBookStorage().size());
        assertEquals("Remove a Book\nBook #1 removed successfully.\n", outputStreamCaptor.toString().replaceAll("\\R", "\n"));
    }

    @Test
    public void testExecute_InvalidInput() {
        // Arrange
        List<Book> books = new ArrayList<>();
        BookRepository<Book> bookRepository = new BookRepository<>(books);
        RemoveObjectCommand removeObjectCommand = new RemoveObjectCommand("Remove a Book");

        // Act
        removeObjectCommand.execute(bookRepository, "");

        // Assert
        assertEquals(0, bookRepository.getBookStorage().size());
        assertEquals("Remove a Book\nInvalid argument format. Please provide a single book ID.\n", outputStreamCaptor.toString().replaceAll("\\R", "\n"));
    }

    @Test
    public void testExecute_OutOfRangeInput() {
        // Arrange
        List<Book> books = new ArrayList<>();
        Book book = new Book("Title", "Author", 2022, "Genre", 19.99);
        books.add(book);
        BookRepository<Book> bookRepository = new BookRepository<>(books);
        RemoveObjectCommand removeObjectCommand = new RemoveObjectCommand("Remove a Book");

        // Act
        removeObjectCommand.execute(bookRepository, "2");

        // Assert
        assertEquals(1, bookRepository.getBookStorage().size());
        assertEquals("Remove a Book\nInvalid book ID. Please provide a valid ID within the range.\n", outputStreamCaptor.toString().replaceAll("\\R", "\n"));
    }

    @Test
    public void testGetDescription() {
        // Arrange
        String expectedDescription = "Remove a Book";
        RemoveObjectCommand removeObjectCommand = new RemoveObjectCommand(expectedDescription);

        // Act
        String actualDescription = removeObjectCommand.getDescription();

        // Assert
        assertEquals(expectedDescription, actualDescription);
    }

    @Test
    public void testExecute_InvalidArgumentFormat() {
        // Arrange
        BookRepository<Book> bookRepository = new BookRepository<>();
        RemoveObjectCommand removeObjectCommand = new RemoveObjectCommand("Remove a Book");

        ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStreamCaptor));

        // Act
        removeObjectCommand.execute(bookRepository, "");

        // Assert
        // Check if the error message is printed
        assertEquals("Remove a Book\nInvalid argument format. Please provide a single book ID.\n", outputStreamCaptor.toString().replaceAll("\\R", "\n"));
    }


    @Test
    public void testExecute_InvalidBookID() {
        // Arrange
        BookRepository<Book> bookRepository = new BookRepository<>();
        RemoveObjectCommand removeObjectCommand = new RemoveObjectCommand("Remove a Book");

        // Act
        removeObjectCommand.execute(bookRepository, "0");

        // Assert
        // Check if the error message is printed
        assertEquals("Remove a Book\nInvalid book ID. Please provide a valid ID within the range.\n", outputStreamCaptor.toString().replaceAll("\\R", "\n"));
    }

    @Test
    public void testExecute_InvalidNumberFormat() {
        // Arrange
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        List<Book> bookList=new ArrayList<>();
        Book book = new Book("Title 1", "Author 1", 2022, "Genre 1", 10.0);
        bookList.add(book);
        BookRepository<Book> bookRepository = new BookRepository<>(bookList);
        RemoveObjectCommand removeObjectCommand = new RemoveObjectCommand("Remove object");

        // Act
        removeObjectCommand.execute(bookRepository, "abc");

        // Assert
        assertEquals("Remove object\nInvalid argument format. Please provide a valid integer.\n", outContent.toString().replaceAll("\\R","\n"));
        assertEquals(1, bookRepository.getBookStorage().size()); // Ensure book storage remains unchanged
    }
}
