public class CartItem {
    private final Product product;
    private final int quantity;

    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public double getTotal() { return product.getPrice() * quantity; }

    public void display() {
        System.out.printf("| %-20s | %-5d | %12.2f |\n", 
            product.getName(), quantity, getTotal());
    }
}

