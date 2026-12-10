import java.util.Scanner;

class InvalidLoginException extends Exception {
    public InvalidLoginException(String message) {
        super(message);
    }
}

public class Q24_InvalidLogin {
    public static void validateLogin(String username, String password) throws InvalidLoginException {
        if (!"admin".equals(username) || !"java123".equals(password)) {
            throw new InvalidLoginException("Invalid username or password.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter username and password: ");
        String username = scanner.next();
        String password = scanner.next();
        try {
            validateLogin(username, password);
            System.out.println("Login successful.");
        } catch (InvalidLoginException exception) {
            System.out.println(exception.getMessage());
        }
        scanner.close();
    }
}
