/**
 * Custom exception for library rule violations
 * (book not found, already issued, borrow limit reached, etc.).
 */
public class LibraryException extends Exception {
    public LibraryException(String message) {
        super(message);
    }
}
