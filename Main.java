
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PasswordHistoryDB db = new PasswordHistoryDB();

        System.out.println("=========================================");
        System.out.println("   🔒 PASSWORD STRENGTH ANALYZER TOOL   ");
        System.out.println("=========================================");
        System.out.println("*Note: 'OldPassword123!' is already saved in history.");

        while (true) {
            System.out.print("\nEnter password to test (or type 'exit'): ");
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Exiting application. Stay secure!");
                break;
            }

            // 1. Check DB Reuse Rule
            if (db.isAlreadyUsed(input)) {
                System.out.println("❌ ERROR: Database match found! You cannot reuse old passwords.");
                System.out.println("💡 Try this secure alternative instead: " + PasswordGenerator.suggestAlternative(input));
                continue;
            }

            // 2. Run Strength Analyzer
            StringBuilder feedback = new StringBuilder();
            int score = PasswordAnalyzer.evaluateStrength(input, feedback);
            String rating = PasswordAnalyzer.getStrengthLabel(score);

            System.out.println("\n--- Analysis Report ---");
            System.out.println("Score: " + score + "/4 -> " + rating);

            if (score < 4) {
                System.out.print(feedback.toString());
                System.out.println("💡 Recommendation: " + PasswordGenerator.suggestAlternative(input));
            } else {
                System.out.println("✨ Excellent! This password meets all security baselines.");
                db.saveToHistory(input); // Add to database history
                System.out.println("✅ Password successfully accepted and saved to database history.");
            }
        }
        scanner.close();
    }
}