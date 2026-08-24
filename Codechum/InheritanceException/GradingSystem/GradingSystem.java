package InheritanceException.GradingSystem;

public class GradingSystem {
    public void submitGrade(String name, int grade) throws GradeException {
        if (name == null || name.trim().isEmpty() || grade == -1) {
            throw new MissingGradeException("Name or grade is missing.");
        }
        if (grade < 0 || grade > 100) {
            throw new InvalidGradeRangeException("Grade must be between 0 and 100.");
        }
        System.out.println("Grade submitted for " + name + ": " + grade);
    }
}
