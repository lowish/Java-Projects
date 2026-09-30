package Prelim.SpecialExams;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Display default employee details
        Employee defaultEmployee = new Employee();
        defaultEmployee.display();

        Employee[] employees = new Employee[3];

        // Input details for 3 employees
        for (int i = 0; i < 3; i++) {
            System.out.println("**********");
            System.out.println("Inputting Employee Details");

            System.out.print("No\t:\t");
            String empNo = scanner.nextLine();

            System.out.print("Name\t:\t");
            String empName = scanner.nextLine();

            System.out.println("Department:");
            System.out.println("\tFINANCE");
            System.out.println("\tACCOUNTING");
            System.out.println("\tSALES");
            System.out.println("\tMARKETING");

            System.out.print("Choose Department\t:\t");
            String dept = scanner.nextLine();

            employees[i] = new Employee(empNo, empName, dept);
            System.out.println("**********");
        }

        System.out.println("*******DISPLAY VALUES********");

        // Display all entered employee payroll records
        for (Employee emp : employees) {
            emp.display();
        }

        scanner.close();
    }
}
