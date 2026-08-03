package ExceptionClasses;

import java.util.Scanner;

public class SafeDivision {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        int num = input.nextInt();
        int deno = input.nextInt();
        
        try {
            int result = num/ deno;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero.");
        }
        
        input.close();
        
    }
}
