
class Item {
    private String itemName;
    private int price;
    private int stock;
    private boolean available = true;

    public Item(String itemName, int price, int stock) {
        if (itemName == null) {
            throw new NullPointerException("Product name cannot be null.");
        }

        if (price < 0 || stock < 0) {
            throw new ArithmeticException("Price and stock cannot be negative.");
        }

        this.itemName = itemName;
        this.price = price;
        this.stock = stock;
    }

    public String getItemName() {
        return itemName;
    }

    public int getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setStock(int stock) {
        if (stock < 0) {
            throw new ArithmeticException("Stock cannot be negative.");
        }

        this.stock = stock;
    }

    public void reduceStock(int quantity) {
        if (quantity <= 0) {
            throw new ArithmeticException("Quantity must be greater than zero.");
        }

        if (quantity > stock) {
            throw new ArithmeticException("Not enough stock available.");
        }

        stock = stock - quantity;
    }

    public void deleteItem() {
        available = false;
    }

    public void showItem() {
        if (available) {
            System.out.println("Product Name: " + itemName);
            System.out.println("Price: Rs." + price);
            System.out.println("Stock: " + stock);
        } else {
            System.out.println("Product is deleted.");
        }
    }
}
