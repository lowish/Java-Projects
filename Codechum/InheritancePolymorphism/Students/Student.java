package InheritancePolymorphism.Students;

// Student.java
public class Student extends Person {
    @Override
    public void greet() {
        System.out.println("Hello from a student!");
    }
}
