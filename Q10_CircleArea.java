import java.util.Scanner;

public class Q10_CircleArea {
    private static final double PI = 3.14159;

    private final double radius;

    public Q10_CircleArea(double radius) {
        this.radius = radius;
    }

    public double calculateArea() {
        return PI * radius * radius;
    }

    public void display() {
        System.out.printf("Radius: %.2f%nArea: %.2f%n", radius, calculateArea());
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter radius: ");
        double radius = scanner.nextDouble();
        if (radius < 0) {
            System.out.println("Radius cannot be negative.");
        } else {
            new Q10_CircleArea(radius).display();
        }
        scanner.close();
    }
}
