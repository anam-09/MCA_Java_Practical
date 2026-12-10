interface Payroll {
    double calculateSalary();
}

class PermanentEmployee implements Payroll {
    private final double monthlySalary;
    PermanentEmployee(double monthlySalary) { this.monthlySalary = monthlySalary; }
    public double calculateSalary() { return monthlySalary; }
}

class ContractEmployee implements Payroll {
    private final double dailyRate;
    private final int days;
    ContractEmployee(double dailyRate, int days) { this.dailyRate = dailyRate; this.days = days; }
    public double calculateSalary() { return dailyRate * days; }
}

class PartTimeEmployee implements Payroll {
    private final double hourlyRate;
    private final int hours;
    PartTimeEmployee(double hourlyRate, int hours) { this.hourlyRate = hourlyRate; this.hours = hours; }
    public double calculateSalary() { return hourlyRate * hours; }
}

public class Q22_Payroll {
    public static void main(String[] args) {
        Payroll[] employees = {
            new PermanentEmployee(50000),
            new ContractEmployee(1500, 20),
            new PartTimeEmployee(300, 80)
        };
        for (Payroll employee : employees) {
            System.out.println("Salary: " + employee.calculateSalary());
        }
    }
}
