import java.util.Scanner;

public class User {
    String name;
    int age;
    String gender;
    String mobile;

    public void collectDetails(Scanner sc) {
        try {
            System.out.print("Enter your name: ");
            name = sc.nextLine();
            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException("Name cannot be empty");
            }

            boolean validAge = false;
            while (!validAge) {
                try {
                    System.out.print("Enter your age: ");
                    String ageInput = sc.nextLine();
                    age = Integer.parseInt(ageInput);
                    if (age <= 0 || age > 120) {
                        throw new IllegalArgumentException("Please enter a valid age between 1 and 120");
                    }
                    validAge = true;
                } catch (NumberFormatException e) {
                    System.out.println("Error: Please enter a valid number for age");
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }

            System.out.print("Enter your gender: ");
            gender = sc.nextLine();
            if (gender == null || gender.trim().isEmpty()) {
                throw new IllegalArgumentException("Gender cannot be empty");
            }

            boolean validMobile = false;
            while (!validMobile) {
                System.out.print("Enter your mobile number: ");
                mobile = sc.nextLine();
                if (mobile == null || mobile.trim().isEmpty()) {
                    System.out.println("Error: Mobile number cannot be empty");
                } else if (!mobile.matches("\\d+")) {
                    System.out.println("Error: Mobile number should contain only digits");
                } else if (mobile.length() < 10) {
                    System.out.println("Error: Mobile number should be at least 10 digits");
                } else {
                    validMobile = true;
                }
            }

            System.out.println("\nTake your personalized test with TRESSCURE:\n");
        } catch (IllegalArgumentException e) {
            System.out.println("Error in user details: " + e.getMessage());
            System.out.println("Please try again");
            collectDetails(sc);  // Recursive call to retry
        } catch (Exception e) {
            System.out.println("Unexpected error occurred: " + e.getMessage());
            System.out.println("Please try again");
            collectDetails(sc);  // Recursive call to retry
        }
    }
}