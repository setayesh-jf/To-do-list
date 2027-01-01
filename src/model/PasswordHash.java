package model;



import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.util.Base64;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/**
 * Value Object representing a salted password hash.
 * The plain password is never stored.
 */
public record PasswordHash(String salt, String hash) {

    public static final int MIN_PASSWORD_LENGTH = 8;

    private static final int SALT_BYTES = 16;
    private static final int ITERATIONS = 65_536;
    private static final int KEY_BITS = 256;

    private static final String ALGORITHM =
            "PBKDF2WithHmacSHA256";

    private static final SecureRandom RANDOM =
            new SecureRandom();

    public PasswordHash {
        salt = Validation.requireText(salt, "Salt");
        hash = Validation.requireText(hash, "Hash");

        try {
            byte[] saltBytes = Base64.getDecoder().decode(salt);
            byte[] hashBytes = Base64.getDecoder().decode(hash);

            if (saltBytes.length != SALT_BYTES ||
                    hashBytes.length != KEY_BITS / 8) {
                throw new IllegalArgumentException(
                        "Invalid password hash data"
                );
            }
        } catch (IllegalArgumentException exception) {
            throw new IllegalArgumentException(
                    "Invalid password hash data", exception
            );
        }
    }

    public static PasswordHash fromPlainText(String plainText) {

        if (plainText == null ||
                plainText.length() < MIN_PASSWORD_LENGTH) {
            throw new IllegalArgumentException(
                    "Password must contain at least 8 characters"
            );
        }

        byte[] saltBytes = new byte[SALT_BYTES];
        RANDOM.nextBytes(saltBytes);

        String salt = Base64.getEncoder()
                .encodeToString(saltBytes);

        String hash = Base64.getEncoder()
                .encodeToString(derive(plainText, saltBytes));

        return new PasswordHash(salt, hash);
    }

    public boolean matches(String plainText) {

        if (plainText == null) {
            return false;
        }

        byte[] saltBytes =
                Base64.getDecoder().decode(salt);

        byte[] expected =
                Base64.getDecoder().decode(hash);

        byte[] actual = derive(plainText, saltBytes);

        return MessageDigest.isEqual(expected, actual);
    }

    private static byte[] derive(
            String plainText,
            byte[] saltBytes
    ) {

        PBEKeySpec spec = new PBEKeySpec(
                plainText.toCharArray(),
                saltBytes,
                ITERATIONS,
                KEY_BITS
        );

        try {
            return SecretKeyFactory
                    .getInstance(ALGORITHM)
                    .generateSecret(spec)
                    .getEncoded();

        } catch (NoSuchAlgorithmException |
                 InvalidKeySpecException exception) {

            throw new IllegalStateException(
                    "Password hashing is not available",
                    exception
            );

        } finally {
            spec.clearPassword();
        }
    }

    @Override
    public String toString() {
        return "PasswordHash[hidden]";
    }
}