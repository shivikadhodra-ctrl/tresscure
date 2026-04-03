import java.util.*;

public class QuestionnaireManager {
    private List<String> answers = new ArrayList<>();
    private static final char FIRST_OPTION = 'a';

    public void askAllQuestions(Scanner sc) {
        String[] questions = {
                "Stage of Hair Loss",
                "Area of Hair Loss",
                "History of Hair Fall",
                "Medical Conditions in last 1 year",
                "Do you have dandruff?",
                "How well do you sleep?",
                "How stressed are you?",
                "Do you feel constipated?",
                "Do you feel gas, acidity or bloating?",
                "Energy levels?",
                "Currently on any supplements?",
                "Any health issues?"
        };

        String[][] options = {
                {"Minimal", "Slight recession", "Deeper recession", "Larger bald spot", "Narrower band", "Joined bald areas", "Horseshoe pattern"},
                {"Front only", "Top only", "Both front and top"},
                {"None", "Mother side", "Father side", "Both"},
                {"Weight changes", "Severe illness", "Surgery", "None"},
                {"Mild", "No", "Heavy", "Psoriasis", "Seborrheic Dermatitis"},
                {"6-8 hrs", "Disturbed", "Difficulty falling asleep"},
                {"None", "Low", "High", "Moderate"},
                {"No/Rare", "Yes", "Unsatisfactory", "IBS"},
                {"Yes", "No"},
                {"Always high", "Always low", "Low to high", "Low at night", "Low in afternoon"},
                {"Yes", "No", "Not sure"},
                {"None", "Low BP", "High BP", "Thyroid", "Cholesterol", "Low iron"}
        };

        for (int i = 0; i < questions.length; i++) {
            try {
                System.out.println((i + 1) + ". " + questions[i]);
                // Display answer options
                for (int j = 0; j < options[i].length; j++) {
                    System.out.println("   " + (char)(FIRST_OPTION + j) + ". " + options[i][j]);
                }

                String selectedOption = getValidOption(sc, options[i].length);
                answers.add(options[i][selectedOption.charAt(0) - FIRST_OPTION]);
                System.out.println();
            } catch (Exception e) {
                System.out.println("Error processing question " + (i + 1) + ": " + e.getMessage());
                // Retry this question
                i--;
            }
        }
    }

    /**
     * Gets a valid option from the user
     * @param sc Scanner for input
     * @param optionCount Number of available options
     * @return A valid option string
     */
    private String getValidOption(Scanner sc, int optionCount) {
        char lastOption = (char)(FIRST_OPTION + optionCount - 1);

        while (true) {
            try {
                System.out.print("Choose an option [" + FIRST_OPTION + "-" + lastOption + "]: ");
                String input = sc.nextLine().trim().toLowerCase();

                if (input.length() != 1) {
                    throw new IllegalArgumentException("Please enter a single character");
                }

                char selection = input.charAt(0);
                if (selection < FIRST_OPTION || selection > lastOption) {
                    throw new IllegalArgumentException("Please enter an option between " +
                            FIRST_OPTION + " and " + lastOption);
                }

                return input;
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid input: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error occurred: " + e.getMessage());
            }
        }
    }

    public List<String> getAnswers() {
        if (answers == null || answers.isEmpty()) {
            return new ArrayList<>(); // Return empty list instead of null
        }
        return new ArrayList<>(answers); // Return a copy to prevent modification
    }
}