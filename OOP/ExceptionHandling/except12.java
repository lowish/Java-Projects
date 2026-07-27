package OOP.ExceptionHandling;

import java.util.InputMismatchException;
import java.util.Scanner;

class except12{
static Scanner input = new Scanner(System.in);
public static void main(String[] args) {
try {
System.out.print("Enter numerator : ");
int num = input.nextInt();
if (num<0) throw new NegaTanException(num);
System.out.print("Enter denominator : ");
int den = input.nextInt();
if (den<0) throw new NegaTanException(den);
double quo = num/den;
System.out.println("Quotient : " + quo);

}
catch(NegaTanException juan){
System.out.println("Message : " + juan.getMessage());
}
catch (ArithmeticException juan) {
System.out.println("Cannnot divide by zero.");
System.out.println("Message : " + juan.getMessage());
}
catch (InputMismatchException juan) {
System.out.println("Data type is invalid.");
System.out.println("Message : " + juan.getMessage());
}

finally{
System.out.println("Thank you for using my program.");
}
}
}




