class ProductManager {
    private Item[] products;
    private int count;

    public ProductManager() {
        products = new Item[10];
        count = 0;
    }

    public void addProduct(Item item) {
        if (count == products.length) {
            System.out.println("Product limit reached. Cannot add more products.");
            return;
        }

        products[count] = item;
        count++;

        System.out.println("Product added successfully.");
    }

    public void viewProducts() {
        if (count == 0) {
            System.out.println("No products available.");
            return;
        }

        for (int i = 0; i < count; i++) {
            products[i].showItem();
        }
    }

    public Item searchProduct(String name) {
        for (int i = 0; i < count; i++) {
            if (products[i].isAvailable()
                    && products[i].getItemName().equalsIgnoreCase(name)) {
                return products[i];
            }
        }

        return null;
    }

    public void updateStock(String name, int newStock) {
        Item item = searchProduct(name);

        if (item == null) {
            System.out.println("Product not found.");
            return;
        }

        item.setStock(newStock);
        System.out.println("Stock updated successfully.");
    }

    public void deleteProduct(String name) {
        int position = -1;

        for (int i = 0; i < count; i++) {
            if (products[i].getItemName().equalsIgnoreCase(name)) {
                position = i;
                break;
            }
        }

        if (position == -1) {
            System.out.println("Product not found.");
            return;
        }

        products[position].deleteItem();

        for (int i = position; i < count - 1; i++) {
            products[i] = products[i + 1];
        }

        products[count - 1] = null;
        count--;

        System.out.println("Product deleted successfully.");
    }

    public int getCount() {
        return count;
    }

    public void saveProducts() throws java.io.IOException {
        FileManager.saveProducts(products, count);
    }
}