package org.example;


import java.util.*;
import java.io.*;

public class DatasetReader implements IDatasetReader {
    @Override
    public List<String> readFile(String filePath) {
        List<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                lines.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return lines;
    }

    @Override
    public List<Newbook> setBooks(String filePath) {
        List<Newbook> books = new ArrayList<>();
        List<String> lines = readFile(filePath);
        for (String line : lines) {
            String[] data = line.split(",");
            if(data[0].equals("Name")) continue;
            if (data.length == 7) {
                String title = data[0];
                String author = data[1];
                double userRating = Double.parseDouble(data[2]);
                int reviews = Integer.parseInt(data[3]);
                double price = Double.parseDouble(data[4]);
                int year = Integer.parseInt(data[5]);
                String genre = data[6];
                Newbook book = new Newbook(title, author, userRating, reviews, price, year, genre);
                books.add(book);
            }
        }
        return books;
    }
}