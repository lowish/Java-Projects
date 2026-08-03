package ExceptionClasses;

import java.util.Scanner;
public class InvalidMarkExceptionMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int marks = scanner.nextInt();

    try {
        validateMark(marks);
            System.out.println("Valid Mark: " + marks);
    } catch (InvalidMarkException e) {
            System.out.println("Error: " + e.getMessage());
    }

        scanner.close();
    }
    public static void validateMark(int marks) throws InvalidMarkException {
        if (marks < 0 || marks > 100) {
            throw new InvalidMarkException("Mark must be between 0 and 100.");
        }
    }
}