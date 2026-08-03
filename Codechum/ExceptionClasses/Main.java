package ExceptionClasses;

import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        if (input.equals("")) {
            input = null;
        }
        
        try{
            System.out.println("Length: " + input.length());
        } catch (NullPointerException e) {
            System.out.println("No name provided.");
        }
        
        sc.close();
        
    }
}
