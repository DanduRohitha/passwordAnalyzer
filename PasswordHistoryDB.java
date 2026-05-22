
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashSet;
import java.util.Set;

public class PasswordHistoryDB {
    private final Set<String> mockDatabaseTable = new HashSet<>();

    public PasswordHistoryDB() {
        // Pre-simulate an old password stored in history
        saveToHistory("OldPassword123!");
    }

    // Cryptographic SHA-256 Hashing Process
    private String hashSHA256(String input) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(input.getBytes(StandardCharsets.UTF_8));
            StringBuilder hexString = new StringBuilder();
            for (byte b : hashBytes) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Hashing algorithm missing", e);
        }
    }

    public boolean isAlreadyUsed(String password) {
        return mockDatabaseTable.contains(hashSHA256(password));
    }

    public void saveToHistory(String password) {
        mockDatabaseTable.add(hashSHA256(password));
    }
}