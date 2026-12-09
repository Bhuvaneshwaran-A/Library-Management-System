import java.util.List;
import java.util.Scanner;

/**
 * Console menu for the Library Management System.
 */
public class Main {
    private static final Library library = new Library();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        seedSampleData();
        System.out.println("=== Library Management System ===");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter choice: ");
            switch (choice) {
                case 1 -> addBook();
                case 2 -> showBooks(library.getAllBooks());
                case 3 -> searchBooks();
                case 4 -> addMember();
                case 5 -> showMembers();
                case 6 -> issueBook();
                case 7 -> returnBook();
                case 8 -> removeBook();
                case 0 -> {
                    System.out.println("Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n1. Add book");
        System.out.println("2. View all books");
        System.out.println("3. Search books");
        System.out.println("4. Add member");
        System.out.println("5. View members");
        System.out.println("6. Issue book");
        System.out.println("7. Return book");
        System.out.println("8. Remove book");
        System.out.println("0. Exit");
    }

    private static void addBook() {
        String title = readLine("Title: ");
        String author = readLine("Author: ");
        Book book = library.addBook(title, author);
        System.out.println("Added: " + book);
    }

    private static void showBooks(List<Book> books) {
        if (books.isEmpty()) {
            System.out.println("No books found.");
            return;
        }
        books.stream()
             .sorted((a, b) -> Integer.compare(a.getId(), b.getId()))
             .forEach(System.out::println);
    }

    private static void searchBooks() {
        String keyword = readLine("Search keyword (title/author): ");
        showBooks(library.searchBooks(keyword));
    }

    private static void addMember() {
        String name = readLine("Member name: ");
        Member m = library.addMember(name);
        System.out.println("Added: " + m);
    }

    private static void showMembers() {
        List<Member> members = library.getAllMembers();
        if (members.isEmpty()) {
            System.out.println("No members yet.");
            return;
        }
        members.stream()
               .sorted((a, b) -> Integer.compare(a.getId(), b.getId()))
               .forEach(System.out::println);
    }

    private static void issueBook() {
        int bookId = readInt("Book ID: ");
        int memberId = readInt("Member ID: ");
        try {
            library.issueBook(bookId, memberId);
            System.out.println("Book issued successfully.");
        } catch (LibraryException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void returnBook() {
        int bookId = readInt("Book ID: ");
        int memberId = readInt("Member ID: ");
        try {
            library.returnBook(bookId, memberId);
            System.out.println("Book returned successfully.");
        } catch (LibraryException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void removeBook() {
        int bookId = readInt("Book ID to remove: ");
        try {
            library.removeBook(bookId);
            System.out.println("Book removed.");
        } catch (LibraryException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ---------- Input helpers ----------

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static void seedSampleData() {
        library.addBook("Effective Java", "Joshua Bloch");
        library.addBook("Clean Code", "Robert C. Martin");
        library.addBook("Head First Java", "Kathy Sierra");
        library.addMember("Arun");
        library.addMember("Priya");
    }
}
