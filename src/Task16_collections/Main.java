package Task16_collections;
public class Main {
    public static void main(String[] args) {
        BooksCatalog catalog = new BooksCatalog();

        Author author1 = new Author("John", "Doe");
        Author author2 = new Author("Jane", "Smith");

        Book book1 = new Book("Java Programming", "Programming", 29.99);
        Book book2 = new Book("Python Programming", "Programming", 24.99);
        Book book3 = new Book("Cooking 101", "Cooking", 19.99);

        catalog.findByAuthor(author1).add(book1);
        catalog.findByAuthor(author1).add(book2);
        catalog.findByAuthor(author2).add(book3);

        // Test findByAuthor
        System.out.println(catalog.findByAuthor(author1)); 

        // Test findAuthorsByBook
        System.out.println(catalog.findAuthorsByBook(book1)); // [John Doe]

        // Test getAllAuthors
        System.out.println(catalog.getAllAuthors()); // John Doe\nJane Smith\n

        // Test findBooksByGenre
        System.out.println(catalog.findBooksByGenre("Programming")); 

        // Test findAuthorsByBookTitle
        System.out.println(catalog.findAuthorsByBookTitle("Programming")); 
    }
}
