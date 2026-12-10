import java.util.ArrayList;

/**
 * Abstract parent class (abstraction). Kept in this file so the project
 * stays at 5 files. It is not public, so Java allows it here.
 */
abstract class Person {
    private final String id;
    private String name;

    protected Person(String id, String name) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("ID cannot be empty.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.id = id.trim();
        this.name = name.trim();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name.trim();
    }

    /** Each subclass describes itself differently (polymorphism). */
    public abstract String getDetails();

    @Override
    public String toString() {
        return getDetails();
    }
}

/** A registered library member (inheritance: Member extends Person). */
public class Member extends Person {
    public static final int MAX_BOOKS = 3;

    private final ArrayList<Book> borrowedBooks = new ArrayList<>();

    public Member(String id, String name) {
        super(id, name);
    }

    public boolean canBorrow() {
        return borrowedBooks.size() < MAX_BOOKS;
    }

    public void addBook(Book book) {
        borrowedBooks.add(book);
    }

    public void removeBook(Book book) {
        borrowedBooks.remove(book);
    }

    /** Returns a copy so outside code cannot change the private list. */
    public ArrayList<Book> getBorrowedBooks() {
        return new ArrayList<>(borrowedBooks);
    }

    @Override
    public String getDetails() {
        return String.format("[%s] %-18s Books borrowed: %d/%d",
                getId(), getName(), borrowedBooks.size(), MAX_BOOKS);
    }
}
