package org.example;

import java.util.*;

public abstract class AbstractBookService implements IBookService {
    protected List<Newbook> books;

    public AbstractBookService(List<Newbook> books) {
        this.books = books;
    }
}