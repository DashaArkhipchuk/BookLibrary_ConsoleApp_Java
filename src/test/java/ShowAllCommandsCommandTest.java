import com.library.main.CommandContainer;
import com.library.main.book.persistence.impl.BookRepository;
import com.library.main.command.impl.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ShowAllCommandsCommandTest {
    private CommandContainer commandContainer;
    private ShowAllCommandsCommand showAllCommandsCommand;
    private final ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();

    @BeforeEach
    public void setUp() {
        // Redirect System.out to capture printed messages
        System.setOut(new PrintStream(outputStreamCaptor));
    }

    @Test
    public void testExecute_PrintsAllCommands() {
        // Arrange
        commandContainer = new CommandContainer();
        commandContainer.put("createnewobject", new CreateNewObjectCommand("- Creates new object and adds in to storage"));
        commandContainer.put("showstoragesize", new ShowStorageSizeCommand("- Shows current size of a storage"));
        commandContainer.put("removeobject", new RemoveObjectCommand("- Removes object from storage by id"));
        commandContainer.put("clearstorage", new ClearStorageCommand("- Removes all objects from storage"));
        commandContainer.put("editobject", new EditObjectCommand( "- Edits object of the storage by id"));
        commandContainer.put("exit", new ExitCommand( "- Exits program"));
        showAllCommandsCommand=new ShowAllCommandsCommand(commandContainer, "Show all commands");

        // Act
        showAllCommandsCommand.execute(new BookRepository<>());

        // Assert
        String expectedOutput = "Show all commands\nAvailable commands:\nexit\nclearstorage\nshowstoragesize\neditobject\nremoveobject\ncreatenewobject\n";
        assertEquals(expectedOutput, outputStreamCaptor.toString().replaceAll("\\R","\n"));
    }

    @Test
    public void testGetDescription() {
        commandContainer = new CommandContainer();
        showAllCommandsCommand=new ShowAllCommandsCommand(commandContainer, "Show all commands");
        // Act
        String description = showAllCommandsCommand.getDescription();

        // Assert
        assertEquals("Show all commands", description);
    }
}
