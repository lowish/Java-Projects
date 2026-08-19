package InheritancePolymorphism.Shapes;

// Main.java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         int n = Integer.parseInt(sc.nextLine().trim());
         Shape[] shapes = new Shape[n];

        //continue code
        for (int i =0; i < n; i++) {
            String input = sc.nextLine().trim();
            if (input.equals("Circle")) {
                shapes[i] = new Circle();
            } else if (input.equals("Square")) {
                shapes[i] = new Square();
            } else {
                shapes[i] = new Shape();
            }
        }
        for (Shape shape : shapes) {
            shape.draw();
        }
        sc.close();
    }
}
