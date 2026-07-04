
import java.util.Scanner;

public class array1 {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int [] array2 = new int[5];
            int sum = 0;
        System.out.println("Enter " + array2.length+" values : ");
        for (int i = 0; i < array2.length; i++) {
            array2[i] = input.nextInt();
            sum = sum + array2[i];
        }

        System.out.println("Displaying array values : ");
        for (int i = 0; i < array2.length; i++) {
            System.out.println(array2[i]);
               
        }
        System.out.println("Sum of " + array2.length + " values : " + sum);
    }
    
}
