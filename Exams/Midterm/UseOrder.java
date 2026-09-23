package Midterm;

import java.util.Scanner;

public class UseOrder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Process First Order
        Order order = createOrder(scanner, false);
        if (order != null) {
            order.display();
        }

        // Process Shipped Order
        ShippedOrder shippedOrder = (ShippedOrder) createOrder(scanner, true);
        if (shippedOrder != null) {
            shippedOrder.display();
        }

        scanner.close();
    }

    private static Order createOrder(Scanner scanner, boolean isShipped) {
        System.out.println("Enter Order Details");

        try {
            // Customer Number Input
            System.out.print("Enter Customer Number : ");
            String custStr = scanner.nextLine();
            int customerNumber;
            try {
                customerNumber = Integer.parseInt(custStr.trim());
            } catch (NumberFormatException e) {
                throw new DataException(DataMessages.ERRORS[0]);
            }

            // Item Description Input
            System.out.print("Enter Item Description : ");
            String itemDescription = scanner.nextLine();

            // Quantity Input
            System.out.print("Enter Quantity : ");
            String qtyStr = scanner.nextLine();
            int quantity;
            try {
                quantity = Integer.parseInt(qtyStr.trim());
            } catch (NumberFormatException e) {
                throw new DataException(DataMessages.ERRORS[0]);
            }

            // Item Price Input (strips optional "Php" or "PHP" if included)
            System.out.print("Enter Item Price : ");
            String priceStr = scanner.nextLine().replaceAll("(?i)php", "").trim();
            double price;
            try {
                price = Double.parseDouble(priceStr);
            } catch (NumberFormatException e) {
                throw new DataException(DataMessages.ERRORS[0]);
            }

            if (isShipped) {
                return new ShippedOrder(customerNumber, itemDescription, quantity, price);
            } else {
                return new Order(customerNumber, itemDescription, quantity, price);
            }

        } catch (DataException e) {
            // Check if error is range-related
            String msg = e.getMessage();
            if (msg.contains("LOW") || msg.contains("HIGH")) {
                System.out.println("Sorry data is out of range.");
            }
            System.out.println("Message : " + msg);
            return null;
        }
    }
}
