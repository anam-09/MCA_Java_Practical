import java.util.Scanner;

public class Q07_AtmMenu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double balance = 10000.0;
        System.out.println("1. Check balance\n2. Deposit\n3. Withdraw\n4. Exit");
        System.out.print("Choose an option: ");
        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                System.out.printf("Balance: %.2f%n", balance);
                break;
            case 2:
                System.out.print("Enter deposit amount: ");
                double deposit = scanner.nextDouble();
                if (deposit > 0) {
                    balance += deposit;
                    System.out.printf("Updated balance: %.2f%n", balance);
                } else {
                    System.out.println("Amount must be positive.");
                }
                break;
            case 3:
                System.out.print("Enter withdrawal amount: ");
                double withdrawal = scanner.nextDouble();
                if (withdrawal > 0 && withdrawal <= balance) {
                    balance -= withdrawal;
                    System.out.printf("Updated balance: %.2f%n", balance);
                } else {
                    System.out.println("Invalid amount or insufficient balance.");
                }
                break;
            case 4:
                System.out.println("Thank you.");
                break;
            default:
                System.out.println("Invalid option.");
        }
        scanner.close();
    }
}
