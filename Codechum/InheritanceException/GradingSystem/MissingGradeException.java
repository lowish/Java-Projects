package InheritanceException.GradingSystem;

public class MissingGradeException extends GradeException {
    public MissingGradeException(String message){
        super(message);
    }
}
