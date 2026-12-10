/**
 * Custom exception for every library rule violation:
 * book already issued, book/member not found, borrow limit reached, etc.
 */
public class BookNotAvailableException extends Exception {
    public BookNotAvailableException(String message) {
        super(message);
    }
}
