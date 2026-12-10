import java.time.LocalDate;
import java.util.ArrayList;

/** Core logic: books, members, issuing, returning and late-fee calculation. */
public class Library {
    public static final double FINE_PER_DAY = 2.0; // Rs. per overdue day

    private final ArrayList<Book> books = new ArrayList<>();
    private final ArrayList<Member> members = new ArrayList<>();

    // ----- Books -----
    public void addBook(Book book) throws BookNotAvailableException {
        for (Book b : books) {
            if (b.getId().equalsIgnoreCase(book.getId())) {
                throw new BookNotAvailableException("A book with ID " + book.getId() + " already exists.");
            }
        }
        books.add(book);
    }

    public void removeBook(String bookId) throws BookNotAvailableException {
        Book book = findBook(bookId);
        if (!book.isAvailable()) {
            throw new BookNotAvailableException(
                    "Cannot remove \"" + book.getTitle() + "\" - it is currently issued.");
        }
        books.remove(book);
    }

    public Book findBook(String bookId) throws BookNotAvailableException {
        for (Book b : books) {
            if (b.getId().equalsIgnoreCase(bookId.trim())) {
                return b;
            }
        }
        throw new BookNotAvailableException("No book found with ID: " + bookId);
    }

    public ArrayList<Book> getBooks() {
        return new ArrayList<>(books);
    }

    public ArrayList<Book> getIssuedBooks() {
        ArrayList<Book> issued = new ArrayList<>();
        for (Book b : books) {
            if (!b.isAvailable()) {
                issued.add(b);
            }
        }
        return issued;
    }

    // ----- Members -----
    public void registerMember(Member member) throws BookNotAvailableException {
        for (Member m : members) {
            if (m.getId().equalsIgnoreCase(member.getId())) {
                throw new BookNotAvailableException("A member with ID " + member.getId() + " already exists.");
            }
        }
        members.add(member);
    }

    public Member findMember(String memberId) throws BookNotAvailableException {
        for (Member m : members) {
            if (m.getId().equalsIgnoreCase(memberId.trim())) {
                return m;
            }
        }
        throw new BookNotAvailableException("No member found with ID: " + memberId);
    }

    public ArrayList<Member> getMembers() {
        return new ArrayList<>(members);
    }

    // ----- Issue / Return -----
    public void issueBook(String bookId, String memberId, LocalDate issueDate)
            throws BookNotAvailableException {
        Book book = findBook(bookId);
        Member member = findMember(memberId);

        if (!book.isAvailable()) {
            throw new BookNotAvailableException("\"" + book.getTitle() + "\" is already issued.");
        }
        if (!member.canBorrow()) {
            throw new BookNotAvailableException(member.getName()
                    + " has already borrowed the maximum of " + Member.MAX_BOOKS + " books.");
        }

        book.issueTo(member, issueDate);
        member.addBook(book);
    }

    /** Returns the late fee (0.0 if the book is returned on time). */
    public double returnBook(String bookId, LocalDate returnDate) throws BookNotAvailableException {
        Book book = findBook(bookId);
        if (book.isAvailable()) {
            throw new BookNotAvailableException("\"" + book.getTitle() + "\" is not currently issued.");
        }

        double fine = calculateFine(book.getOverdueDays(returnDate));
        book.getBorrowedBy().removeBook(book);
        book.markReturned();
        return fine;
    }

    public double calculateFine(long overdueDays) {
        if (overdueDays <= 0) {
            return 0.0;
        }
        return overdueDays * FINE_PER_DAY;
    }
}
