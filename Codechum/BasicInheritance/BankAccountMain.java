package BasicInheritance;

// Main.java
import java.util.Scanner;

public class BankAccountMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int balance = sc.nextInt();

        SavingsAccount sa = new SavingsAccount(balance);
        sa.showDetails();
    }
}
