package Midterm;

public class Order {
    private int customerNumber;
    private String itemDescription;
    private int quantityOrdered;
    private double unitPrice;
    protected double totalPrice;

    public Order(int customerNumber, String itemDescription, int quantityOrdered, double unitPrice) throws DataException {
        // Customer Number Checks
        if (customerNumber < 1000) {
            throw new DataException(DataMessages.ERRORS[1]);
        }
        if (customerNumber > 5000) {
            throw new DataException(DataMessages.ERRORS[2]);
        }

        // Quantity Check
        if (quantityOrdered < 0) {
            throw new DataException(DataMessages.ERRORS[3]);
        }

        // Price Checks
        if (unitPrice < 0) {
            throw new DataException(DataMessages.ERRORS[4]);
        }
        if (unitPrice > 10000) {
            throw new DataException(DataMessages.ERRORS[5]);
        }

        this.customerNumber = customerNumber;
        this.itemDescription = itemDescription;
        this.quantityOrdered = quantityOrdered;
        this.unitPrice = unitPrice;
        computeTotalPrice();
    }

    protected void computeTotalPrice() {
        this.totalPrice = this.quantityOrdered * this.unitPrice;
    }

    public void display() {
        System.out.println("Customer Number : " + customerNumber);
        System.out.println("Item Description : " + itemDescription);
        System.out.println("Quantity : " + quantityOrdered);
        System.out.println("Item Price : Php " + unitPrice);
        System.out.println("Total Price : Php " + totalPrice);
    }
}
