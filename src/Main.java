
import java.util.Scanner;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ProductManager manager = new ProductManager();
        Purchase purchase = new Purchase();

        try {
            System.out.println("===== E-COMMERCE MANAGEMENT SYSTEM =====");

            System.out.print("Enter Vendor Name: ");
            String vendorName = input.nextLine();

            System.out.print("Enter Vendor ID: ");
            int vendorId = input.nextInt();
            input.nextLine();

            System.out.print("Enter Shop Name: ");
            String shopName = input.nextLine();

            Vendor vendor = new Vendor(vendorName, vendorId, shopName);

            System.out.print("Enter Customer Name: ");
            String customerName = input.nextLine();

            System.out.print("Enter Customer ID: ");
            int customerId = input.nextInt();
            input.nextLine();

            System.out.print("Enter Customer Address: ");
            String address = input.nextLine();

            Buyer buyer = new Buyer(customerName, customerId, address);

            int choice;

            do {
                System.out.println("\n===== MAIN MENU =====");
                System.out.println("1. Add Product");
                System.out.println("2. View All Products");
                System.out.println("3. Search Product");
                System.out.println("4. Update Product Stock");
                System.out.println("5. Delete Product");
                System.out.println("6. Place Order");
                System.out.println("7. View Customer Details");
                System.out.println("8. Save Products");
                System.out.println("9. Exit");
                System.out.print("Enter your choice: ");

                choice = input.nextInt();
                input.nextLine();

                try {
                    switch (choice) {

                        case 1:
                            System.out.print("Enter Product Name: ");
                            String name = input.nextLine();

                            System.out.print("Enter Price: ");
                            int price = input.nextInt();

                            System.out.print("Enter Stock: ");
                            int stock = input.nextInt();
                            input.nextLine();

                            if (price < 0 || stock < 0) {
                                throw new ArithmeticException("Price and stock cannot be negative.");
                            }

                            Item item = new Item(name, price, stock);
                            manager.addProduct(item);
                            break;

                        case 2:
                            manager.viewProducts();
                            break;

                        case 3:
                            System.out.print("Enter Product Name to Search: ");
                            String searchName = input.nextLine();

                            Item found = manager.searchProduct(searchName);

                            if (found != null) {
                                found.showItem();
                            } else {
                                System.out.println("Product not found.");
                            }
                            break;

                        case 4:
                            System.out.print("Enter Product Name: ");
                            String updateName = input.nextLine();

                            System.out.print("Enter New Stock: ");
                            int newStock = input.nextInt();
                            input.nextLine();

                            manager.updateStock(updateName, newStock);
                            break;

                        case 5:
                            System.out.print("Enter Product Name to Delete: ");
                            String deleteName = input.nextLine();

                            manager.deleteProduct(deleteName);
                            break;

                        case 6:
                            System.out.print("Enter Product Name to Order: ");
                            String orderName = input.nextLine();

                            Item orderItem = manager.searchProduct(orderName);

                            if (orderItem == null) {
                                System.out.println("Product not found.");
                                break;
                            }

                            System.out.print("Enter Quantity: ");
                            int quantity = input.nextInt();
                            input.nextLine();

                            orderItem.reduceStock(quantity);

                            int total = orderItem.getPrice() * quantity;

                            purchase.placeOrder();
                            purchase.placeOrder(orderName);
                            purchase.placeOrder(orderName, quantity);

                            FileManager.saveOrder(
                                    "Customer: " + buyer.getName()
                                            + " | Product: " + orderName
                                            + " | Quantity: " + quantity
                                            + " | Total: Rs." + total
                            );

                            System.out.println("Total Bill: Rs." + total);
                            break;

                        case 7:
                            buyer.showDetails();
                            break;

                        case 8:
                            manager.saveProducts();
                            break;

                        case 9:
                            System.out.println("Exiting E-Commerce System...");
                            break;

                        default:
                            System.out.println("Invalid choice.");
                    }

                } catch (NullPointerException e) {
                    System.out.println("Error: " + e.getMessage());

                } catch (ArithmeticException e) {
                    System.out.println("Error: " + e.getMessage());

                } catch (ArrayIndexOutOfBoundsException e) {
                    System.out.println("Error: " + e.getMessage());

                } catch (IOException e) {
                    System.out.println("File Error: " + e.getMessage());
                }

            } while (choice != 9);

        } catch (NullPointerException e) {
            System.out.println("Error: " + e.getMessage());

        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());

        } finally {
            input.close();
            System.out.println("Program Ended.");
        }
    }
}
