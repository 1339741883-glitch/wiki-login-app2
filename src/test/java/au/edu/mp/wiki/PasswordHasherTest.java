package au.edu.mp.wiki;

import au.edu.mp.wiki.service.PasswordHasher;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests for the password hashing helper: same password hashes to the same
 * digest, matching works and different passwords do not match.
 */
class PasswordHasherTest {

    @Test
    void samePasswordProducesSameHash() {
        assertEquals(PasswordHasher.hash("1"), PasswordHasher.hash("1"));
    }

    @Test
    void matchesOnlyCorrectPassword() {
        String hash = PasswordHasher.hash("123456");
        assertTrue(PasswordHasher.matches("123456", hash));
        assertFalse(PasswordHasher.matches("wrong", hash));
    }

    @Test
    void differentPasswordsHaveDifferentHashes() {
        assertFalse(PasswordHasher.hash("cat").equals(PasswordHasher.hash("dog")));
    }
}
