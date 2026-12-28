package au.edu.mp.wiki;

import au.edu.mp.wiki.model.Admin;
import au.edu.mp.wiki.repository.AdminRepository;
import au.edu.mp.wiki.service.LoginService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

/**
 * Tests the login validation: the required test account "1" / "1" signs in,
 * a wrong password is rejected, and blank input is rejected.
 */
class LoginServiceTest {

    private LoginService loginService;

    @BeforeEach
    void setUp() {
        loginService = new LoginService(new AdminRepository());
    }

    @Test
    void testAccountOneOneSignsIn() {
        Optional<Admin> result = loginService.signIn("1", "1");
        assertTrue(result.isPresent(), "Test account 1 / 1 should log in");
    }

    @Test
    void wrongPasswordIsRejected() {
        Optional<Admin> result = loginService.signIn("1", "wrong-password");
        assertFalse(result.isPresent());
    }

    @Test
    void blankInputIsRejected() {
        assertFalse(loginService.signIn(" ", "1").isPresent());
        assertFalse(loginService.signIn("1", "").isPresent());
    }
}
