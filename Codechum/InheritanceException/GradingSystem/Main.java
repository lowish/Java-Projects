package InheritanceException.GradingSystem;

// implement the rest

public class Main {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        String name = sc.nextLine().trim();
        int grade = -1;
    
    if (sc.hasNextInt()) {
        grade = sc.nextInt();
    }
    
        GradingSystem gs = new GradingSystem();
        try {
            gs.submitGrade(name, grade);
        } catch (GradeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
