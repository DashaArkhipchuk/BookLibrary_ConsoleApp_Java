import com.library.main.CommandContainer;
import com.library.main.command.Command;
import com.library.main.command.impl.ClearStorageCommand;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CommandContainerTest {
    @Test
    public void testGetCommand() {
        // Arrange
        CommandContainer commandContainer = new CommandContainer();
        Command expectedCommand = new ClearStorageCommand("Clears storage");
        String commandName = "testCommand";
        commandContainer.put(commandName, expectedCommand);

        // Act
        Command actualCommand = commandContainer.getCommand(commandName);

        // Assert
        assertEquals(expectedCommand, actualCommand);
    }
}
