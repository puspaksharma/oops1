import java.util.Scanner;

public class PasswordChecker {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=== Password Strength Checker ===");
        System.out.print("Enter the Password: ");
        String pwd = input.nextLine();

        int strengthScore = 0;

        boolean hasMinLength = pwd.length() >= 8;
        boolean hasUpperCase = pwd.matches(".*[A-Z].*");
        boolean hasLowerCase = pwd.matches(".*[a-z].*");
        boolean hasDigit = pwd.matches(".*[0-9].*");
        boolean hasSpecial = pwd.matches(".*[@#$%^&+=].*");

        if (hasMinLength)
            strengthScore++;
        if (hasUpperCase)
            strengthScore++;
        if (hasLowerCase)
            strengthScore++;
        if (hasDigit)
            strengthScore++;
        if (hasSpecial)
            strengthScore++;

        System.out.println("\nPassword Analysis Result:");

        String strength;
        if (strengthScore <= 2) {
            strength = "Weak";
        } else if (strengthScore <= 4) {
            strength = "Medium";
        } else {
            strength = "Strong";
        }

        System.out.println("Password Strength: " + strength);

        if (strengthScore == 5) {
            System.out.println("Congratulations! Your password is strong.");
        }

        input.close();
    }
}