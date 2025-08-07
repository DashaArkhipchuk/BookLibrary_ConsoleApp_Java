import com.library.main.CommandContainer;
import com.library.main.ConsoleShop;
import com.library.main.book.entity.Book;
import com.library.main.book.persistence.impl.BookRepository;
import com.library.main.command.Command;
import com.library.main.command.impl.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

public class ConsoleShopTest {
    private ConsoleShop consoleShop;
    private CommandContainer commandContainer;
    private BookRepository<Book> storage;
    private Scanner scanner;

    @Test
    void testConstructor() {
        // Arrange
        Scanner scanner = new Scanner(System.in);
        CommandContainer commandContainer = new CommandContainer();
        BookRepository<Book> storage = new BookRepository<>();

        // Act
        ConsoleShop consoleShop = new ConsoleShop(scanner, commandContainer, storage);

        // Assert
        assertNotNull(consoleShop);
        assertEquals(scanner, consoleShop.getScanner());
        assertEquals(commandContainer, consoleShop.getCommandContainer());
        assertEquals(storage, consoleShop.getStorage());
    }


}
