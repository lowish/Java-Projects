import java.util.Scanner;

public class Student extends Person {
    protected String major;
    protected double gradePointAverage;

    @Override
    public void setPerson(Scanner input) {
        System.out.println("Enter Student Details");
        firstName = prompt(input, "Enter first name : ");
        lastName = prompt(input, "Enter last name : ");
        streetAddress = prompt(input, "Enter street address : ");
        zipCode = prompt(input, "Enter zip code : ");
        phoneNumber = prompt(input, "Enter phone number : ");
        major = prompt(input, "Enter Major of Study : ");
        gradePointAverage = readGradePointAverage(input);
    }

    private double readGradePointAverage(Scanner input) {
        while (true) {
            try {
                double value = Double.parseDouble(prompt(input, "Enter Grade Point Average : "));
                if (value >= 0.0 && value <= 4.0) {
                    return value;
                }
            } catch (NumberFormatException exception) {
                // The message below reports invalid input consistently.
            }
            System.out.println("Enter a GPA from 0.0 to 4.0.");
        }
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Field of Study : " + major);
        System.out.printf("Grade Point Average : %.2f%n", gradePointAverage);
    }
}
