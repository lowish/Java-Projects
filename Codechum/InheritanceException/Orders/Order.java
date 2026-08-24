package InheritanceException.Orders;

public class Order {
    public void placeOrder(String item, int quantity) throws EmptyOrderException, InvalidQuantityException {
        if (item == null || item.trim().isEmpty()) {
            throw new EmptyOrderException("Item name cannot be empty.");
        }
        if (quantity < 1 || quantity > 100) {
            throw new InvalidQuantityException("Quantity must be between 1 and 100.");
        }
        System.out.println("Order placed: " + item + " x" + quantity);
    }
}
