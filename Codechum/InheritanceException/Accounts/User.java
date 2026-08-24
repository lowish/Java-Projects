package InheritanceException.Accounts;

public class User {
    // implement class
    public void login(String username, String password) throws UserException{
        if (username == null || username.trim().isEmpty()) {
            throw new InvalidUsernameException("Username cannot be empty.");
        }
        if (password == null || password.length() < 8) {
            throw new InvalidPasswordException("Password must be at least 8 characters.");
        }
        System.out.println("Login successful!");
    }
}
