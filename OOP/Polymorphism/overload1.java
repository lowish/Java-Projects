import java.util.Scanner;

public class overload1 {
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {

        class1 juan = new class1();
    //enter 3 integers
        System.out.print("Enter 1st number : ");int no1 = input.nextInt();
        System.out.print("Enter 2st number : ");int no2 = input.nextInt();
        System.out.print("Enter 3st number : ");int no3 = input.nextInt();

        juan.analyze(no1);  //1stmethod
        juan.analyze(no1, no2);  //2ndmethod
        juan.analyze(no1, no2, no3);  //3rdmethod
    }
    
}
