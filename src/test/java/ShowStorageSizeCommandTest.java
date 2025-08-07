import com.library.main.book.entity.Book;
import com.library.main.book.persistence.impl.BookRepository;
import com.library.main.command.impl.ShowStorageSizeCommand;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ShowStorageSizeCommandTest {
    @Test
    public void testExecute() {
        // Arrange
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));

        List<Book> books = new ArrayList<>();
        books.add(new Book("Title 1", "Author 1", 2022, "Genre 1", 10.0));
        books.add(new Book("Title 2", "Author 2", 2023, "Genre 2", 20.0));
        BookRepository<Book> bookRepository = new BookRepository<>(books);

        ShowStorageSizeCommand showStorageSizeCommand = new ShowStorageSizeCommand("Show storage size");

        // Act
        showStorageSizeCommand.execute(bookRepository);

        // Assert
        assertEquals("Show storage size\nStorage size: 2\n", outContent.toString().replaceAll("\\R","\n"));
    }

    // Test getDescription() method
    @Test
    public void testGetDescription() {
        // Arrange
        ShowStorageSizeCommand showStorageSizeCommand = new ShowStorageSizeCommand("Show storage size");

        // Act
        String description = showStorageSizeCommand.getDescription();

        // Assert
        assertEquals("Show storage size", description);
    }
}
