package InheritanceException.GradingSystem;

public class InvalidGradeRangeException extends GradeException {
    public InvalidGradeRangeException(String message){
        super(message);
    }
}
