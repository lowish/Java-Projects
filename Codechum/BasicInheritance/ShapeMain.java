package BasicInheritance;

// Main.java
import java.util.Scanner;

public class ShapeMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int width = sc.nextInt();
        int height = sc.nextInt();

        Shape shape = new Rectangle(width, height);
        shape.printArea();
    }
}
