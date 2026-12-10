import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

/** Menu-driven demo of the Library Management System. */
public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Library library = new Library();

    public static void main(String[] args) {
        loadTestData();

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");
            try {
                switch (choice) {
                    case 1: addBook(); break;
                    case 2: removeBook(); break;
                    case 3: registerMember(); break;
                    case 4: issueBook(); break;
                    case 5: returnBook(); break;
                    case 6: showBooks(); break;
                    case 7: showMembers(); break;
                    case 8: showIssuedBooks(); break;
                    case 0:
                        running = false;
                        System.out.println("Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid choice. Please pick a number from the menu.");
                }
            } catch (BookNotAvailableException e) {
                System.out.println("ERROR: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("INVALID INPUT: " + e.getMessage());
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
        System.out.println("1. Add book");
        System.out.println("2. Remove book");
        System.out.println("3. Register member");
        System.out.println("4. Issue book");
        System.out.println("5. Return book (calculates late fee)");
        System.out.println("6. Show all books");
        System.out.println("7. Show all members");
        System.out.println("8. Show currently issued books");
        System.out.println("0. Exit");
    }

    // ----- Menu actions -----
    private static void addBook() throws BookNotAvailableException {
        String id = readLine("Book ID: ");
        String title = readLine("Title: ");
        String author = readLine("Author: ");
        library.addBook(new Book(id, title, author));
        System.out.println("Book added successfully.");
    }

    private static void removeBook() throws BookNotAvailableException {
        library.removeBook(readLine("Book ID to remove: "));
        System.out.println("Book removed successfully.");
    }

    private static void registerMember() throws BookNotAvailableException {
        String id = readLine("Member ID: ");
        String name = readLine("Name: ");
        library.registerMember(new Member(id, name));
        System.out.println("Member registered successfully.");
    }

    private static void issueBook() throws BookNotAvailableException {
        String bookId = readLine("Book ID: ");
        String memberId = readLine("Member ID: ");
        library.issueBook(bookId, memberId, LocalDate.now());
        Book b = library.findBook(bookId);
        System.out.println("Issued! Due date: " + b.getDueDate()
                + " (" + Book.LOAN_PERIOD_DAYS + " days)");
    }

    private static void returnBook() throws BookNotAvailableException {
        String bookId = readLine("Book ID to return: ");
        int days = readInt("Days since issue (0 = returning today, 20 = simulate 20 days later): ");
        if (days < 0) {
            throw new IllegalArgumentException("Days must be a number that is 0 or more.");
        }
        double fine = library.returnBook(bookId, LocalDate.now().plusDays(days));
        System.out.println("Book returned.");
        if (fine > 0) {
            System.out.printf("Late fee to pay: Rs. %.2f%n", fine);
        } else {
            System.out.println("No late fee.");
        }
    }

    private static void showBooks() {
        ArrayList<Book> books = library.getBooks();
        System.out.println("\n--- All Books ---");
        if (books.isEmpty()) {
            System.out.println("(no books)");
        }
        for (Book b : books) {
            System.out.println(b);
        }
    }

    private static void showMembers() {
        ArrayList<Member> members = library.getMembers();
        System.out.println("\n--- All Members ---");
        if (members.isEmpty()) {
            System.out.println("(no members)");
        }
        for (Member m : members) {
            System.out.println(m);
        }
    }

    private static void showIssuedBooks() {
        ArrayList<Book> issued = library.getIssuedBooks();
        System.out.println("\n--- Currently Issued ---");
        if (issued.isEmpty()) {
            System.out.println("(nothing issued)");
        }
        for (Book b : issued) {
            System.out.printf("%-28s -> %-15s Issued: %s  Due: %s%n",
                    b.getTitle(), b.getBorrowedBy().getName(), b.getIssueDate(), b.getDueDate());
        }
    }

    // ----- Input helpers: never crash on bad input -----
    private static String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.hasNextLine() ? scanner.nextLine() : "";
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        String line = scanner.hasNextLine() ? scanner.nextLine() : "0";
        try {
            return Integer.parseInt(line.trim());
        } catch (NumberFormatException e) {
            return -1; // treated as invalid by callers
        }
    }

    // ----- Test data -----
    private static void loadTestData() {
        try {
            library.addBook(new Book("B101", "Head First Java", "Kathy Sierra"));
            library.addBook(new Book("B102", "Clean Code", "Robert C. Martin"));
            library.addBook(new Book("B103", "Effective Java", "Joshua Bloch"));
            library.addBook(new Book("B104", "Introduction to Algorithms", "T. H. Cormen"));
            library.addBook(new Book("B105", "Database System Concepts", "Silberschatz"));
            library.registerMember(new Member("M001", "Anam"));
            library.registerMember(new Member("M002", "Rahul"));
            library.registerMember(new Member("M003", "Sneha"));
        } catch (BookNotAvailableException e) {
            System.out.println("Test data error: " + e.getMessage());
        }
    }
}
