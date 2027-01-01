class Purchase implements ShoppingService {

    @Override
    public void placeOrder() {
        System.out.println("Order placed successfully.");
    }

    public void placeOrder(String itemName) {
        System.out.println("Ordered Product: " + itemName);
    }

    public void placeOrder(String itemName, int quantity) {
        System.out.println("Product: " + itemName);
        System.out.println("Quantity: " + quantity);
    }
}