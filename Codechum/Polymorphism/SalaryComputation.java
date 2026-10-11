package Codechum.List;

public class SalaryComputation{
    
    public static double computeSalary(double basicSalary){
        return basicSalary;
    }
    public static double computeSalary(double basicSalary, double bonus){
        return basicSalary + bonus;
    }
    public static double computeSalary(double basicSalary, double bonus, double overtimePay){
        return basicSalary + bonus + overtimePay;
    }
    
    public static void main(String[] args){
        double basicSalary = 20000.00;
        double bonus = 5000.00;
        double overtimePay = 3000.00;
        
        System.out.printf("Salary (Basic): %.2f%n", computeSalary(basicSalary));
        System.out.printf("Salary (Basic + Bonus): %.2f%n", computeSalary(basicSalary, bonus));
        System.out.printf("Salary (Basic + Bonus + Overtime): %.2f%n", computeSalary(basicSalary, bonus, overtimePay));
    }
}