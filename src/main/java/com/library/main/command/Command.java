package com.library.main.command;

import com.library.main.book.entity.Book;
import com.library.main.book.persistence.impl.BookRepository;

import java.util.List;
import java.util.Map;

public interface Command {
        void execute(BookRepository<Book> storage, String... param);
        String getDescription();
}
