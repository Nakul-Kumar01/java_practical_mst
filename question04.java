
import java.util.*;

// Custom Exception for Product not found
class ProductNotFoundException extends Exception {
    public ProductNotFoundException(String message) {
        super(message);
    }
}

public class ProductHashMap {

    private static HashMap<String, Double> productMap = new HashMap<>();

    // Add product
    public static void addProduct(String id, double price) {
        productMap.put(id, price);
    }

    // Apply discount
    public static void applyDiscount(String id, double percentage)
            throws ProductNotFoundException, IllegalArgumentException {
        
        if (!productMap.containsKey(id)) {
            throw new ProductNotFoundException("Error: Product ID not found!");
        }
        if (percentage < 0 || percentage > 100) {
            throw new IllegalArgumentException("Error: Discount percentage must be between 0 and 100!");
        }

        double oldPrice = productMap.get(id);
        double newPrice = oldPrice - (oldPrice * percentage / 100);
        productMap.put(id, newPrice);
        System.out.println("New price for " + id + ": $" + newPrice);
    }

    // Display all products
    public static void displayProducts() {
        for (Map.Entry<String, Double> entry : productMap.entrySet()) {
            System.out.println("Product ID: " + entry.getKey() + ", Price: $" + entry.getValue());
        }
    }

    public static void main(String[] args) {
        System.out.println("Adding products:");
        addProduct("P001", 50.0);
        addProduct("P002", 100.0);
        displayProducts();

        try {
            System.out.println("\nApplying 20% discount to P001...");
            applyDiscount("P001", 20);

            System.out.println("\nApplying 150% discount to P002...");
            applyDiscount("P002", 150);

            System.out.println("\nApplying discount to P999...");
            applyDiscount("P999", 10);
        } catch (ProductNotFoundException | IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
