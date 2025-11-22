
public class Book {

    private final String title;
    private final String author;
    private final String isbn; // unique ID for book
    private int count;

    public Book(String title, String author, String isbn, int count) {
        if (title == null || title.isBlank() || author == null || author.isBlank()
                || isbn == null || isbn.isBlank() || count < 0) {
            throw new IllegalArgumentException("Invalid book data: title, author, and isbn cannot be empty, and count must be non-negative");
        }
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.count = count;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getCount() {
        return count;
    }

    public void reduceCount(int bookCount) {
        if (bookCount > 0 && count >= bookCount) {
            count -= bookCount;
        } else if (bookCount > count) {
            throw new IllegalArgumentException("Cannot reduce count: only " + count + " copies available");
        }
    }

    public void increaseCount(int bookCount) {
        if (bookCount < 0) {
            throw new IllegalArgumentException("Cannot increase count by a negative number");
        }
        count += bookCount;
    }

    public void displayInfo() {
        System.out.println("ISBN: " + isbn + " | Title: " + title + " | Author: " + author + " | Available: " + count);
    }

    @Override
    public String toString() {
        return String.format("Book{isbn='%s', title='%s', author='%s', count=%d}", isbn, title, author, count);
    }
}
