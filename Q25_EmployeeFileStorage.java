import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class Q25_EmployeeFileStorage {
    private static final String FILE_NAME = "employees.dat";

    private static void saveEmployees() {
        try (DataOutputStream output = new DataOutputStream(new FileOutputStream(FILE_NAME))) {
            output.writeInt(2);
            output.writeInt(101); output.writeUTF("Anita"); output.writeDouble(45000);
            output.writeInt(102); output.writeUTF("Rahul"); output.writeDouble(52000);
            System.out.println("Employee records saved.");
        } catch (IOException exception) {
            System.out.println("Could not save records: " + exception.getMessage());
        }
    }

    private static void readEmployees() {
        try (DataInputStream input = new DataInputStream(new FileInputStream(FILE_NAME))) {
            int count = input.readInt();
            for (int index = 0; index < count; index++) {
                System.out.printf("ID: %d, Name: %s, Salary: %.2f%n", input.readInt(), input.readUTF(), input.readDouble());
            }
        } catch (EOFException exception) {
            System.out.println("File ended unexpectedly.");
        } catch (IOException exception) {
            System.out.println("Could not read records: " + exception.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("1. Store sample employees\n2. Retrieve employees");
        int choice = scanner.nextInt();
        if (choice == 1) saveEmployees();
        else if (choice == 2) readEmployees();
        else System.out.println("Invalid choice.");
        scanner.close();
    }
}
