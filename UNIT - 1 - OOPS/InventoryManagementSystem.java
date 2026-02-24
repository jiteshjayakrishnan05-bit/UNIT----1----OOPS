import java.util.Scanner;

class Product {

    int productId;
    String productName;
    String category;
    int quantity;
    double price;

    Product(int productId, String productName, String category, int quantity, double price) {

        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.quantity = quantity;
        this.price = price;

    }

    void display() {
        System.out.println(
            productId + "  " +productName + "  " +category + "  " +quantity + "  " +price);
    }
}

public class InventoryManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of products: ");
        int n = sc.nextInt();

        Product[] products = new Product[n];

        // Input product details
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Product " + (i + 1));

            System.out.print("Product ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Product Name: ");
            String name = sc.nextLine();

            System.out.print("Category: ");
            String category = sc.nextLine();

            System.out.print("Quantity: ");
            int quantity = sc.nextInt();

            System.out.print("Price: ");
            double price = sc.nextDouble();

            products[i] = new Product(id, name, category, quantity, price);
        }

        // Display products
        System.out.println("\nInventory Details:");
        for (int i = 0; i < n; i++) {
            products[i].display();
        }

        sc.close();
    }
}



