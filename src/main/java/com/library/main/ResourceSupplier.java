package com.library.main;

import com.library.main.book.entity.Book;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ResourceSupplier {

    private List<Book> products=new ArrayList<>();

    public List<Book> generateProducts() {
        products = new ArrayList<>();
        products.add(new Book("Title1","Author1",1991,"Genre1", 12.99));
        products.add(new Book("Title2","Author2",1992,"Genre2", 22.95));
        products.add(new Book("Title3","Author3",1993,"Genre3", 39.98));
        products.add(new Book("Title4","Author4",1994,"Genre4", 14.91));
        products.add(new Book("Title5","Author5",1995,"Genre5", 55.96));
        products.add(new Book("Title6","Author6",1996,"Genre6", 56.96));
        products.add(new Book("Title7","Author7",1997,"Genre7", 57.97));
        products.add(new Book("Title8","Author8",1998,"Genre8", 58.98));
        products.add(new Book("Title9","Author9",1999,"Genre9", 59.99));
        products.add(new Book("Title10","Author10",2000,"Genre10", 60.90));
        products.add(new Book("Title11","Author11",2001,"Genre11", 61.91));
        products.add(new Book("Title12","Author12",2002,"Genre12", 62.92));
        products.add(new Book("Title13","Author13",2003,"Genre13", 63.93));
        products.add(new Book("Title14","Author14",2004,"Genre14", 64.94));
        products.add(new Book("Title15","Author15",2005,"Genre15", 65.95));
        return products;
    }


    public List<Book> getProducts() {
        return products;
    }
}