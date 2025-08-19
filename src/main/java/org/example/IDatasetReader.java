package org.example;


import java.util.*;

public interface IDatasetReader {
    List<String> readFile(String filePath);
    List<Newbook> setBooks(String filePath);
}