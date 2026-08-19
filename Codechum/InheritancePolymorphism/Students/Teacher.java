package InheritancePolymorphism.Students;

// Teacher.java
public class Teacher extends Person {
    @Override
    public void greet() {
        System.out.println("Hello from a teacher!");
    }
}