package InheritancePolymorphism.Animals;

// Main.java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Animal[] animals = new Animal[3];

        //continue code
        for (int i =0; i < 3; i++) {
            String input = sc.nextLine().trim();
            if (input.equals("Dog")) {
                animals[i] = new Dog();
            } else if (input.equals("Cat")) {
                animals[i] = new Cat();
            } else if (input.equals("Cow")) {
                animals[i] = new Cow();
            } else {
                animals[i] = new Animal();
            }
        }
        
        for (Animal animal : animals) {
            animal.makeSound();
        }
        
        sc.close();
    }
}
