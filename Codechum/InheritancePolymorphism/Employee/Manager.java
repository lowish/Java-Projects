package InheritancePolymorphism.Employee;

public class Manager extends Employee {
    @Override
    public void showRole() {
        System.out.println("Manager oversees projects");
    }
}