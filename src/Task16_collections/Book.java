package Task16_collections;


public class Book implements Comparable<Book> {
    private String title;
    private String genre;
    private double cost;

    public Book(String title, String genre, double cost) {
        if (title == null || genre == null) {
            throw new NullPointerException("Title and genre cannot be null");
        }
        this.title = title;
        this.genre = genre;
        this.cost = cost;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public double getCost() {
        return cost;
    }

    @Override
    public int compareTo(Book other) {
        int titleComparison = this.title.compareTo(other.title);
        if (titleComparison != 0) {
            return titleComparison;
        }
        return Double.compare(this.cost, other.cost);
    }

    @Override
    public String toString() {
        return title + " (" + genre + ", " + cost + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Book book = (Book) obj;
        return title.equals(book.title) && genre.equals(book.genre) && Double.compare(book.cost, cost) == 0;
    }

    @Override
    public int hashCode() {
        return title.hashCode() * 31 + genre.hashCode() * 31 + Double.hashCode(cost);
    }
}
