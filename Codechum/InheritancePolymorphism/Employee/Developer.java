package InheritancePolymorphism.Employee;

public class Developer extends Employee {
    @Override
    public void showRole() {
        System.out.println("Developer writes code");
    }
}
