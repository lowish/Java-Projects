import java.util.ArrayList;
import java.util.Scanner;

/*
 * Approach:
 * Calculate each item's price using its type: WEAPON adds 20 per quality point, 
 * ARMOR adds 15, and FOOD adds 5. Print each price and store it in an ArrayList<Integer>. 
 * After all items are read, sum the stored prices. Print Affordable if Link has enough 
 * rupees; otherwise print the shortfall.
 */

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int rupees = scanner.nextInt();
        int itemCount = scanner.nextInt();
        ArrayList<Integer> prices = new ArrayList<>();

        for (int i = 0; i < itemCount; i++) {
            String type = scanner.next();
            String name = scanner.next();
            int basePrice = scanner.nextInt();
            int quality = scanner.nextInt();

            int price;
            if (type.equals("WEAPON")) {
                price = basePrice + quality * 20;
            } else if (type.equals("ARMOR")) {
                price = basePrice + quality * 15;
            } else {
                price = basePrice + quality * 5;
            }
            prices.add(price);
            System.out.println(name + ": " + price);
        }

        // Sum the saved prices in a separate pass.
        int total = 0;
        for (int price : prices) {
            total += price;
        }

        System.out.println("Total: " + total);
        if (rupees >= total) {
            System.out.println("Affordable");
        } else {
            System.out.println("Need: " + (total - rupees));
        }
        scanner.close();
    }
}
