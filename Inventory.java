class Product {
    // Instance fields
    private String name;
    private String category;
    private double price;
    private int quantity;

    // Static field
    private static int totalProductsCreated = 0;

    // 2-arg constructor
    public Product(String name, String category) {
        this.name = name;
        this.category = category;
        this.price = 0.0;
        this.quantity = 0;
        totalProductsCreated++; // increment ONCE here
    }

    // 4-arg constructor (delegates)
    public Product(String name, String category, double price, int quantity) {
        this(name, category); // constructor chaining
        this.price = price;
        this.quantity = quantity;
    }

    // Returns price * quantity
    public double getTotalValue() {
        return price * quantity;
    }

    // Apply discount safely
    public void applyDiscount(double percent) {
        price = Math.max(0.0, price * (1 - percent / 100));
    }

    // Returns formatted label
    public String getLabel() {
        String status = isInStock() ? "IN STOCK" : "OUT OF STOCK";
        return String.format(
                "%-13s %-25s %10.2f %5d %12.2f %15s",
                category.toUpperCase(),
                name,
                price,
                quantity,
                getTotalValue(),
                status
        );
    }

    // Stock check
    public boolean isInStock() {
        return quantity > 0;
    }

    // Static getter
    public static int getTotalProductsCreated() {
        return totalProductsCreated;
    }

    // Getter for name (needed for summary)
    public String getName() {
        return name;
    }
}

public class Inventory {
    public static void main(String[] args) {

        // Create products
        Product laptop = new Product("Laptop", "Electronics", 1200.00, 5);
        Product tshirt = new Product("T-Shirt", "Clothing", 15.00, 20);
        Product book = new Product("Java Programming", "Books", 45.00, 0);
        Product rice = new Product("Rice", "Food", 32.50, 10);

        // Apply 10% discount to laptop
        laptop.applyDiscount(10);

        // Store in array
        Product[] products = {laptop, tshirt, book, rice};

        // Print header
        System.out.println("============================================================");
        System.out.println("           CS 234 — PRODUCT INVENTORY REPORT");
        System.out.println("============================================================");

        double totalInventoryValue = 0.0;

        // Reference variable for most valuable product
        Product mostValuable = products[0];

        // Loop through products
        for (Product p : products) {
            System.out.println(p.getLabel());

            totalInventoryValue += p.getTotalValue();

            if (p.getTotalValue() > mostValuable.getTotalValue()) {
                mostValuable = p; // reference reassignment
            }
        }

        // Print summary
        System.out.println("============================================================");
        System.out.println("Total Products Created :  " + Product.getTotalProductsCreated());
        System.out.printf("Total Inventory Value  :  %.2f%n", totalInventoryValue);
        System.out.printf("Most Valuable Product  :  %s  (%.2f)%n",
                mostValuable.getName(),
                mostValuable.getTotalValue());
        System.out.println("============================================================");
    }
}