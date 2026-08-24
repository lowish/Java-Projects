package Codechum.InheritanceException.BankBalance;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        int amount = sc.nextInt();

        BankAccount b = new BankAccount();
        try {
            b.withdraw(amount);
        } catch (NegativeBalanceException e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}
