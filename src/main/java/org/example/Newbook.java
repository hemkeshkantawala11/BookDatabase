package org.example;


public class Newbook{
    String title;
    String author;
    double userRating;
    int reviews;
    double price;
    int year;
    String genre;

    public Newbook(String title, String author, double userRating, int reviews, double price, int year, String genre) {
        this.title = title;
        this.author = author;
        this.userRating = userRating;
        this.reviews = reviews;
        this.price = price;
        this.year = year;
        this.genre = genre;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public double getUserRating() {
        return userRating;
    }

    public int getReviews() {
        return reviews;
    }

    public double getPrice() {
        return price;
    }

    public int getYear() {
        return year;
    }

    public String getGenre() {
        return genre;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setUserRating(double userRating) {
        this.userRating = userRating;
    }

    public void setReviews(int reviews) {
        this.reviews = reviews;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void printDetails(Newbook book){
        System.out.println("Title: " + book.getTitle());
        System.out.println("Author: " + book.getAuthor());
        System.out.println("User Rating: " + book.getUserRating());
        System.out.println("Reviews: " + book.getReviews());
        System.out.println("Price: " + book.getPrice());
        System.out.println("Year: " + book.getYear());
        System.out.println("Genre: " + book.getGenre());
    }

    
}