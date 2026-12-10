import java.util.Scanner;

interface ResultOperations {
    int calculateTotal(int[] marks);
    double calculatePercentage(int total, int subjects);
    char calculateGrade(double percentage);
}

class StudentResult implements ResultOperations {
    public int calculateTotal(int[] marks) {
        int total = 0;
        for (int mark : marks) total += mark;
        return total;
    }

    public double calculatePercentage(int total, int subjects) {
        return (double) total / subjects;
    }

    public char calculateGrade(double percentage) {
        if (percentage >= 90) return 'A';
        if (percentage >= 75) return 'B';
        if (percentage >= 60) return 'C';
        if (percentage >= 40) return 'D';
        return 'F';
    }
}

public class Q16_GradeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of subjects: ");
        int subjects = scanner.nextInt();
        int[] marks = new int[subjects];
        for (int index = 0; index < subjects; index++) {
            System.out.print("Enter marks for subject " + (index + 1) + ": ");
            marks[index] = scanner.nextInt();
        }
        StudentResult result = new StudentResult();
        int total = result.calculateTotal(marks);
        double percentage = result.calculatePercentage(total, subjects);
        System.out.println("Total: " + total);
        System.out.printf("Percentage: %.2f%%%nGrade: %c%n", percentage, result.calculateGrade(percentage));
        scanner.close();
    }
}
