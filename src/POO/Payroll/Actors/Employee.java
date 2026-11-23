package POO.Payroll.Actors;

public class Employee {
    private String name;
    protected double baseSalary;

    public Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    double calculateSalary() {
        return baseSalary;
    }

    double increaseSalary(double percentage, boolean isPercentage) {
        if (isPercentage) {
            baseSalary += baseSalary * percentage / 100;
        } else {
            baseSalary += percentage;
        }
        return baseSalary;
    }

    double increaseSalary(double amount) {
        baseSalary += amount;
        return baseSalary;
    }
}
