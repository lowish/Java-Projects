package ExceptionClasses;

import java.util.Scanner;
public class ArrayIndexHandling {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int[] array = new int[5];
        
        for(int i = 0; i < 5; i++) {
            array[i] = input.nextInt();
        }
        
        int index = input.nextInt();
            try {
                System.out.println("Element: " + array[index]);
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Error: Invalid array index.");
            }
            input.close();
        }
}