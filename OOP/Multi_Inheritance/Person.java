import java.util.Scanner;

public class Person {
    protected String firstName;
    protected String lastName;
    protected String streetAddress;
    protected String zipCode;
    protected String phoneNumber;

    public void setPerson(Scanner input) {
        System.out.println("Enter Student Details");
        firstName = prompt(input, "Enter first name : ");
        lastName = prompt(input, "Enter last name : ");
        streetAddress = prompt(input, "Enter street address : ");
        zipCode = prompt(input, "Enter zip code : ");
        phoneNumber = prompt(input, "Enter phone number : ");
    }

    protected String prompt(Scanner input, String message) {
        System.out.print(message);
        return input.nextLine();
    }

    public void display() {
        System.out.println("Name : " + firstName + " " + lastName);
        System.out.println("Address : " + streetAddress);
        System.out.println("Zip Code : " + zipCode);
        System.out.println("Phone : " + phoneNumber);
    }
}
