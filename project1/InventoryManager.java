package project1;

import java.util.Scanner;

public class InventoryManager {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ProductDAO dao = new ProductDAO();

        System.out.print("Enter number of products: ");
        int n = sc.nextInt();
        sc.nextLine();

        for(int i = 0; i < n; i++) {

            System.out.println("\nProduct " + (i + 1));

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Current Stock: ");
            int stock = sc.nextInt();

            System.out.print("Reorder Level: ");
            int reorder = sc.nextInt();

            System.out.print("Maximum Capacity: ");
            int capacity = sc.nextInt();

            sc.nextLine();

            Product product =
                    new Product(name, stock, reorder, capacity);

            dao.saveProduct(product);
        }

        dao.displayInventoryReport();

        sc.close();
    }
}