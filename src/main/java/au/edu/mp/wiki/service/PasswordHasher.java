package au.edu.mp.wiki.service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

/**
 * Hashes plain text passwords before they are saved or compared.
 * <p>
 * A fixed salt is mixed into the password so two identical passwords do not
 * produce the same digest, and the stored value cannot be reversed back to
 * the plain text. This is a teaching-level scheme; production systems would
 * use BCrypt/Argon2 instead of plain SHA-256.
 */
public final class PasswordHasher {

    // Simple app-wide salt used to protect demo accounts.
    private static final String SALT = "wiki-bit235-salt";

    private PasswordHasher() {
    }

    /**
     * Hashes the supplied plain text password.
     *
     * @param plainText the password typed by the user
     * @return lowercase hex SHA-256 digest of salt + password
     */
    public static String hash(String plainText) {
        String input = SALT + plainText;
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = digest.digest(input.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(bytes);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 is not available", e);
        }
    }

    /**
     * Checks a typed password against the stored hash without revealing the
     * original password.
     *
     * @param plainText  password submitted on the login form
     * @param storedHash hash saved for the account
     * @return true only when both hashes match
     */
    public static boolean matches(String plainText, String storedHash) {
        if (plainText == null || storedHash == null) {
            return false;
        }
        return hash(plainText).equals(storedHash);
    }
}
