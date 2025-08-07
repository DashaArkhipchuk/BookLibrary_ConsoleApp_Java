package com.library.main;

import com.library.main.book.entity.Book;
import com.library.main.book.persistence.impl.BookRepository;
import com.library.main.command.Command;

import java.util.*;

public class ConsoleShop {
    private final Scanner scanner;
    private final CommandContainer commandContainer;

    private BookRepository<Book> storage;

    public ConsoleShop(Scanner scanner, CommandContainer commandContainer, BookRepository<Book> storage) {
        this.scanner = scanner;
        this.commandContainer = commandContainer;
        this.storage = storage;
    }

    public Scanner getScanner() {
        return scanner;
    }

    public CommandContainer getCommandContainer() {
        return commandContainer;
    }

    public BookRepository<Book> getStorage() {
        return storage;
    }

    public void run() {

        while (true) {
            System.out.println("Enter a command:");
            String input = scanner.nextLine().trim().toLowerCase();

            String[] commandAndArgs = input.split(" ", 2); // Split input into command and arguments
            String commandName = commandAndArgs[0];
            String arguments = (commandAndArgs.length > 1 && !commandAndArgs[1].isEmpty()) ? commandAndArgs[1] : ""; // Extract arguments if provided

            Command command = commandContainer.getCommand(commandName);
            if (command != null) {
                command.execute(storage, arguments);
            } else {
                System.out.println("Unknown command. Please try again.");
            }
        }
    }
}
