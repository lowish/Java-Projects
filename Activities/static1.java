
import java.util.Scanner;

public class static1 {
    public static void main(String[] args) {
    Scanner input = new  Scanner(System.in);
        System.out.print("Enter 1st number : " );int no1 = input.nextInt();
        System.out.print("Enter 1st number : " );int no2 = input.nextInt();
        add(no1, no2);
        sub(no1, no2);


    }
    static void sub(int x, int y){
        System.out.println("Difference of two number is " +(x-y));
    }
    static void add(int x, int y){
        System.out.println("Sum of two number is " +(x+y));
    }
}
