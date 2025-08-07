package com.library.main.command.impl;

import com.library.main.book.entity.Book;
import com.library.main.book.persistence.impl.BookRepository;
import com.library.main.command.Command;

import java.util.List;
import java.util.Map;

public class RemoveObjectCommand implements Command {
    private final String description;

    public RemoveObjectCommand(String description) {
        this.description = description;
    }

    @Override
    public void execute(BookRepository<Book> storage, String... arguments) {
        System.out.println(description);

        if (arguments.length != 1 || arguments[0].isEmpty()) {
            System.out.println("Invalid argument format. Please provide a single book ID.");
            return;
        }

        try {
            int objectId = Integer.parseInt(arguments[0]);
            if (objectId >= 1 && objectId <= storage.getBookStorage().size()) {

                Book bookToRemove = storage.getBookStorage().stream().skip(objectId - 1).findFirst().orElse(null);
                if (bookToRemove != null) {
                    storage.getBookStorage().remove(bookToRemove);
                    storage.saveBooksToFile();
                    System.out.println("Book #" + objectId + " removed successfully.");
                }
            } else {
                System.out.println("Invalid book ID. Please provide a valid ID within the range.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid argument format. Please provide a valid integer.");
        }
    }

    @Override
    public String getDescription() {
        return description;
    }
}
