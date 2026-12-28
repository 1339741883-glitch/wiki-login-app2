package au.edu.mp.wiki.model;

/**
 * Represents one signed-in wiki administrator.
 * The stored password field holds a hash only - the plain text password is
 * never kept inside the application (see PasswordHasher).
 *
 * @param id         unique id of the account
 * @param username   login name typed on the sign-in page
 * @param passwordHash salted hash of the password
 */
public record Admin(int id, String username, String passwordHash) {
}
