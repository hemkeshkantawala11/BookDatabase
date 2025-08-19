package org.example;



import java.util.*;

public interface IBookService {
    long totalBooksByAuthor(String author);
    Set<String> getAllAuthors();
    List<String> getBooksByAuthor(String author);
    List<Newbook> getBooksByRating(double rating);
    Map<String, Double> getPricesByAuthor(String author);
}