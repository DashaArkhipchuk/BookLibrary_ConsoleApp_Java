package com.library.main.command.impl;

import com.library.main.book.entity.Book;
import com.library.main.book.persistence.impl.BookRepository;
import com.library.main.command.Command;

import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.IntStream;

public class ShowStorageCommand implements Command {

    // Message description
    private final String description;
    private final Scanner scanner;

    public ShowStorageCommand(String description, Scanner scanner) {
        this.description = description;
        this.scanner=scanner;
    }

    @Override
    public void execute(BookRepository<Book> storage, String... arguments) {
        System.out.println(description);

        List<Book> bookStorage = storage.getBookStorage();
        if (!bookStorage.isEmpty()) {
            final int pageSize = 5;
            int totalPages = (int) Math.ceil((double) bookStorage.size() / pageSize);
            int currentPage = 0;

            while (true) {
                int startIndex = currentPage * pageSize;
                int endIndex = Math.min(startIndex + pageSize, bookStorage.size());

                IntStream.range(startIndex, endIndex)
                        .forEach(i -> System.out.println((i + 1) + ". " + bookStorage.get(i).toString()));

                System.out.println("Page " + (currentPage + 1) + " of " + totalPages);
                System.out.println("Total books: " + bookStorage.size());
                System.out.println("Books shown: " + (endIndex - startIndex));

                if (totalPages > 1) {
                    System.out.println("Type 'next' for the next page or 'close' to exit:");
                    String input = scanner.nextLine().trim();
                    if (input.equalsIgnoreCase("next")) {
                        if (currentPage < totalPages - 1) {
                            currentPage++;
                        } else {
                            System.out.println("Already on the last page.");
                        }
                    } else if (input.equalsIgnoreCase("close")) {
                        break;
                    } else {
                        System.out.println("Invalid input. Type 'next' or 'close'.");
                    }
                } else {
                    System.out.println("Only one page available. Type 'close' to exit:");
                    String input = scanner.nextLine().trim();
                    if (input.equalsIgnoreCase("close")) {
                        break;
                    } else {
                        System.out.println("Invalid input. Type 'close'.");
                    }
                }
            }
        } else {
            System.out.println("Storage is empty.");
        }
    }

    @Override
    public String getDescription() {
        return description;
    }
}