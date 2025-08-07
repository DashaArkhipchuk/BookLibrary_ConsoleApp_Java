import com.library.main.book.entity.Book;
import com.library.main.book.persistence.impl.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class BookRepositoryTest {
    private BookRepository<Book> bookRepository;
    private final String FILE_NAME = "test_books.txt";

    @BeforeEach
    public void setUp() {
        // Delete the test file if it exists
        File file = new File(FILE_NAME);
        if (file.exists()) {
            file.delete();
        }

        // Initialize BookRepository with an empty list
        bookRepository = new BookRepository<>(new ArrayList<>());
    }

    @Test
    public void shouldSaveBook() {
        Book book = new Book("Test Book", "Test Author", 2022, "Test Genre", 115.59);
        Book savedBook = bookRepository.saveBook(book);
        assertNotNull(savedBook);
        assertEquals(1, bookRepository.getBookStorage().size());
        assertTrue(bookRepository.getBookStorage().contains(book));
    }

    @Test
    public void shouldFindBook() {
        Book book = new Book("Test Book", "Test Author", 2022, "Test Genre", 115.59);
        bookRepository.saveBook(book);
        Book foundBook = bookRepository.findBook(1);
        assertNotNull(foundBook);
        assertEquals(book, foundBook);
    }

    @Test
    public void shouldFindBook_NotFound() {
        Book foundBook = bookRepository.findBook(1);
        assertNull(foundBook);
    }

    @Test
    public void shouldFindAll() {
        List<Book> books = new ArrayList<>();
        books.add(new Book("Book 1", "Author 1", 2020, "Genre 1",115.59));
        books.add(new Book("Book 2", "Author 2", 2021, "Genre 2",115.59));
        books.add(new Book("Book 3", "Author 3", 2022, "Genre 3",115.59));

        bookRepository.setBookStorage(books);

        List<Book> allBooks = bookRepository.findAll();
        assertNotNull(allBooks);
        assertEquals(3, allBooks.size());
        assertTrue(allBooks.containsAll(books));
    }

@Test
    public void shouldSaveBooksToFile() {

        Book book = new Book("Test Book", "Test Author", 2022, "Test Genre",115.59);
        bookRepository.saveBook(book);
        bookRepository.saveBooksToFile();
        File file = new File(FILE_NAME);
        assertNotNull(file);
    }


    @Test
    public void shouldLoadBooksFromFile() {
        Book book = new Book("Test Book", "Test Author", 2022, "Test Genre",115.59);
        bookRepository.saveBook(book);
        bookRepository.saveBooksToFile();
        bookRepository.loadBooksFromFile();
        assertEquals(1, bookRepository.getBookStorage().size());
        assertTrue(bookRepository.getBookStorage().contains(book));
    }

    @Test
    public void shouldConstructorWithoutParameters() {
        // Attempt to initialize BookRepository without any books in the file
        BookRepository<Book> bookRepository = new BookRepository<>();

        // Verify that the bookStorage list is initialized and empty
        assertNotNull(bookRepository.getBookStorage());
        assertTrue(bookRepository.getBookStorage().isEmpty());
    }

    @Test
    public void shouldLoadBooksFromFile_ExceptionHandling() {
        // Attempt to initialize BookRepository with a file that doesn't exist
        BookRepository<Book> bookRepository = new BookRepository<>();

        // Verify that bookStorage list is empty due to exception
        assertNotNull(bookRepository.getBookStorage());
        assertTrue(bookRepository.getBookStorage().isEmpty());
    }

    @Test
    public void shouldSaveBook_ExceptionCaught() {
        // Arrange
        BookRepository<Book> bookRepository = new BookRepository<>();
        // Create a mock implementation of saveBooksToFile that throws IOException
        bookRepository = new BookRepository<Book>() {
            @Override
            public void saveBooksToFile() {
                throw new RuntimeException("Failed to save books to file");
            }
        };
        Book book = new Book("Test Book", "Test Author", 2022, "Test Genre", 155.59);

        // Act
        Book savedBook = bookRepository.saveBook(book);

        // Assert
        assertNull(savedBook);
    }

}
