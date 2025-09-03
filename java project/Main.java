import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ECommerceManager manager = new ECommerceManager();

        System.out.println("\n===========================================");
        System.out.println("           Welcome to E-Commerce App        ");
        System.out.println("===========================================\n");

        while (true) {
            System.out.println("\n========== E-COMMERCE APP MENU ==========");
            System.out.println("1. View Products");
            System.out.println("2. Add to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Remove from Cart");
            System.out.println("5. Checkout");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> manager.viewProducts();
                case 2 -> manager.addToCart(scanner);
                case 3 -> manager.viewCart();
                case 4 -> manager.removeFromCart(scanner);
                case 5 -> manager.checkout(scanner);
                case 6 -> {
                    System.out.println("Thank you for visiting! Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid option. Try again.");
            }
        }
    }
}
