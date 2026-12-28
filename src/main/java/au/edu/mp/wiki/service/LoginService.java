package au.edu.mp.wiki.service;

import au.edu.mp.wiki.model.Admin;
import au.edu.mp.wiki.repository.AdminRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Authentication logic: checks the login form against stored admin accounts.
 * The submitted password is hashed and compared to the stored hash, so the
 * plain text password never appears in the saved data.
 */
@Service
public class LoginService {

    private final AdminRepository adminRepository;

    public LoginService(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    /**
     * Verifies the submitted username and password.
     *
     * @return the matching admin when the credentials are correct, otherwise empty
     */
    public Optional<Admin> signIn(String username, String password) {
        if (username == null || password == null || username.isBlank()) {
            return Optional.empty();
        }
        Optional<Admin> found = adminRepository.findByUsername(username);
        if (found.isPresent() && PasswordHasher.matches(password, found.get().passwordHash())) {
            return found;
        }
        return Optional.empty();
    }
}
