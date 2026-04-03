import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = null;
        try {
            sc = new Scanner(System.in);
            displayWelcomeMessage();

            // User details collection
            User user = new User();
            try {
                user.collectDetails(sc);
            } catch (Exception e) {
                System.out.println("Error collecting user details: " + e.getMessage());
                System.out.println("Using default user information.");
                user = createDefaultUser();
            }

            // Questionnaire
            QuestionnaireManager questionnaireManager = new QuestionnaireManager();
            try {
                questionnaireManager.askAllQuestions(sc);
            } catch (Exception e) {
                System.out.println("Error in questionnaire: " + e.getMessage());
                System.out.println("Using default answers for analysis.");
            }

            // Prognosis report
            try {
                PrognosisReport report = new PrognosisReport(user, questionnaireManager.getAnswers());
                report.generateReport();
            } catch (Exception e) {
                System.out.println("Error generating prognosis report: " + e.getMessage());
            }

            // Product management
            ProductManager productManager = null;
            try {
                productManager = new ProductManager();
                productManager.manageProducts(sc);
            } catch (Exception e) {
                System.out.println("Error in product management: " + e.getMessage());
                System.out.println("Unable to proceed with product selection.");
                return;
            }

            // Billing
            try {
                if (productManager != null && !productManager.getSelectedProducts().isEmpty()) {
                    Billing billing = new Billing(user);
                    billing.collectAddress(sc);
                    billing.generateBill(productManager.getSelectedProducts(), sc);
                } else {
                    System.out.println("No products selected for billing.");
                }
            } catch (Exception e) {
                System.out.println("Error in billing process: " + e.getMessage());
            }

            System.out.println("\nThank you for using TRESSCURE Hair Care System!");

        } catch (Exception e) {
            System.out.println("An unexpected error occurred in the application: " + e.getMessage());
        } finally {
            // Close resources properly
            if (sc != null) {
                try {
                    sc.close();
                } catch (Exception e) {
                    System.out.println("Error closing scanner: " + e.getMessage());
                }
            }
        }
    }

    /**
     * Creates a default user when user data collection fails
     */
    private static User createDefaultUser() {
        User defaultUser = new User();
        defaultUser.name = "Guest User";
        defaultUser.age = 30;
        defaultUser.gender = "Not specified";
        defaultUser.mobile = "0000000000";
        return defaultUser;
    }

    /**
     * Displays welcome message for the application
     */
    private static void displayWelcomeMessage() {
        try {
            System.out.println("\n\t***************************************");
            System.out.println("\t       Welcome to TRESSCURE");
            System.out.println("\tA Personalized Hair Care System");
            System.out.println("\t***************************************\n");
        } catch (Exception e) {
            System.out.println("Error displaying welcome message: " + e.getMessage());
        }
    }
}