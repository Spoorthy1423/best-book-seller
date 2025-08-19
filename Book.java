import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Book {
    private String title;
    private String author;
    private double userRating;
    private int reviews;
    private int price;
    private int year;
    private String genre;

    public Book(String title, String author, double userRating, int reviews, int price, int year, String genre) {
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

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public double getUserRating() {
        return userRating;
    }

    public void setUserRating(double userRating) {
        this.userRating = userRating;
    }

    public int getReviews() {
        return reviews;
    }

    public void setReviews(int reviews) {
        this.reviews = reviews;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void printDetails(String indent) {
        System.out.println(indent + "Title: " + title);
        System.out.println(indent + "Author: " + author);
        System.out.println(indent + "User Rating: " + userRating);
        System.out.println(indent + "Reviews: " + reviews);
        System.out.println(indent + "Price: $" + price);
        System.out.println(indent + "Year: " + year);
        System.out.println(indent + "Genre: " + genre);
    }

    public void printDetails() {
        printDetails("");
    }
}
