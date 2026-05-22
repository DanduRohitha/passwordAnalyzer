
import java.util.regex.Pattern;

public class PasswordAnalyzer {
    public static int evaluateStrength(String password, StringBuilder feedback) {
        int score = 0;
        if (password == null || password.isEmpty()) {
            feedback.append("Password cannot be empty.\n");
            return 0;
        }

        // Rule 1: Length Check
        if (password.length() >= 8) { score++; } 
        else { feedback.append("- Too short (Minimum 8 characters required).\n"); }

        // Rule 2: Uppercase & Lowercase Check
        if (Pattern.compile("[a-z]").matcher(password).find() && Pattern.compile("[A-Z]").matcher(password).find()) { score++; } 
        else { feedback.append("- Include both uppercase and lowercase letters.\n"); }

        // Rule 3: Number Check
        if (Pattern.compile("[0-9]").matcher(password).find()) { score++; } 
        else { feedback.append("- Include at least one number (0-9).\n"); }

        // Rule 4: Special Character Check
        if (Pattern.compile("[!@#$%^&*(),.?\":{}|<>]").matcher(password).find()) { score++; } 
        else { feedback.append("- Include at least one special character (e.g., !, @, #).\n"); }

        // Common pattern penalty
        if (password.toLowerCase().contains("123") || password.toLowerCase().contains("password")) {
            score = Math.max(0, score - 1);
            feedback.append("- Warning: Avoid obvious sequences like '123' or 'password'.\n");
        }
        return score;
    }

    public static String getStrengthLabel(int score) {
        return switch (score) {
            case 4 -> "Very Strong 💪";
            case 3 -> "Strong 👍";
            case 2 -> "Moderate 😐";
            default -> "Weak ⚠️";
        };
    }
}