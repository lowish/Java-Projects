package InheritanceException.Accounts;

public class InvalidUsernameException extends UserException {
    public InvalidUsernameException(String messsage){
        super(messsage);
    }
}