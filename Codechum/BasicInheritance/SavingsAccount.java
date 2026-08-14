package BasicInheritance;

public class SavingsAccount extends BankAccount {
    
    
    SavingsAccount(int balance){
        this.balance = balance;
    }
    void showDetails() {
        super.printBalance();
    }
}