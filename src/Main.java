import dao.ProductDAO;
import model.Product;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- SUPERMARKET MENU ---");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Update Quantity");
            System.out.println("4. Delete Product");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            try {
                switch (choice) {

                    case 1:
                        sc.nextLine(); // clear buffer
                        System.out.print("Enter product name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter price: ");
                        double price = sc.nextDouble();

                        System.out.print("Enter quantity: ");
                        int qty = sc.nextInt();

                        dao.addProduct(new Product(name, price, qty));
                        System.out.println("✅ Product added successfully!");
                        break;

                    case 2:
                        List<Product> products = dao.getAllProducts();
                        System.out.println("\nID | NAME | PRICE | QTY");
                        for (Product p : products) {
                            System.out.println(
                                    p.getId() + " | " +
                                            p.getName() + " | " +
                                            p.getPrice() + " | " +
                                            p.getQuantity()
                            );
                        }
                        break;

                    case 3:
                        System.out.print("Enter product ID: ");
                        int id = sc.nextInt();

                        System.out.print("Enter new quantity: ");
                        int newQty = sc.nextInt();

                        dao.updateQuantity(id, newQty);
                        System.out.println("✅ Quantity updated!");
                        break;

                    case 4:
                        System.out.print("Enter product ID to delete: ");
                        int delId = sc.nextInt();

                        dao.deleteProduct(delId);
                        System.out.println("✅ Product deleted!");
                        break;

                    case 5:
                        System.out.println("👋 Exiting application...");
                        System.exit(0);
                        break;

                    default:
                        System.out.println("❌ Invalid choice!");
                }

            } catch (Exception e) {
                System.out.println("❌ Error: " + e.getMessage());
            }
        }
    }
}


