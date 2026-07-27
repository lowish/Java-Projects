package Exceptions;

import java.util.Scanner;

public class CantDoMath {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args){
        try{
            System.out.print("Enter the value of a: ");
            int a = sc.nextInt();
            System.out.print("Enter the value of b: ");
            int b = sc.nextInt();
            
            int quo = a/b;
            System.out.println("Quotient: " + quo);
            
        } catch (ArithmeticException e) {
            System.out.println("Invalid division");
        }
    }
}
