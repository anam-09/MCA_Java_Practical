import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/** A book in the library. Keeps track of who has it and when it is due. */
public class Book {
    public static final int LOAN_PERIOD_DAYS = 14;

    private final String id;
    private String title;
    private String author;
    private boolean available;
    private Member borrowedBy;
    private LocalDate issueDate;
    private LocalDate dueDate;

    public Book(String id, String title, String author) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Book ID cannot be empty.");
        }
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author cannot be empty.");
        }
        this.id = id.trim();
        this.title = title.trim();
        this.author = author.trim();
        this.available = true;
    }

    // ----- Getters / setters (encapsulation) -----
    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }
        this.title = title.trim();
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author cannot be empty.");
        }
        this.author = author.trim();
    }

    public boolean isAvailable() {
        return available;
    }

    public Member getBorrowedBy() {
        return borrowedBy;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    // ----- Issue / return state changes -----
    public void issueTo(Member member, LocalDate date) {
        this.available = false;
        this.borrowedBy = member;
        this.issueDate = date;
        this.dueDate = date.plusDays(LOAN_PERIOD_DAYS);
    }

    public void markReturned() {
        this.available = true;
        this.borrowedBy = null;
        this.issueDate = null;
        this.dueDate = null;
    }

    public long getOverdueDays(LocalDate returnDate) {
        if (dueDate == null) {
            return 0;
        }
        return Math.max(0, ChronoUnit.DAYS.between(dueDate, returnDate));
    }

    @Override
    public String toString() {
        return String.format("[%s] %-28s by %-18s %s",
                id, title, author, available ? "Available" : "Issued");
    }
}
