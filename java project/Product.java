public class Product {
    private final int id;
    private final String name;
    private final double price;

    public Product(int intId, String name, double price) {
        this.id = intId;
        this.name = name;
        this.price = price;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }

    public String toCSV() {
        return id + "," + name + "," + price;
    }

    public static Product fromCSV(String line) {
        String[] parts = line.split(",");
        return new Product(
            Integer.parseInt(parts[0]),
            parts[1],
            Double.parseDouble(parts[2])
        );
    }

    public void display() {
        System.out.printf("| %-4d | %-20s | %12.2f |\n", id, name, price);
    }
}

