import java.util.Scanner;

public class Q06_FirstLastDigits {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a five-digit number: ");
        int number = scanner.nextInt();
        int absoluteNumber = Math.abs(number);

        if (absoluteNumber < 10000 || absoluteNumber > 99999) {
            System.out.println("Please enter exactly five digits.");
        } else {
            int firstDigit = absoluteNumber / 10000;
            int lastDigit = absoluteNumber % 10;
            System.out.println("First digit: " + firstDigit);
            System.out.println("Last digit: " + lastDigit);
        }
        scanner.close();
    }
}
