package BasicInheritance;

public class Rectangle extends Shape {
    int width;
    int height;
    
    Rectangle(int width, int height){
        this.width = width;
        this.height = height;
    }
    
    public void printArea(){
        super.printArea();
        System.out.println("Area: " + (width*height));
    }
}
