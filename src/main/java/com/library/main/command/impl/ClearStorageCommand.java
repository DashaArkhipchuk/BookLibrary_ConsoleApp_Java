package com.library.main.command.impl;

import com.library.main.book.entity.Book;
import com.library.main.book.persistence.impl.BookRepository;
import com.library.main.command.Command;

import java.util.List;
import java.util.Map;

public class ClearStorageCommand implements Command {
    private final String description;

    public ClearStorageCommand(String description) {
        this.description = description;
    }
    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public void execute(BookRepository<Book> storage, String... param) {
        System.out.println(description);
        storage.getBookStorage().clear();
        storage.saveBooksToFile();
    }
}
