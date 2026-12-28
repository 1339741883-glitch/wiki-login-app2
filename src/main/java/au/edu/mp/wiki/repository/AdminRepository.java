package au.edu.mp.wiki.repository;

import au.edu.mp.wiki.model.Admin;
import au.edu.mp.wiki.service.PasswordHasher;
import org.springframework.stereotype.Repository;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Stores the admin accounts in memory. This is the data layer the login
 * service talks to; in a larger project this class would read/write a
 * database instead of a map.
 */
@Repository
public class AdminRepository {

    // username -> account
    private final Map<String, Admin> accounts = new LinkedHashMap<>();

    public AdminRepository() {
        // Required test account: username "1", password "1" (stored as a hash).
        add(new Admin(1, "1", PasswordHasher.hash("1")));
        // Extra demo administrator.
        add(new Admin(2, "admin", PasswordHasher.hash("123456")));
    }

    private void add(Admin admin) {
        accounts.put(admin.username(), admin);
    }

    /** Finds an account by its login name. */
    public Optional<Admin> findByUsername(String username) {
        if (username == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(accounts.get(username.trim()));
    }

    /** Lists all registered admins (used by tests / admin overview). */
    public List<Admin> findAll() {
        return List.copyOf(accounts.values());
    }
}
