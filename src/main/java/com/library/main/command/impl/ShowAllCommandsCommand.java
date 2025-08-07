package com.library.main.command.impl;

import com.library.main.book.entity.Book;
import com.library.main.CommandContainer;
import com.library.main.book.persistence.impl.BookRepository;
import com.library.main.command.Command;

import java.util.List;
import java.util.Map;

public class ShowAllCommandsCommand implements Command {

    private final CommandContainer commandContainer;
    private final String description;

    public ShowAllCommandsCommand(CommandContainer commandContainer, String description) {
        this.commandContainer = commandContainer;
        this.description = description;
    }

    @Override
    public void execute(BookRepository<Book> storage, String... arguments) {
        System.out.println(description);

        // Retrieve all command names from the CommandContainer
        System.out.println("Available commands:");
        commandContainer.getAllCommandNames().forEach(System.out::println);

    }

    @Override
    public String getDescription() {
        return description;
    }
}