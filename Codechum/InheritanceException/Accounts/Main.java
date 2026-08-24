package InheritanceException.Accounts;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String username = scanner.nextLine();
        String password = scanner.nextLine();
        
        User user = new User();

        try {
            user.login(username, password);
        } catch (UserException e) {
            System.out.println("Login failed: " + e.getMessage());
        }

        scanner.close();
    }
}
