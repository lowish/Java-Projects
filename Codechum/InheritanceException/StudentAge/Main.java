package Codechum.InheritanceException.StudentAge;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        int age = sc.nextInt();

        Student s = new Student();
        try {
            s.setAge(age);
            System.out.println("Age set to: " + age);
        } catch (InvalidAgeException e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}
