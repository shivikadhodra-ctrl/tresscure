import java.util.List;

public class PrognosisReport {
    private User user;
    private List<String> answers;

    public PrognosisReport(User user, List<String> answers) {
        try {
            if (user == null) {
                throw new IllegalArgumentException("User cannot be null");
            }
            if (answers == null) {
                throw new IllegalArgumentException("Answers cannot be null");
            }
            this.user = user;
            this.answers = answers;
        } catch (IllegalArgumentException e) {
            System.out.println("Error in prognosis report initialization: " + e.getMessage());
            // Initialize with defaults to prevent NullPointerException
            this.user = user != null ? user : new User();
            this.answers = answers != null ? answers : List.of();
        }
    }

    public void generateReport() {
        try {
            System.out.println("\n================ PROGNOSIS REPORT ================");

            // Safe user information display
            String userName = (user != null && user.name != null) ? user.name : "Unknown";
            String userAge = (user != null) ? String.valueOf(user.age) : "Unknown";
            String userGender = (user != null && user.gender != null) ? user.gender : "Unknown";

            System.out.println("User: " + userName + " | Age: " + userAge + " | Gender: " + userGender);

            // Safe answers display
            if (answers != null && !answers.isEmpty()) {
                for (int i = 0; i < answers.size(); i++) {
                    String answer = answers.get(i);
                    if (answer != null) {
                        System.out.println((i + 1) + ". " + answer);
                    } else {
                        System.out.println((i + 1) + ". No answer provided");
                    }
                }

                // Generate analysis based on answers
                analyzeAndDisplayResults();
            } else {
                System.out.println("No questionnaire answers available for analysis.");
            }

            System.out.println("===================================================\n");
        } catch (Exception e) {
            System.out.println("Error generating prognosis report: " + e.getMessage());
        }
    }

    private void analyzeAndDisplayResults() {
        try {
            System.out.println("===================================================\n");
            System.out.println("Root Cause Inference: Based on your inputs, the following factors might be contributing to hair loss:");

            // Analyze answers to provide more specific insights
            boolean stressDetected = false;
            boolean dietIssuesDetected = false;
            boolean sleepIssuesDetected = false;
            boolean medicalIssuesDetected = false;
            boolean geneticFactorsDetected = false;

            // Check answers for specific indicators
            for (String answer : answers) {
                if (answer == null) continue;

                if (answer.contains("High") && answers.indexOf(answer) == 6) {
                    stressDetected = true;
                }

                if (answer.equals("Always low") || answer.equals("Low to high") ||
                        answer.equals("Low at night") || answer.equals("Low in afternoon")) {
                    dietIssuesDetected = true;
                }

                if (answer.equals("Disturbed") || answer.equals("Difficulty falling asleep")) {
                    sleepIssuesDetected = true;
                }

                if (answer.equals("Weight changes") || answer.equals("Severe illness") ||
                        answer.equals("Surgery") || answer.equals("Thyroid") ||
                        answer.equals("Low iron")) {
                    medicalIssuesDetected = true;
                }

                if (answer.equals("Mother side") || answer.equals("Father side") ||
                        answer.equals("Both")) {
                    geneticFactorsDetected = true;
                }
            }

            // Display detected factors
            if (stressDetected) {
                System.out.println("- Stress levels: High stress can affect hormone levels and contribute to hair loss");
            }

            if (dietIssuesDetected) {
                System.out.println("- Dietary factors: Nutritional deficiencies may be affecting hair health");
            }

            if (sleepIssuesDetected) {
                System.out.println("- Sleep quality: Poor sleep can impact hormone regulation and hair growth cycles");
            }

            if (medicalIssuesDetected) {
                System.out.println("- Medical conditions: Your health history suggests potential medical causes");
            }

            if (geneticFactorsDetected) {
                System.out.println("- Genetic predisposition: Family history indicates possible genetic factors");
            }

            // If no specific factors detected
            if (!stressDetected && !dietIssuesDetected && !sleepIssuesDetected &&
                    !medicalIssuesDetected && !geneticFactorsDetected) {
                System.out.println("- Multiple factors may be contributing to your condition");
            }

            System.out.println("\nRecommendation: Consider consulting with a dermatologist or trichologist for personalized treatment options.");
        } catch (Exception e) {
            System.out.println("Error analyzing results: " + e.getMessage());
        }
    }
}