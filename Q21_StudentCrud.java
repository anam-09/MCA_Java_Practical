import java.util.ArrayList;
import java.util.Scanner;

class Student {
    int rollNumber;
    String name;

    Student(int rollNumber, String name) {
        this.rollNumber = rollNumber;
        this.name = name;
    }

    public String toString() {
        return rollNumber + " - " + name;
    }
}

public class Q21_StudentCrud {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();
        int choice;
        do {
            System.out.println("\n1 Add  2 View  3 Update  4 Delete  5 Exit");
            System.out.print("Choose: ");
            choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter roll number and name: ");
                    students.add(new Student(scanner.nextInt(), scanner.next()));
                    break;
                case 2:
                    for (Student student : students) System.out.println(student);
                    break;
                case 3:
                    System.out.print("Enter roll number to update and new name: ");
                    int updateRoll = scanner.nextInt();
                    String newName = scanner.next();
                    boolean updated = false;
                    for (Student student : students) {
                        if (student.rollNumber == updateRoll) { student.name = newName; updated = true; }
                    }
                    System.out.println(updated ? "Updated." : "Student not found.");
                    break;
                case 4:
                    System.out.print("Enter roll number to delete: ");
                    int deleteRoll = scanner.nextInt();
                    students.removeIf(student -> student.rollNumber == deleteRoll);
                    System.out.println("Delete operation completed.");
                    break;
                case 5:
                    System.out.println("Exiting.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 5);
        scanner.close();
    }
}
