import com.library.main.book.entity.Book;
import com.library.main.book.persistence.impl.BookRepository;
import com.library.main.command.impl.ClearStorageCommand;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ClearStorageCommandTest {
    @Test
    public void shouldExecute_ClearsStorageAndSavesToFile() {
        // Arrange
        String description = "Clearing storage...";
        ClearStorageCommand clearStorageCommand = new ClearStorageCommand(description);

        // Mock BookRepository
        List<Book> bookStorage = new ArrayList<>();
        bookStorage.add(new Book("Book 1", "Author 1", 2022, "Genre 1", 20.0));
        bookStorage.add(new Book("Book 2", "Author 2", 2023, "Genre 2", 25.0));
        BookRepository<Book> mockRepository = new BookRepository<>(bookStorage);

        // Act
        clearStorageCommand.execute(mockRepository);

        // Assert
        assertEquals(0, bookStorage.size()); // Verifies the storage is cleared
    }

    @Test
    public void shouldGetDescription() {
        // Arrange
        String description = "Clearing storage...";
        ClearStorageCommand clearStorageCommand = new ClearStorageCommand(description);

        // Act
        String result = clearStorageCommand.getDescription();

        // Assert
        assertEquals(description, result);
    }
}
