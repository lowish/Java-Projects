package Exams.Midterm.SpecialExams;

import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        String type;
        
        System.out.print("Enter department (e.g., ENG, BIO, CIS): ");
        String department = scanner.nextLine().toUpperCase();
        
        if (department.equalsIgnoreCase("BIO") || department.equalsIgnoreCase("CHM") || department.equalsIgnoreCase("CIS") || department.equalsIgnoreCase("PHY")) {
            type = "Laboratory Course";
        } else {
            type = "Regular Course";
        }
        
        
        System.out.print("Enter course number: ");
        int courseNum = scanner.nextInt();
        System.out.print("Enter number of credits: ");
        double credits = scanner.nextDouble();
        
        LabCourse course = new LabCourse(department, courseNum, credits);
        CollegeCourse regular = new CollegeCourse(department, courseNum, credits);
        
        System.out.println("\nCourse Information");
        System.out.println("------------------");
        
        if (department.equalsIgnoreCase("BIO") || department.equalsIgnoreCase("CHM") || department.equalsIgnoreCase("CIS") || department.equalsIgnoreCase("PHY")) {
            System.out.println("Course Type: " + type);
            course.display();
        } else {
            System.out.println("Course Type: " + type);
            regular.display();
        }
    }
}
