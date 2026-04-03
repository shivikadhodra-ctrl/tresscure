import java.util.*;

public class ProductManager {
    private Stack<Product> productStack = new Stack<>();
    private List<Product> selectedProducts = new ArrayList<>();

    public ProductManager() {
        try {
            // Initialize product stack
            productStack.push(new Product("Anti-dandruff shampoo", 250));
            productStack.push(new Product("Minoxidil 5%", 500));
            productStack.push(new Product("Health Tatva tablets", 300));
            productStack.push(new Product("Hair vitamin with BIOTIN", 400));
            productStack.push(new Product("Hair Ras", 200));
            productStack.push(new Product("Scalp oil 50ml", 150));
        } catch (Exception e) {
            System.out.println("Error initializing products: " + e.getMessage());
        }
    }

    public void manageProducts(Scanner sc) {
        boolean running = true;
        while (running) {
            try {
                displayProductMenu();
                int choice = getValidIntInput(sc, "Enter your choice (1-5): ", 1, 5);

                switch (choice) {
                    case 1 -> displayAvailableProducts();
                    case 2 -> addProductToCart(sc);
                    case 3 -> removeProductFromCart(sc);
                    case 4 -> displayCartItems();
                    case 5 -> running = false;
                }
            } catch (Exception e) {
                System.out.println("Error in product management: " + e.getMessage());
                System.out.println("Please try again.");
            }
        }
    }

    private void displayProductMenu() {
        System.out.println("\n--- Product Menu (CRUD) ---");
        System.out.println("1. View Products");
        System.out.println("2. Add to Cart");
        System.out.println("3. Remove from Cart");
        System.out.println("4. View Cart");
        System.out.println("5. Exit Product Menu");
    }

    private void displayAvailableProducts() {
        try {
            if (productStack.isEmpty()) {
                System.out.println("No products available.");
                return;
            }

            System.out.println("Available Products:");
            int index = 1;
            for (Product p : productStack) {
                System.out.println(index++ + ". " + p.name + " - Rs." + p.price);
            }
        } catch (Exception e) {
            System.out.println("Error displaying products: " + e.getMessage());
        }
    }

    private void addProductToCart(Scanner sc) {
        try {
            if (productStack.isEmpty()) {
                System.out.println("No products available to add.");
                return;
            }

            displayAvailableProducts();
            int productCount = productStack.size();
            int num = getValidIntInput(sc, "Enter product number to add: ", 1, productCount);

            selectedProducts.add(productStack.get(num - 1));
            System.out.println("Added to cart: " + productStack.get(num - 1).name);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: Invalid product number.");
        } catch (Exception e) {
            System.out.println("Error adding product: " + e.getMessage());
        }
    }

    private void removeProductFromCart(Scanner sc) {
        try {
            if (selectedProducts.isEmpty()) {
                System.out.println("Your cart is empty.");
                return;
            }

            displayCartItems();
            int cartSize = selectedProducts.size();
            int num = getValidIntInput(sc, "Enter product number to remove from cart: ", 1, cartSize);

            Product removedProduct = selectedProducts.remove(num - 1);
            System.out.println("Removed from cart: " + removedProduct.name);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: Invalid product number.");
        } catch (Exception e) {
            System.out.println("Error removing product: " + e.getMessage());
        }
    }

    private void displayCartItems() {
        try {
            if (selectedProducts.isEmpty()) {
                System.out.println("Your cart is empty.");
                return;
            }

            System.out.println("Cart Items:");
            int i = 1;
            for (Product p : selectedProducts) {
                System.out.println(i++ + ". " + p.name + " - Rs." + p.price);
            }

            // Display total amount
            int total = selectedProducts.stream().mapToInt(p -> p.price).sum();
            System.out.println("Total: Rs. " + total);
        } catch (Exception e) {
            System.out.println("Error displaying cart: " + e.getMessage());
        }
    }

    /**
     * Gets a valid integer input from the user within a specified range
     */
    private int getValidIntInput(Scanner sc, String prompt, int min, int max) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = sc.nextLine().trim();
                int value = Integer.parseInt(input);

                if (value < min || value > max) {
                    throw new IllegalArgumentException("Please enter a number between " + min + " and " + max);
                }

                return value;
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    public List<Product> getSelectedProducts() {
        return new ArrayList<>(selectedProducts); // Return a copy to prevent external modification
    }
}