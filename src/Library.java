
import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        if (book == null) {
            System.out.println("⚠️ Cannot add null book\n");
            return;
        }
        // Check if book with same ISBN already exists
        if (findBook(book.getIsbn()) != null) {
            System.out.println("⚠️ Book with ISBN " + book.getIsbn() + " already exists!\n");
            return;
        }
        books.add(book);
        System.out.println("✅ Book added successfully!\n");
    }

    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available in the library.\n");
            return;
        }

        System.out.println("\n📚 Book List:");
        for (Book book : books) {
            book.displayInfo();
        }
        System.out.println();
    }

    public void removeBook(String isbn) {
        Book book = findBook(isbn);
        if (book != null) {
            books.remove(book);
            System.out.println("🗑️ Book removed successfully!\n");
        } else {
            System.out.println("⚠️ No book found with ISBN: " + isbn + "\n");
        }
    }

    private Book findBook(String isbn) {
        if (isbn == null || isbn.isBlank()) {
            return null;
        }
        for (Book book : books) {
            if (book.getIsbn().equalsIgnoreCase(isbn)) {
                return book;
            }
        }
        return null;
    }

    public void searchBook(String isbn) {
        Book book = findBook(isbn);
        if (book != null) {
            System.out.println("\n📖 Book Found:");
            book.displayInfo();
            System.out.println();
        } else {
            System.out.println("⚠️ No book found with ISBN: " + isbn + "\n");
        }
    }

    // 🛒 Buy Book (reduce count)
    public void buyBook(String isbn, int bookCount) {
        if (bookCount <= 0) {
            System.out.println("⚠️ Invalid quantity: must be at least 1\n");
            return;
        }

        Book book = findBook(isbn);
        if (book != null) {
            if (book.getCount() >= bookCount) {
                book.reduceCount(bookCount);
                System.out.println("✅ You bought " + bookCount + " copy of \"" + book.getTitle() + "\"");
                System.out.println("📦 Remaining stock: " + book.getCount() + "\n");
            } else {
                System.out.println("❌ Insufficient stock! Only " + book.getCount() + " copies available for \"" + book.getTitle() + "\".\n");
            }
        } else {
            System.out.println("⚠️ No book found with ISBN: " + isbn + "\n");
        }
    }
}
