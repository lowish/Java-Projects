package OOP.ExceptionHandling;

public class NegaTanException extends Exception{
NegaTanException(int a){
super(a + " is not acceptable number.");
}
}
