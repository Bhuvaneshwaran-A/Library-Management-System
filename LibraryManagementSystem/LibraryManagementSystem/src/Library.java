import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Core business logic of the library: manages books and members,
 * and handles issuing and returning books.
 */
public class Library {
    private final Map<Integer, Book> books = new HashMap<>();
    private final Map<Integer, Member> members = new HashMap<>();
    private int nextBookId = 1;
    private int nextMemberId = 1;

    // ---------- Books ----------

    public Book addBook(String title, String author) {
        Book book = new Book(nextBookId++, title, author);
        books.put(book.getId(), book);
        return book;
    }

    public void removeBook(int bookId) throws LibraryException {
        Book book = findBook(bookId);
        if (book.isIssued()) {
            throw new LibraryException("Cannot remove a book that is currently issued.");
        }
        books.remove(bookId);
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(books.values());
    }

    public List<Book> searchBooks(String keyword) {
        String key = keyword.toLowerCase();
        List<Book> result = new ArrayList<>();
        for (Book b : books.values()) {
            if (b.getTitle().toLowerCase().contains(key)
                    || b.getAuthor().toLowerCase().contains(key)) {
                result.add(b);
            }
        }
        return result;
    }

    private Book findBook(int bookId) throws LibraryException {
        Book book = books.get(bookId);
        if (book == null) {
            throw new LibraryException("No book found with ID " + bookId);
        }
        return book;
    }

    // ---------- Members ----------

    public Member addMember(String name) {
        Member member = new Member(nextMemberId++, name);
        members.put(member.getId(), member);
        return member;
    }

    public List<Member> getAllMembers() {
        return new ArrayList<>(members.values());
    }

    private Member findMember(int memberId) throws LibraryException {
        Member member = members.get(memberId);
        if (member == null) {
            throw new LibraryException("No member found with ID " + memberId);
        }
        return member;
    }

    // ---------- Issue / Return ----------

    public void issueBook(int bookId, int memberId) throws LibraryException {
        Book book = findBook(bookId);
        Member member = findMember(memberId);

        if (book.isIssued()) {
            throw new LibraryException("Book is already issued.");
        }
        if (!member.canBorrow()) {
            throw new LibraryException(member.getName()
                    + " has reached the limit of " + Member.MAX_BOOKS + " books.");
        }
        book.setIssued(true);
        member.getBorrowedBooks().add(book);
    }

    public void returnBook(int bookId, int memberId) throws LibraryException {
        Book book = findBook(bookId);
        Member member = findMember(memberId);

        if (!member.getBorrowedBooks().contains(book)) {
            throw new LibraryException(member.getName() + " has not borrowed this book.");
        }
        book.setIssued(false);
        member.getBorrowedBooks().remove(book);
    }
}
