package lk.orm.project01.util;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordUtil {

    // BCrypt work factor (cost) — higher = slower but more secure
    private static final int BCRYPT_ROUNDS = 12;

    // Private constructor — utility class, not instantiable
    private PasswordUtil() {}

    /**
     * Hashes a plain-text password using BCrypt.
     *
     * @param plainPassword the raw password to hash
     * @return BCrypt hashed password string
     */
    public static String hashPassword(String plainPassword) {
        if (plainPassword == null || plainPassword.isEmpty()) {
            throw new IllegalArgumentException("Password cannot be null or empty.");
        }
        String salt = BCrypt.gensalt(BCRYPT_ROUNDS);
        return BCrypt.hashpw(plainPassword, salt);
    }

    /**
     * Verifies a plain-text password against a BCrypt hash.
     *
     * @param plainPassword  the raw password to verify
     * @param hashedPassword the stored BCrypt hash
     * @return true if the password matches, false otherwise
     */
    public static boolean checkPassword(String plainPassword, String hashedPassword) {
        if (plainPassword == null || hashedPassword == null) {
            return false;
        }
        return BCrypt.checkpw(plainPassword, hashedPassword);
    }
}
