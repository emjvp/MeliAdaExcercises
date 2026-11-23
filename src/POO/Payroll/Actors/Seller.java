package POO.Payroll.Actors;

public class Seller extends Employee {
    private final double commission;
    private int monthSales;

    public Seller(String name, double baseSalary, int monthSales, double commission) {
        super(name, baseSalary);
        this.monthSales = monthSales;
        this.commission = commission;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + monthSales * commission;
    }

}
