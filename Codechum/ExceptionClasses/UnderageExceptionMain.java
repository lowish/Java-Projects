package ExceptionClasses;

import java.util.Scanner;
public class UnderageExceptionMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] age = new int[3];

        for (int i = 0; i < 3; i++) {
            age[i] = scanner.nextInt();
        }
        for (int i = 0; i < 3; i++) {
            try {
                validateAge(age[i], i);
                System.out.println("Age at index " + i + " is valid.");
            } catch (UnderageException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        scanner.close();
    }
    public static void validateAge(int age, int index) throws UnderageException {
        if (age < 18) {
            throw new UnderageException("Age at index " + index + " is underage.");
        }
    }
}
