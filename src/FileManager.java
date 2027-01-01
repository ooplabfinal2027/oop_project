import java.io.FileWriter;
import java.io.IOException;

class FileManager {

    public static void saveProducts(Item[] products, int count)
            throws IOException {

        FileWriter file = new FileWriter("products.txt");

        try {
            for (int i = 0; i < count; i++) {
                file.write(
                        products[i].getItemName()
                                + " | Rs. " + products[i].getPrice()
                                + " | Stock: " + products[i].getStock()
                                + "\n"
                );
            }

            System.out.println("Products saved successfully.");

        } finally {
            file.close();
        }
    }

    public static void saveOrder(String details) throws IOException {
        FileWriter file = new FileWriter("orders.txt", true);

        try {
            file.write(details + "\n");
            System.out.println("Record saved successfully.");

        } finally {
            file.close();
        }
    }

    public static String getDetail(String[] details, int index)
            throws ArrayIndexOutOfBoundsException {

        return details[index];
    }
}