package POO.Payroll;

import POO.Payroll.Actors.Manager;
import POO.Payroll.Actors.Seller;

public class Main {
    static void main(String[] args) {
        Seller seller = new Seller("John Doe", 2000, 100, 0.2);
        Manager manager = new Manager("Jane Smith", 3000, 500);

        System.out.println("Seller Salary: " + seller.calculateSalary());

        System.out.println("Manager Salary: " + manager.calculateSalary());

    }
}
