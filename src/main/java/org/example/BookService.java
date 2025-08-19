package org.example;

import java.util.*;

public class BookService extends AbstractBookService {
    public BookService(List<Newbook> books) {
        super(books);
    }

    @Override
    public long totalBooksByAuthor(String author) {
        return books.stream().filter(b -> b.getAuthor().equalsIgnoreCase(author)).count();
    }

    @Override
    public Set<String> getAllAuthors() {
        Set<String> authors = new HashSet<>();
        for (Newbook b : books) {
            authors.add(b.getAuthor());
        }
        return authors;
    }

    @Override
    public List<String> getBooksByAuthor(String author) {
        List<String> titles = new ArrayList<>();
        for (Newbook b : books) {
            if (b.getAuthor().equalsIgnoreCase(author)) {
                titles.add(b.getTitle());
            }
        }
        return titles;
    }

    @Override
    public List<Newbook> getBooksByRating(double rating) {
        List<Newbook> result = new ArrayList<>();
        for (Newbook b : books) {
            if (b.getUserRating() == rating) {
                result.add(b);
            }
        }
        return result;
    }

    @Override
    public Map<String, Double> getPricesByAuthor(String author) {
        Map<String, Double> prices = new HashMap<>();
        for (Newbook b : books) {
            if (b.getAuthor().equalsIgnoreCase(author)) {
                prices.put(b.getTitle(), b.getPrice());
            }
        }
        return prices;
    }
}