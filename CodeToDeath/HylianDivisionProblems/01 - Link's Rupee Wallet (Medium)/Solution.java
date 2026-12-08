import java.util.Scanner;

/*
 * Approach:
 * Read Link's starting balance and the transaction count, 
 * then process transactions in input order. Add the amount for ADD. 
 * For SPEND, subtract only if the balance is sufficient; 
 * otherwise leave the balance unchanged and increment the rejected count. 
 * Print the final balance and rejected count after all transactions.
 */

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int balance = scanner.nextInt();
        int transactionCount = scanner.nextInt();
        int rejected = 0;

        for (int i = 0; i < transactionCount; i++) {
            String command = scanner.next();
            int amount = scanner.nextInt();

            if (command.equals("ADD")) {
                balance += amount;
            } else if (balance >= amount) {
                balance -= amount;
            } else {
                // Leave the balance unchanged and count an unaffordable spend.
                rejected++;
            }
        }

        System.out.println("Balance: " + balance);
        System.out.println("Rejected: " + rejected);
        scanner.close();
    }
}
