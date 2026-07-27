package Exceptions;

import java.util.Scanner;

public class NothingYet {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args){
        String myString = null;
        System.out.print("Enter a string: ");
        String input = sc.nextLine();
        
        if (!input.startsWith("-")){
            myString = input;
        }
        try {
            System.out.println(myString.toUpperCase());
        } catch(NullPointerException e){
            System.out.println("myString is still null");
        }
        finally{
            System.out.print("Everything's over");
        }
    }
}
