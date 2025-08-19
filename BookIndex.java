import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

public class BookIndex {

    private final Map<String, List<Book>> authorToBooks;
    private final Map<Double, List<Book>> ratingToBooks;
    private final Map<String, String> normalizedAuthorToCanonical;

    public BookIndex(List<Book> dataset) {
        this.authorToBooks = new HashMap<>();
        this.ratingToBooks = new HashMap<>();
        this.normalizedAuthorToCanonical = new HashMap<>();

        for (Book book : dataset) {
            String normalizedAuthor = normalize(book.getAuthor());
            normalizedAuthorToCanonical.putIfAbsent(normalizedAuthor, book.getAuthor());

            authorToBooks.computeIfAbsent(normalizedAuthor, k -> new ArrayList<>()).add(book);
            ratingToBooks.computeIfAbsent(book.getUserRating(), k -> new ArrayList<>()).add(book);
        }
    }

    private String normalize(String value) {
        return value == null ? "" : value.trim().toLowerCase();
    }

    public long getTotalBooksByAuthor(String author) {
        return getBooksByAuthor(author).size();
    }

    public List<Book> getBooksByAuthor(String author) {
        String key = normalize(author);
        List<Book> books = authorToBooks.get(key);
        return books == null ? Collections.emptyList() : Collections.unmodifiableList(books);
    }

    public List<Book> getBooksByRating(double rating) {
        List<Book> books = ratingToBooks.get(rating);
        return books == null ? Collections.emptyList() : Collections.unmodifiableList(books);
    }

    public List<String> getAllAuthorsSorted() {
        List<String> authors = new ArrayList<>(new HashSet<>(normalizedAuthorToCanonical.values()));
        authors.sort(String.CASE_INSENSITIVE_ORDER);
        return Collections.unmodifiableList(authors);
    }
}


