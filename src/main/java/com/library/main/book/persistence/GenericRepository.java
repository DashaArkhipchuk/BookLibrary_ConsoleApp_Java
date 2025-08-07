package com.library.main.book.persistence;

import java.util.List;
import java.util.Map;

public interface GenericRepository<T> {

        T saveBook(T book);

        T findBook(long id);

        List<T> findAll();

}
