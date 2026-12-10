import java.util.Scanner;

class NoBallException extends Exception {
    public NoBallException(String message) {
        super(message);
    }
}

public class Q17_NoBallException {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int legalBalls = 0;
        int totalRuns = 0;
        System.out.println("Enter runs for deliveries. Enter -1 for a no-ball.");

        while (legalBalls < 6) {
            System.out.print("Delivery " + (legalBalls + 1) + ": ");
            int runs = scanner.nextInt();
            try {
                if (runs == -1) throw new NoBallException("No-ball: extra run added; delivery not counted.");
                if (runs < 0) throw new IllegalArgumentException("Runs cannot be negative.");
                totalRuns += runs;
                legalBalls++;
            } catch (NoBallException exception) {
                totalRuns++;
                System.out.println(exception.getMessage());
            }
        }
        System.out.println("Total runs in over: " + totalRuns);
        scanner.close();
    }
}
