
import java.util.Scanner;

public class Main {

    private static final Library library = new Library();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            while (true) {
                displayMenu();
                processUserChoice();
            }
        } finally {
            scanner.close();
        }
    }

    private static void displayMenu() {
        System.out.println("\n===== Library Book Management =====");
        System.out.println("1. Add Book");
        System.out.println("2. View All Books");
        System.out.println("3. Remove Book");
        System.out.println("4. Search Book by ISBN");
        System.out.println("5. Buy Book");
        System.out.println("6. Exit");
        System.out.print("Choose an option: ");
    }

    private static void processUserChoice() {
        try {
            if (!scanner.hasNextInt()) {
                System.out.println("\u26a0\ufe0f Invalid input! Please enter a number.\n");
                scanner.nextLine(); // clear invalid input
                return;
            }

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addBook();
                    break;

                case 2:
                    library.viewBooks();
                    break;

                case 3:
                    System.out.print("Enter ISBN of book to remove: ");
                    String removeIsbn = scanner.nextLine();
                    if (removeIsbn.isBlank()) {
                        System.out.println("\u26a0\ufe0f ISBN cannot be empty.\n");
                    } else {
                        library.removeBook(removeIsbn);
                    }
                    break;

                case 4:
                    System.out.print("Enter ISBN to search: ");
                    String searchIsbn = scanner.nextLine();
                    if (searchIsbn.isBlank()) {
                        System.out.println("\u26a0\ufe0f ISBN cannot be empty.\n");
                    } else {
                        library.searchBook(searchIsbn);
                    }
                    break;

                case 5:
                    buyBook();
                    break;

                case 6:
                    System.out.println("\ud83d\udc4b Exiting program...");
                    return;

                default:
                    System.out.println("\u26a0\ufe0f Invalid choice! Please select 1-6.\n");
            }
        } catch (Exception e) {
            System.out.println("\u274c Error: " + e.getMessage() + "\n");
            scanner.nextLine(); // clear invalid input
        }
    }

    private static void addBook() {
        try {
            System.out.print("Enter Book ISBN: ");
            String isbn = scanner.nextLine().trim();
            if (isbn.isBlank()) {
                System.out.println("\u26a0\ufe0f ISBN cannot be empty.\n");
                return;
            }

            System.out.print("Enter Book Title: ");
            String title = scanner.nextLine().trim();
            if (title.isBlank()) {
                System.out.println("\u26a0\ufe0f Title cannot be empty.\n");
                return;
            }

            System.out.print("Enter Book Author: ");
            String author = scanner.nextLine().trim();
            if (author.isBlank()) {
                System.out.println("\u26a0\ufe0f Author cannot be empty.\n");
                return;
            }

            System.out.print("Enter Number of Copies: ");
            if (!scanner.hasNextInt()) {
                System.out.println("\u26a0\ufe0f Invalid input! Please enter a valid number.\n");
                scanner.nextLine();
                return;
            }
            int count = scanner.nextInt();
            scanner.nextLine();

            if (count < 0) {
                System.out.println("\u26a0\ufe0f Copy count cannot be negative.\n");
                return;
            }

            Book newBook = new Book(title, author, isbn, count);
            library.addBook(newBook);
        } catch (IllegalArgumentException e) {
            System.out.println("\u26a0\ufe0f " + e.getMessage() + "\n");
        }
    }

    private static void buyBook() {
        try {
            System.out.print("Enter ISBN to buy: ");
            String buyIsbn = scanner.nextLine().trim();
            if (buyIsbn.isBlank()) {
                System.out.println("\u26a0\ufe0f ISBN cannot be empty.\n");
                return;
            }

            System.out.print("Enter number of copies you want: ");
            if (!scanner.hasNextInt()) {
                System.out.println("\u26a0\ufe0f Invalid input! Please enter a valid number.\n");
                scanner.nextLine();
                return;
            }
            int bookCount = scanner.nextInt();
            scanner.nextLine();

            library.buyBook(buyIsbn, bookCount);
        } catch (Exception e) {
            System.out.println("\u274c Error during purchase: " + e.getMessage() + "\n");
        }
    }
}
