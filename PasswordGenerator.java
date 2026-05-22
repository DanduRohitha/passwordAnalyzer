
import java.security.SecureRandom;

public class PasswordGenerator {
    private static final String ALL_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*()";
    private static final SecureRandom random = new SecureRandom();

    public static String suggestAlternative(String currentPassword) {
        StringBuilder suggestion = new StringBuilder(currentPassword);
        // Pad out short passwords safely
        while (suggestion.length() < 10) {
            suggestion.append(ALL_CHARS.charAt(random.nextInt(ALL_CHARS.length())));
        }
        // Force add a safe variation ending
        suggestion.append("!9Zs");
        return suggestion.toString().replace("123", "x7R").replace("password", "P@ssW0rd");
    }
}