package BasicInheritance;

public class Student extends Person{
    
    String studentId;
    public Student(String name, String studentId){
        super(name);
        this.studentId = studentId;
    } 
    void displayInfo(){
        System.out.println("Name: " + name);
        System.out.println("ID: " + studentId);
    }
}