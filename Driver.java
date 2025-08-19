
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Driver {

    public static void main(String[] args) {
        List<Book> dataset = DatasetReader.readDataset("bestsellers with categories.csv");
        BookIndex index = new BookIndex(dataset);
        Scanner scanner = new Scanner(System.in);

        System.out.println("----------------------------------------------------");
        System.out.println("      Amazon Bestselling Books Analyzer");
        System.out.println("----------------------------------------------------");

        System.out.print("\n1. Enter author's name to find the total number of books: ");
        String authorForTotalBooks = scanner.nextLine();
        System.out.println("\n   Total books by " + authorForTotalBooks + ": " + index.getTotalBooksByAuthor(authorForTotalBooks));
        System.out.println("----------------------------------------------------");

        System.out.println("\n2. All authors in the dataset:");
        printAllAuthors(index);
        System.out.println("\n----------------------------------------------------");

        System.out.print("\n3. Enter author's name to find their books: ");
        String authorForBooks = scanner.nextLine();
        System.out.println("\n   Books by " + authorForBooks + ":");
        List<String> booksByAuthor = index.getBooksByAuthor(authorForBooks)
                .stream()
                .map(Book::getTitle)
                .collect(Collectors.toList());
        if (booksByAuthor.isEmpty()) {
            System.out.println("      No books found for this author.");
        } else {
            booksByAuthor.forEach(title -> System.out.println("      - " + title));
        }
        System.out.println("----------------------------------------------------");

        System.out.print("\n4. Enter user rating to find books (e.g., 4.8): ");
        double rating = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("\n   Books with user rating " + rating + ":");
        List<Book> booksByRating = index.getBooksByRating(rating);
        if (booksByRating.isEmpty()) {
            System.out.println("      No books found with this rating.");
        } else {
            for (int i = 0; i < booksByRating.size(); i++) {
                System.out.println("\n   Book " + (i + 1) + ":");
                booksByRating.get(i).printDetails("      ");
            }
        }
        System.out.println("----------------------------------------------------");

        System.out.print("\n5. Enter author's name to find the price of their books: ");
        String authorForPrice = scanner.nextLine();
        System.out.println("\n   Price of books by " + authorForPrice + ":");
        index.getBooksByAuthor(authorForPrice)
                .forEach(book -> System.out.println(book.getTitle() + ": $" + book.getPrice()));
        System.out.println("----------------------------------------------------");

        scanner.close();
    }

    private static void printAllAuthors(BookIndex index) {
        index.getAllAuthorsSorted().forEach(System.out::println);
    }
}
