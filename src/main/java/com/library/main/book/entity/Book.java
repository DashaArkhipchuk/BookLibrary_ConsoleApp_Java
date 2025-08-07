package com.library.main.book.entity;

import java.io.Serializable;
import java.time.Year;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;


public class Book implements Serializable {
    private String title;
    private String author;
    private int publishYear;
    private String genre;
    private Double price;

    public Book(String title, String author, int publishYear, String genre, Double price) {
        this.title = title;
        this.author = author;
        this.publishYear = publishYear;
        this.genre = genre;
        this.price = price;

    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return publishYear == book.publishYear && Objects.equals(title, book.title) && Objects.equals(author, book.author) && Objects.equals(genre, book.genre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, author, publishYear, genre);
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
       this.author=author;
    }

    public int getPublishYear() {
        return publishYear;
    }

    public void setPublishYear(int publishYear) {
        if (publishYear>0 &&publishYear< Year.now().getValue()){
            this.publishYear = publishYear;
        }
        else{
            System.out.println("Invalid value");
        }
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Book{ " +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", publishYear=" + publishYear +
                ", genre='" + genre + '\'' +
                ", price='" + price + '\'' +
                " }";
    }
}
