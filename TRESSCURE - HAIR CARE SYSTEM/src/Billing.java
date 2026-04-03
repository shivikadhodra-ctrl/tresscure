import java.util.*;

public class Billing {
    private User user;
    private String[] address = new String[7];
    private final String[] addressLabels = {
            "Country/Region", "House No/Area", "Locality/Landmark",
            "Pincode", "City", "State", "Address Type"
    };

    public Billing(User user) {
        try {
            if (user == null) {
                throw new IllegalArgumentException("User cannot be null");
            }
            this.user = user;
        } catch (IllegalArgumentException e) {
            System.out.println("Error in billing initialization: " + e.getMessage());
            // Default to empty user if needed
            this.user = new User();
        }
    }

    public void collectAddress(Scanner sc) {
        try {
            System.out.println("\nPlease enter billing address:");
            String[] prompts = {
                    "Country/Region:", "House No/Area:", "Locality/Landmark:",
                    "Pincode:", "City:", "State:", "Address Type (Home/Work/Other):"
            };

            for (int i = 0; i < prompts.length; i++) {
                boolean validInput = false;
                while (!validInput) {
                    try {
                        System.out.print(prompts[i] + " ");
                        String input = sc.nextLine().trim();

                        // Validate input based on field type
                        if (input.isEmpty()) {
                            throw new IllegalArgumentException("Field cannot be empty");
                        }

                        // Special validation for pincode (index 3)
                        if (i == 3 && !input.matches("\\d+")) {
                            throw new IllegalArgumentException("Pincode should contain only digits");
                        }

                        address[i] = input;
                        validInput = true;
                    } catch (IllegalArgumentException e) {
                        System.out.println("Invalid input: " + e.getMessage());
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }
            }
            System.out.println("Address collected successfully!");
        } catch (Exception e) {
            System.out.println("Error collecting address: " + e.getMessage());
        }
    }

    public void generateBill(List<Product> products, Scanner sc) {
        try {
            if (products == null || products.isEmpty()) {
                System.out.println("No products selected for billing.");
                return;
            }

            // Check if address is complete
            boolean addressComplete = true;
            for (String addressPart : address) {
                if (addressPart == null || addressPart.trim().isEmpty()) {
                    addressComplete = false;
                    break;
                }
            }

            if (!addressComplete) {
                System.out.println("Complete address information is required for billing.");
                collectAddress(sc);
            }

            // Calculate total with validation
            int total = 0;
            try {
                total = products.stream()
                        .filter(Objects::nonNull)
                        .mapToInt(p -> p.price)
                        .sum();
            } catch (Exception e) {
                System.out.println("Error calculating total: " + e.getMessage());
            }

            // Display bill
            System.out.println("\n=========== BILL ===========");
            System.out.println("Customer: " + (user != null ? user.name : "Unknown"));
            System.out.println("\nDelivery Address:");

            for (int i = 0; i < address.length; i++) {
                if (address[i] != null && !address[i].trim().isEmpty()) {
                    System.out.println(addressLabels[i] + ": " + address[i]);
                }
            }

            System.out.println("\nProducts:");
            for (Product p : products) {
                if (p != null) {
                    System.out.println("- " + p.name + ": Rs. " + p.price);
                }
            }

            System.out.println("\nTotal Amount: Rs. " + total);

            // Payment confirmation with validation
            boolean validResponse = false;
            while (!validResponse) {
                try {
                    System.out.print("Proceed to pay? (Yes/No): ");
                    String pay = sc.nextLine().trim();

                    if (pay.equalsIgnoreCase("Yes")) {
                        System.out.println("Payment Successful. Thank you for choosing TRESSCURE!");
                        validResponse = true;
                    } else if (pay.equalsIgnoreCase("No")) {
                        System.out.println("Payment Cancelled. Goodbye!");
                        validResponse = true;
                    } else {
                        throw new IllegalArgumentException("Please enter 'Yes' or 'No'");
                    }
                } catch (IllegalArgumentException e) {
                    System.out.println("Invalid input: " + e.getMessage());
                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
        } catch (Exception e) {
            System.out.println("Error generating bill: " + e.getMessage());
        }
    }
}