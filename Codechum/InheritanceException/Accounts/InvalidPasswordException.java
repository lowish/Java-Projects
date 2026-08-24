package InheritanceException.Accounts;

public class InvalidPasswordException extends UserException {
    public InvalidPasswordException(String messsage){
        super(messsage);
    }
}