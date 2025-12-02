package Task16_collections;
import java.util.*;
import java.util.regex.Pattern;

public class BooksCatalog {
    private TreeMap<Author, List<Book>> catalog;

    public BooksCatalog() {
        this.catalog = new TreeMap<>();
    }

    public BooksCatalog(Map<Author, List<Book>> existingCatalog) {
        if (existingCatalog == null) {
            throw new NullPointerException("Existing catalog cannot be null");
        }
        this.catalog = new TreeMap<>(existingCatalog);
    }

    public List<Book> findByAuthor(Author author) {
        if (author == null) {
            throw new NullPointerException("Author cannot be null");
        }
        return catalog.getOrDefault(author, null);
    }

    public List<Author> findAuthorsByBook(Book book) {
        if (book == null) {
            throw new NullPointerException("Book cannot be null");
        }
        List<Author> authors = new ArrayList<>();
        for (Map.Entry<Author, List<Book>> entry : catalog.entrySet()) {
            if (entry.getValue().contains(book)) {
                authors.add(entry.getKey());
            }
        }
        return authors.isEmpty() ? null : authors;
    }

    public String getAllAuthors() {
        StringBuilder result = new StringBuilder();
        for (Author author : catalog.keySet()) {
            result.append(author).append("\n");
        }
        return result.toString();
    }

    public Set<Book> findBooksByGenre(String pattern) {
        if (pattern == null) {
            throw new NullPointerException("Pattern cannot be null");
        }
        Set<Book> books = new TreeSet<>();
        Pattern regex = Pattern.compile(Pattern.quote(pattern), Pattern.CASE_INSENSITIVE);
        for (List<Book> bookList : catalog.values()) {
            for (Book book : bookList) {
                if (regex.matcher(book.getGenre()).find()) {
                    books.add(book);
                }
            }
        }
        return books.isEmpty() ? null : books;
    }

    public Map<Book, List<Author>> findAuthorsByBookTitle(String pattern) {
        if (pattern == null) {
            throw new NullPointerException("Pattern cannot be null");
        }
        Map<Book, List<Author>> result = new TreeMap<>();
        Pattern regex = Pattern.compile(Pattern.quote(pattern), Pattern.CASE_INSENSITIVE);
        for (Map.Entry<Author, List<Book>> entry : catalog.entrySet()) {
            for (Book book : entry.getValue()) {
                if (regex.matcher(book.getTitle()).find()) {
                    result.computeIfAbsent(book, k -> new ArrayList<>()).add(entry.getKey());
                }
            }
        }
        return result.isEmpty() ? null : result;
    }
}

