import java.util.Scanner;

public class Faculty extends CollegeEmployee {
    protected boolean tenured;

    @Override
    public void setPerson(Scanner input) {
        System.out.println("Enter Faculty Details");
        firstName = prompt(input, "Enter first name : ");
        lastName = prompt(input, "Enter last name : ");
        streetAddress = prompt(input, "Enter street address : ");
        zipCode = prompt(input, "Enter zip code : ");
        phoneNumber = prompt(input, "Enter phone number : ");
        socialSecurityNumber = prompt(input, "Enter SS No : ");
        annualSalary = readDouble(input, "Enter Annual Salary : Php ");
        departmentName = prompt(input, "Enter Department : ");
        tenured = prompt(input, "Is Faculty tenured (yes/no) : ").equalsIgnoreCase("yes");
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Tenured : " + (tenured ? "yes" : "no"));
    }
}
