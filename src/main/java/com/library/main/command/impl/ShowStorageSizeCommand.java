package com.library.main.command.impl;

import com.library.main.book.entity.Book;
import com.library.main.book.persistence.impl.BookRepository;
import com.library.main.command.Command;

import java.util.List;
import java.util.Map;

public class ShowStorageSizeCommand implements Command {

    // Message description
    private final String description;

    public ShowStorageSizeCommand(String description) {
        this.description = description;
    }

    @Override
    public void execute(BookRepository<Book> storage, String... arguments) {
        System.out.println(description);
        System.out.println("Storage size: " + storage.getBookStorage().size());
    }

    @Override
    public String getDescription() {
        return description;
    }
}