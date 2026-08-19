package InheritancePolymorphism.Vehicle;

// Main.java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         int v = sc.nextInt();
         sc.nextLine();
         
         Vehicle[] vehicles = new Vehicle[v];

        //continue code
        for (int i = 0; i < v; i++) {
            String input = sc.nextLine().trim();
            if (input.equals("Car")) {
                vehicles[i] = new Car();
            } else if (input.equals("Bike")) {
                vehicles[i] = new Bike();
            } else if (input.equals("Bus")) {
                vehicles[i] = new Bus();
            } else {
                vehicles[i] = new Vehicle();
            }
        }
        for (Vehicle vehicle: vehicles) {
            vehicle.move();
        }
        sc.close();
    }
}
