import java.util.ArrayList;
import java.util.List;

/**
 * Represents a library member who can borrow books.
 */
public class Member {
    public static final int MAX_BOOKS = 3;

    private final int id;
    private final String name;
    private final List<Book> borrowedBooks = new ArrayList<>();

    public Member(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public List<Book> getBorrowedBooks() { return borrowedBooks; }

    public boolean canBorrow() {
        return borrowedBooks.size() < MAX_BOOKS;
    }

    @Override
    public String toString() {
        return String.format("[%d] %s (books borrowed: %d)", id, name, borrowedBooks.size());
    }
}
