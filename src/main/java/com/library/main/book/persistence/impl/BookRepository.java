package com.library.main.book.persistence.impl;

import com.library.main.book.entity.Book;
import com.library.main.book.persistence.GenericRepository;

import java.io.*;
import java.util.*;

public class BookRepository<Book> implements GenericRepository<Book> {
    private final String FILE_NAME = "books.txt";
    private List<Book> bookStorage;

    public List<Book> getBookStorage() {
        return bookStorage;
    }

    public void setBookStorage(List<Book> bookStorage) {
        this.bookStorage = bookStorage;
    }

    public BookRepository() {
        bookStorage = new ArrayList<Book>();
        loadBooksFromFile();
    }

    public BookRepository(List<Book> books) {
        bookStorage = books;
        saveBooksToFile();
    }


    @Override
    public Book saveBook(Book book) {
        try {
            bookStorage.add(book);
            saveBooksToFile();
            return book;

        } catch (Exception ex) {
            return null;
        }
    }

    @Override
    public Book findBook(long id) {
        Optional<Book> optionalBook = bookStorage.stream()
                .filter(book -> book instanceof com.library.main.book.entity.Book)
                .skip(id - 1)
                .findFirst();
        return optionalBook.orElse(null);
    }

    @Override
    public List<Book> findAll() {
        return bookStorage;
    }

    public void loadBooksFromFile() {

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            bookStorage = (List<Book>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
        }
    }

    public void saveBooksToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(bookStorage);
            oos.flush();
            oos.close();
        } catch (IOException e) {

        }
    }

}