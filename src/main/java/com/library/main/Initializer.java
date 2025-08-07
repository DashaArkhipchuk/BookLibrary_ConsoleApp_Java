package com.library.main;

import com.library.main.book.entity.Book;
import com.library.main.book.persistence.impl.BookRepository;
import com.library.main.command.impl.*;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Initializer {
    private final Scanner scanner;
    private final ResourceSupplier resourceSupplier;

    public Initializer(Scanner scanner, ResourceSupplier resourceSupplier) {
        this.scanner = scanner;
        this.resourceSupplier = resourceSupplier;
    }

    public ConsoleShop getConsoleShop() {
        CommandContainer commandContainer = new CommandContainer();

        commandContainer.put("showallcommands", new ShowAllCommandsCommand(commandContainer, "- Shows all available commands"));
        commandContainer.put("showstorage", new ShowStorageCommand("- Shows what is in storage", scanner));
        commandContainer.put("createnewobject", new CreateNewObjectCommand("- Creates new object and adds in to storage"));
        commandContainer.put("showstoragesize", new ShowStorageSizeCommand("- Shows current size of a storage"));
        commandContainer.put("removeobject", new RemoveObjectCommand("- Removes object from storage by id"));
        commandContainer.put("clearstorage", new ClearStorageCommand("- Removes all objects from storage"));
        commandContainer.put("editobject", new EditObjectCommand( "- Edits object of the storage by id"));
        commandContainer.put("exit", new ExitCommand( "- Exits program"));

        BookRepository repository = new BookRepository();

        return new ConsoleShop(scanner, commandContainer, repository);
    }
}
