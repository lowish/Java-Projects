package InheritancePolymorphism.Employee;

// Main.java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         int n = Integer.parseInt(sc.nextLine().trim());
         Employee[] employees = new Employee[n];

        //continue code
        for (int i = 0; i < n; i++) {
            String input = sc.nextLine().trim();
            if (input.equals("Manager")) {
                employees[i] = new Manager();
            } else if (input.equals("Developer")) {
                employees[i] = new Developer();
            } else if (input.equals("Intern")) {
                employees[i] = new Intern();
            } else {
                employees[i] = new Employee();
            }
        }
        for (Employee emp: employees) {
            emp.showRole();
        }
        sc.close();
    }
}
