package project2;
import java.util.Scanner;

public class TaxEstimator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Annual Salary: ");
        double salary = sc.nextDouble();

        double taxRate;

        if (salary <= 300000) {
            taxRate = 0;
        }
        else if (salary <= 600000) {
            taxRate = 5;
        }
        else if (salary <= 1000000) {
            taxRate = 10;
        }
        else {
            taxRate = 20;
        }

        double tax = salary * taxRate / 100;
        double netSalary = salary - tax;

        System.out.println("\n===== TAX REPORT =====");
        System.out.println("Employee Name : " + name);
        System.out.println("Annual Salary : ₹" + salary);
        System.out.println("Tax Rate      : " + taxRate + "%");
        System.out.println("Tax Amount    : ₹" + tax);
        System.out.println("Net Salary    : ₹" + netSalary);
    }
}