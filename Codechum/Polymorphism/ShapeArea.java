import java.util.Scanner;

class ShapeCalculator {

    int area(int side) {
        return side * side;
    }

    int area(int length, int width) {
        return length * width;
    }

    double area(double radius) {
        return 3.14159 * radius * radius;
    }
}

public class ShapeArea {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        ShapeCalculator calculator = new ShapeCalculator();

        // Square
        System.out.println("Calculate area of square");
        System.out.println("Area of Square: " + calculator.area(5));

        // Rectangle
        System.out.println("Calculate area of rectangle");
        System.out.print("Enter Length : ");
        int length = input.nextInt();
        System.out.print("Enter Width : ");
        int width = input.nextInt();
        System.out.println("Area of Rectangle: " + calculator.area(length, width));

        // Circle
        System.out.println("Calculate area of Circle");
        System.out.print("Enter Radius : ");
        double radius = input.nextDouble();
        System.out.printf("Area of Circle: %.1f%n", calculator.area(radius));

        input.close();
    }
}