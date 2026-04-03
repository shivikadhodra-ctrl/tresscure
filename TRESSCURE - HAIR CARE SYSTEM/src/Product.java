import java.util.*;

public class Product {
    String name;
    int price;

    public Product(String name, int price) {
        try {
            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException("Product name cannot be empty");
            }
            if (price < 0) {
                throw new IllegalArgumentException("Product price cannot be negative");
            }

            this.name = name;
            this.price = price;
        } catch (IllegalArgumentException e) {
            System.out.println("Error creating product: " + e.getMessage());
            // Set default values to prevent null pointer exceptions
            this.name = name != null ? name : "Unknown Product";
            this.price = price >= 0 ? price : 0;
        }
    }

    @Override
    public String toString() {
        return name + " - Rs." + price;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Product product = (Product) obj;
        return price == product.price &&
                Objects.equals(name, product.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, price);
    }
}