package Codechum.InheritanceException.BankBalance;

class BankAccount {
    protected int balance = 500;
    
    public void withdraw(int amount) {
        if (amount > balance) {
            throw new NegativeBalanceException("Insufficient balance!");
        }
        balance -= amount;
        System.out.println("Withdrawal successful. Remaining: " + balance);
    }
}
