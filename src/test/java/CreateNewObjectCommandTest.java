import com.library.main.book.entity.Book;
import com.library.main.book.persistence.impl.BookRepository;
import com.library.main.command.impl.CreateNewObjectCommand;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CreateNewObjectCommandTest {
    private BookRepository<Book> bookRepository;
    private CreateNewObjectCommand createNewObjectCommand;


    @BeforeEach
    public void setUp() {
        bookRepository = new BookRepository<>();
        createNewObjectCommand = new CreateNewObjectCommand("Create a new Book");
        // Clear book storage before each test
        bookRepository.getBookStorage().clear();

        createNewObjectCommand = new CreateNewObjectCommand("Create a new Book");
    }

    @Test
    public void testGetDescription() {
        // Arrange
        String expectedDescription = "Create a new Book";

        // Act
        String actualDescription = createNewObjectCommand.getDescription();

        // Assert
        assertEquals(expectedDescription, actualDescription);
    }

    @Test
    public void shouldTestExecute_CreatesBookSuccessfully() {
        // Arrange
        String input = "Title Author 2022 Genre 20.0"; // Input for creating a book
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in); // Redirect System.in to provide input
        CreateNewObjectCommand createNewObjectCommand = new CreateNewObjectCommand("Create a new Book");


        // Act
        createNewObjectCommand.execute(bookRepository);

        // Assert
        List<Book> bookStorage = bookRepository.getBookStorage();
        assertEquals(1, bookStorage.size());
    }

    @Test
    public void shouldTestExecute_HandleDuplicateBook() {
        // Arrange
        String input = "Title Author 2022 Genre 20.0"; // Input for creating a book
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in); // Redirect System.in to provide input
        CreateNewObjectCommand createNewObjectCommand = new CreateNewObjectCommand("Create a new Book");

        // Create a real instance of BookRepository with an existing book
        Book existingBook = new Book("Title", "Author", 2022, "Genre", 20.0);
        bookRepository.saveBook(existingBook);

        // Act
        createNewObjectCommand.execute(bookRepository);

        // Assert
        List<Book> bookStorage = bookRepository.getBookStorage();
        assertEquals(1, bookStorage.size());
    }

    @Test
    public void shouldTestExecute_HandleInvalidInput() {
        // Arrange
        String input = "Invalid Input"; // Invalid input format
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in); // Redirect System.in to provide input
        CreateNewObjectCommand createNewObjectCommand = new CreateNewObjectCommand("Create a new Book");

        // Act
        createNewObjectCommand.execute(bookRepository);

        // Assert
        List<Book> bookStorage = bookRepository.getBookStorage();
        assertTrue(bookStorage.isEmpty()); // Verifies that no book is added to the storage
    }
}
