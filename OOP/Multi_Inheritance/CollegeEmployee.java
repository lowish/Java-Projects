import java.util.Scanner;

public class CollegeEmployee extends Person {
    protected String socialSecurityNumber;
    protected double annualSalary;
    protected String departmentName;

    @Override
    public void setPerson(Scanner input) {
        System.out.println("Enter CollegeEmployee Details");
        firstName = prompt(input, "Enter first name : ");
        lastName = prompt(input, "Enter last name : ");
        streetAddress = prompt(input, "Enter street address : ");
        zipCode = prompt(input, "Enter zip code : ");
        phoneNumber = prompt(input, "Enter phone number : ");
        socialSecurityNumber = prompt(input, "Enter SS No : ");
        annualSalary = readDouble(input, "Enter Annual Salary : Php ");
        departmentName = prompt(input, "Enter Department : ");
    }

    protected double readDouble(Scanner input, String message) {
        while (true) {
            try {
                return Double.parseDouble(prompt(input, message));
            } catch (NumberFormatException exception) {
                System.out.println("Enter a valid number.");
            }
        }
    }

    @Override
    public void display() {
        super.display();
        System.out.println("SS No : " + socialSecurityNumber);
        System.out.printf("Annual Salary : Php %,.2f%n", annualSalary);
        System.out.println("Department : " + departmentName);
    }
}
