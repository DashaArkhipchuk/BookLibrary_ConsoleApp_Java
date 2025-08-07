import com.library.main.ConsoleShop;
import com.library.main.Initializer;
import org.junit.jupiter.api.Test;

import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class InitializerTest {
    @Test
    void testGetConsoleShop() {
        // Arrange
        Scanner scanner = new Scanner(System.in);
        Initializer initializer = new Initializer(scanner, null);

        // Act
        ConsoleShop consoleShop = initializer.getConsoleShop();

        // Assert
        assertNotNull(consoleShop);
        assertNotNull(consoleShop.getScanner());
        assertNotNull(consoleShop.getCommandContainer());
        assertNotNull(consoleShop.getStorage());
    }
}
