package Exceptions;

public class AgeException extends Exception{
    
    AgeException(int age){
        super("Age " + age + " is too young.");
        
    }
}