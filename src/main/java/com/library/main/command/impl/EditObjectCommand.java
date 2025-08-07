package com.library.main.command.impl;

import com.library.main.book.entity.Book;
import com.library.main.book.persistence.impl.BookRepository;
import com.library.main.command.Command;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Consumer;

public class EditObjectCommand implements Command {
    private final String description;

    public EditObjectCommand(String description) {
        this.description = description;
    }

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public void execute(BookRepository<Book> storage, String... param) {
        Scanner scanner = new Scanner(System.in);
        System.out.println(description);

        if (param.length != 1 || param[0].isEmpty()) {
            System.out.println("Invalid argument format. Please provide a single book ID.");
            return;
        }

        int objectId;
        try {
            objectId = Integer.parseInt(param[0]);
        } catch (NumberFormatException e) {
            System.out.println("Invalid object ID format. Please provide a valid integer ID.");
            return;
        }

        if (objectId < 1 || objectId > storage.getBookStorage().size()) {
            System.out.println("Invalid object ID. Please provide a valid ID within the range of 1 to " + storage.getBookStorage().size() + ".");
            return;
        }


        Book objectToEdit=storage.findBook(objectId);

        Map<String, Consumer<Book>> fieldActions = new HashMap<>();
        fieldActions.put("title", book -> {
            System.out.println("Enter the new title:");
            book.setTitle(scanner.nextLine());
        });
        fieldActions.put("author", book -> {
            System.out.println("Enter the new author:");
            book.setAuthor(scanner.nextLine());
        });
        fieldActions.put("publish year", book -> {
            System.out.println("Enter the new year of publishing:");
            int newPublishYear;
            try {
                newPublishYear = Integer.parseInt(scanner.nextLine());
                book.setPublishYear(newPublishYear);
            } catch (NumberFormatException e) {
                System.out.println("Invalid year format. Please provide a valid integer.");
            }
        });
        fieldActions.put("genre", book -> {
            System.out.println("Enter the new genre:");
            book.setGenre(scanner.nextLine());
        });
        fieldActions.put("price", book -> {
            System.out.println("Enter the new price:");
            double newPrice;
            try {
                newPrice = Double.parseDouble(scanner.nextLine());
                book.setPrice(newPrice);
            } catch (NumberFormatException e) {
                System.out.println("Invalid price format. Please provide a valid double value.");
            }
        });

        System.out.println("Editing Object #" + objectId + ":");
        System.out.println("Title: " + objectToEdit.getTitle());
        System.out.println("Author: " + objectToEdit.getAuthor());
        System.out.println("Publish year: " + objectToEdit.getPublishYear());
        System.out.println("Genre: " + objectToEdit.getGenre());
        System.out.println("Price: " + objectToEdit.getPrice());
        System.out.println("Choose the field name you want to edit:");

        String field = scanner.nextLine().trim().toLowerCase();
        Consumer<Book> editAction = fieldActions.get(field);
        if (editAction != null) {
            editAction.accept(objectToEdit);
            storage.saveBooksToFile();
            System.out.println("Object #" + objectId + " successfully edited.");
        } else {
            System.out.println("Invalid field name. Provide a valid name");
        }

    }

}
