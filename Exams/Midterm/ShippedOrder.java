package Midterm;

public class ShippedOrder extends Order {
    public ShippedOrder(int customerNumber, String itemDescription, int quantityOrdered, double unitPrice) throws DataException {
        super(customerNumber, itemDescription, quantityOrdered, unitPrice);
    }

    @Override
    protected void computeTotalPrice() {
        super.computeTotalPrice();
        this.totalPrice += 228.00;
    }
}