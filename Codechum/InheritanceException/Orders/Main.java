package InheritanceException.Orders;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String item = sc.nextLine().trim();

        int quantity = 0;

        if (sc.hasNextLine()) {
            String qtyLine = sc.nextLine().trim();

            if (!qtyLine.isEmpty()) {
                try {
                    quantity = Integer.parseInt(qtyLine);
                } catch (NumberFormatException ignored) {
                }
            }
        }

        Order order = new Order();

        try {
            order.placeOrder(item, quantity);
        } catch (EmptyOrderException e) {
            System.out.println("Exception: " + e.getMessage());
        } catch (InvalidQuantityException e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}
