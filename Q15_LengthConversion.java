import java.util.Scanner;

public class Q15_LengthConversion {
    private final int feet;
    private final int inches;

    public Q15_LengthConversion(int feet, int inches) {
        this.feet = feet;
        this.inches = inches;
    }

    public double toCentimetres() {
        return (feet * 12 + inches) * 2.54;
    }

    public void display() {
        System.out.printf("%d feet %d inches = %.2f centimetres%n", feet, inches, toCentimetres());
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter feet and inches: ");
        Q15_LengthConversion length = new Q15_LengthConversion(scanner.nextInt(), scanner.nextInt());
        length.display();
        scanner.close();
    }
}
