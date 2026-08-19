package InheritancePolymorphism.Students;

// Main.java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        if (input.hasNext()) {
        String role = input.nextLine().trim();

        Person person;

            if (input.equals("Teacher")) {
                person = new Teacher();
            } else if (input.equals("Student")) {
                person = new Student();
            } else {
                person = new Person();
            }
            person.greet();
        }
        input.close();
    }
}