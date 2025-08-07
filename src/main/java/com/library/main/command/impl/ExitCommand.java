package com.library.main.command.impl;

import com.library.main.book.entity.Book;
import com.library.main.book.persistence.impl.BookRepository;
import com.library.main.command.Command;

import java.util.List;
import java.util.Map;

public class ExitCommand implements Command {
    private final String description;

    public ExitCommand(String description) {
        this.description = description;
    }

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public void execute(BookRepository<Book> storage, String... param) {
        System.out.println(description);
        System.exit(0);
    }
}
