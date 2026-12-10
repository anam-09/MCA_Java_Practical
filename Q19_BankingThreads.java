class BankAccount {
    private int balance;

    public BankAccount(int balance) {
        this.balance = balance;
    }

    public synchronized void deposit(int amount) {
        balance += amount;
        System.out.println(Thread.currentThread().getName() + " deposited " + amount + "; balance = " + balance);
    }

    public synchronized void withdraw(int amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println(Thread.currentThread().getName() + " withdrew " + amount + "; balance = " + balance);
        } else {
            System.out.println(Thread.currentThread().getName() + " could not withdraw " + amount);
        }
    }

    public synchronized int getBalance() {
        return balance;
    }
}

public class Q19_BankingThreads {
    public static void main(String[] args) throws InterruptedException {
        BankAccount account = new BankAccount(1000);
        Thread deposits = new Thread(() -> {
            account.deposit(500);
            account.deposit(300);
        }, "Deposit thread");
        Thread withdrawals = new Thread(() -> {
            account.withdraw(400);
            account.withdraw(200);
        }, "Withdrawal thread");
        deposits.start();
        withdrawals.start();
        deposits.join();
        withdrawals.join();
        System.out.println("Final balance: " + account.getBalance());
    }
}
