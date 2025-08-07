import com.library.main.book.entity.Book;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BookTest {
    @Test
    public void shouldTetsBookInitialization() {
        // Arrange
        String title = "Title";
        String author = "Author";
        int publishYear = 2022;
        String genre = "Genre";
        Double price = 20.0;

        // Act
        Book book = new Book(title, author, publishYear, genre, price);

        // Assert
        assertNotNull(book);
        assertEquals(title, book.getTitle());
        assertEquals(author, book.getAuthor());
        assertEquals(publishYear, book.getPublishYear());
        assertEquals(genre, book.getGenre());
        assertEquals(price, book.getPrice());
    }

    @Test
    public void shouldSetPublishYear_InvalidValue() {
        // Arrange
        Book book = new Book("Title", "Author", 2022, "Genre", 20.0);

        // Act & Assert
        assertDoesNotThrow(() -> book.setPublishYear(2023));
        assertEquals(2023, book.getPublishYear());
        assertDoesNotThrow(() -> book.setPublishYear(0)); // Invalid value, should not change
        assertEquals(2023, book.getPublishYear()); // Should remain unchanged
    }

    @Test
    public void shouldTestEqualsAndHashCode() {
        // Arrange
        Book book1 = new Book("Title", "Author", 2022, "Genre", 20.0);
        Book book2 = new Book("Title", "Author", 2022, "Genre", 20.0);
        Book book3 = new Book("Different Title", "Author", 2022, "Genre", 20.0);

        // Act & Assert
        assertEquals(book1, book2);
        assertNotEquals(book1, book3);
        assertEquals(book1.hashCode(), book2.hashCode());
        assertNotEquals(book1.hashCode(), book3.hashCode());
    }

    @Test
    public void shouldTestToString() {
        // Arrange
        Book book = new Book("Title", "Author", 2022, "Genre", 20.0);

        // Act
        String expectedString = "Book{ title='Title', author='Author', publishYear=2022, genre='Genre', price='20.0' }";

        // Assert
        assertEquals(expectedString, book.toString());
    }

    @Test
    public void shouldSetPrice() {
        // Arrange
        Book book = new Book("Title", "Author", 2022, "Genre", 20.0);

        // Act
        book.setPrice(25.0);

        // Assert
        assertEquals(25.0, book.getPrice());
    }

    @Test
    public void shouldSetGenre() {
        // Arrange
        Book book = new Book("Title", "Author", 2022, "Genre", 20.0);

        // Act
        book.setGenre("New Genre");

        // Assert
        assertEquals("New Genre", book.getGenre());
    }

    @Test
    public void shouldSetAuthor() {
        // Arrange
        Book book = new Book("Title", "Author", 2022, "Genre", 20.0);

        // Act
        book.setAuthor("New Author");

        // Assert
        assertEquals("New Author", book.getAuthor());
    }

    @Test
    public void shouldSetTitle() {
        // Arrange
        Book book = new Book("Title", "Author", 2022, "Genre", 20.0);

        // Act
        book.setTitle("New Title");

        // Assert
        assertEquals("New Title", book.getTitle());
    }
}
