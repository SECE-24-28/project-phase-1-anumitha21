

import java.io.*;
import java.util.*;

public class ECommerceManager {
    private final List<Product> products = new ArrayList<>();
    private final List<CartItem> cart = new ArrayList<>();

    public ECommerceManager() {
        loadProductsFromFile();
    }

    private void loadProductsFromFile() {
        File file = new File("products.txt");

        if (!file.exists()) {
            System.out.println("products.txt not found. Creating file with default products...");
            loadDefaultProducts();
            saveProductsToFile();
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    products.add(Product.fromCSV(line));
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading products.txt. Loading default products.");
            loadDefaultProducts();
        }
    }

    private void loadDefaultProducts() {
        products.add(new Product(1, "Smartphone", 14999.00));
        products.add(new Product(2, "Laptop", 45999.00));
        products.add(new Product(3, "Wireless Headphones", 2999.00));
        products.add(new Product(4, "Smartwatch", 7999.00));
        products.add(new Product(5, "Gaming Console", 25999.00));
    }

    private void saveProductsToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("products.txt"))) {
            for (Product p : products) {
                writer.write(p.toCSV());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error writing to products.txt: " + e.getMessage());
        }
    }

    public void viewProducts() {
        if (products.isEmpty()) {
            System.out.println("\nNo products available.\n");
            return;
        }

        System.out.println("\nAvailable Products");
        System.out.println("+" + "-".repeat(6) + "+" + "-".repeat(22) + "+" + "-".repeat(16) + "+");
        System.out.printf("| %-4s | %-20s | %-14s |\n", "ID", "Product Name", "Price");
        System.out.println("+" + "-".repeat(6) + "+" + "-".repeat(22) + "+" + "-".repeat(16) + "+");
        for (Product p : products) {
            p.display();
        }
        System.out.println("+" + "-".repeat(6) + "+" + "-".repeat(22) + "+" + "-".repeat(16) + "+");
    }

    public void addToCart(Scanner scanner) {
        System.out.print("Enter Product ID to add to cart: ");
        int id = scanner.nextInt();
        Product selected = null;

        for (Product p : products) {
            if (p.getId() == id) {
                selected = p;
                break;
            }
        }

        if (selected == null) {
            System.out.println("Invalid product ID.");
            return;
        }

        System.out.print("Enter quantity: ");
        int qty = scanner.nextInt();
        if (qty <= 0) {
            System.out.println("Quantity must be at least 1.");
            return;
        }

        for (CartItem item : cart) {
            if (item.getProduct().getId() == id) {
                cart.remove(item);
                cart.add(new CartItem(selected, item.getQuantity() + qty));
                System.out.println("Updated quantity in cart.");
                return;
            }
        }

        cart.add(new CartItem(selected, qty));
        System.out.println("Item added to cart.");
    }

    public void viewCart() {
        if (cart.isEmpty()) {
            System.out.println("\nYour cart is empty.\n");
            return;
        }

        double total = 0;
        System.out.println("\nYour Cart");
        System.out.println("+" + "-".repeat(24) + "+" + "-".repeat(7) + "+" + "-".repeat(16) + "+");
        System.out.printf("| %-20s | %-5s | %-14s |\n", "Product Name", "Qty", "Subtotal");
        System.out.println("+" + "-".repeat(24) + "+" + "-".repeat(7) + "+" + "-".repeat(16) + "+");
        for (CartItem item : cart) {
            item.display();
            total += item.getTotal();
        }
        System.out.println("+" + "-".repeat(24) + "+" + "-".repeat(7) + "+" + "-".repeat(16) + "+");
        System.out.printf("Total Payable: ₹%.2f\n\n", total);
    }

    public void removeFromCart(Scanner scanner) {
        if (cart.isEmpty()) {
            System.out.println("\nYour cart is empty.\n");
            return;
        }

        System.out.print("Enter Product ID to remove from cart: ");
        int id = scanner.nextInt();

        boolean removed = false;
        Iterator<CartItem> iterator = cart.iterator();

        while (iterator.hasNext()) {
            CartItem item = iterator.next();
            if (item.getProduct().getId() == id) {
                iterator.remove();
                removed = true;
                break;
            }
        }

        if (removed) {
            System.out.println("Item removed from cart.");
        } else {
            System.out.println("Product not found in cart.");
        }
    }

    public void checkout(Scanner scanner) {
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }

        viewCart();
        scanner.nextLine(); // consume newline
        System.out.print("Proceed to payment? (yes/no): ");
        String choice = scanner.nextLine().trim().toLowerCase();

        if (choice.equals("yes")) {
            cart.clear();
            System.out.println("Payment successful! Thank you for shopping.");
        } else {
            System.out.println("Checkout cancelled.");
        }
    }
}

