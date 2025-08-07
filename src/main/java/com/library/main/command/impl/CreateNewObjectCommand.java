package com.library.main.command.impl;

import com.library.main.book.entity.Book;
import com.library.main.book.persistence.impl.BookRepository;
import com.library.main.command.Command;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class CreateNewObjectCommand implements Command {
    private final String description;

    public CreateNewObjectCommand(String description) {
        this.description = description;
    }

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public void execute(BookRepository<Book> storage, String... param) {
        System.out.println(description);
        Scanner scanner = new Scanner(System.in);
        System.out.println("To create a Book object with attributes \"Title\" \"Author\" \"publishYear\" \"Genre\" \"Price\" use the format: *title* *author* *publishYear* *genre* *price*");
        String attributes = scanner.nextLine();

        String[] split = Arrays.stream(attributes.split(" "))
                .map(String::trim)
                .toArray(String[]::new);

        try {
            if (split.length != 5) {
                throw new IllegalArgumentException("Invalid input format");
            }
            String title = (!split[0].isEmpty()) ? split[0] : "default";
            String author = (!split[1].isEmpty()) ? split[1] : "default";
            String genre = (!split[3].isEmpty()) ? split[3] : "default";
            int year = Integer.parseInt(split[2]);
            double price = Double.parseDouble(split[4]);

            Book b = new Book(title, author, year, genre,price);
            if (storage.getBookStorage().stream().anyMatch(existingBook -> existingBook.equals(b))) {
                System.out.println("You can't add a duplicate book. Try again");
                return;
            } else{

            storage.saveBook(b);
            }


            System.out.println("Book added successfully");

        } catch (Exception ex) {
            System.out.println("Errors occurred while adding a book");
        }
    }
}
