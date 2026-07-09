package Codechum;

public class Customer {
    int customerNo;
    String customerName;
    String itemDescription;
    double itemPrice;
    int quantity;
    String shippingMode;
    double shippingFee;
    double totalAmount;

    public void computeBill() {
        if (shippingMode == null) {
            shippingMode = "";
        }

        switch (shippingMode.toUpperCase().trim()) {
            case "NDD":
                shippingFee = 292.10;
                break;
            case "DHLEX":
                shippingFee = 350.52;
                break;
            case "FEDEX":
                shippingFee = 408.94;
                break;
            default:
                shippingFee = 0.00;
        }
        totalAmount = (itemPrice * quantity) + shippingFee;
    }

    public void display() {
        System.out.println("========================================");
        System.out.println("Customer No     : " + customerNo);
        System.out.println("Customer Name   : " + customerName);
        System.out.println("Item Description: " + itemDescription);
        System.out.printf("Item Price       : Php %.2f%n", itemPrice);
        System.out.println("Quantity        : " + quantity);
        System.out.println("Shipping Mode   : " + shippingMode);
        System.out.printf("Shipping Fee     : Php %.2f%n", shippingFee);
        System.out.printf("Total Amount     : Php %.2f%n", totalAmount);
        System.out.println("========================================");
    }
}
