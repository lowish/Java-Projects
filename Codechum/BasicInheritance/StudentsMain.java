package BasicInheritance;

// Main.java
import java.util.Scanner;

public class StudentsMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        String studentId = sc.nextLine();

        Student s = new Student(name, studentId);
        s.displayInfo();
    }
}
