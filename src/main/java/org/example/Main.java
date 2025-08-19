package org.example;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        String filePath = "C:\\Users\\HEMKESH\\Desktop\\LLD\\Scaler\\Book\\src\\main\\java\\org\\example\\books.csv";

        IDatasetReader reader = new DatasetReader();
        List<Newbook> books = reader.setBooks(filePath);

        IBookService service = new BookService(books);

        System.out.println("Total books by Author Name: " + service.totalBooksByAuthor("Author Name"));




        while (true) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the below number to do particular task: ");
            System.out.println("1. Get total books by author");
            System.out.println("2. Get all authors");
            System.out.println("3. Get books by author");
            System.out.println("4. Get books by rating");
            System.out.println("5. Get prices by author");
            System.out.println("6. Exit");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter author name: ");
                    String authorName = sc.nextLine();
                    System.out.println("Total books by " + authorName + ": " + service.totalBooksByAuthor(authorName));
                    continue;
                case 2:
                    System.out.println("All authors:");
                    for (String author : service.getAllAuthors()) {
                        System.out.println(author);
                    }
                    continue;
                case 3:
                    System.out.print("Enter author name: ");
                    authorName = sc.nextLine();
                    System.out.println("Books by " + authorName + ":");
                    for (String title : service.getBooksByAuthor(authorName)) {
                        System.out.println(title);
                    }
                    continue;
                case 4:
                    System.out.print("Enter rating: ");
                    double rating = sc.nextDouble();
                    System.out.println("Books with rating " + rating + ":");
                    for (Newbook book : service.getBooksByRating(rating)) {
                        book.printDetails(book);
                    }
                    continue;

                case 5:
                    System.out.print("Enter author name: ");
                    authorName = sc.nextLine();
                    System.out.println("Prices of books by " + authorName + ":");
                    for (Map.Entry<String, Double> entry : service.getPricesByAuthor(authorName).entrySet()) {
                        System.out.println(entry.getKey() + " - $" + entry.getValue());
                    }
                    continue;
                case 6:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    continue;
            }
        }
    }
}