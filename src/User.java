
// Programming Language Learning App - User Class (TMF 2954 Project)
// Creator: Vivian Ostavia (101298)
// Purpose: Represents a user account and stores user information,
// including username, email address, and password hash.
// Tester: Noami

public final class User {

    private final String username;
    private final String email;
    private final String passwordHash;

    // Constructor with input validation
    public User(String username, String email, String passwordHash) {

        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Username cannot be empty.");
        }

        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Email cannot be empty.");
        }

        if (passwordHash == null || passwordHash.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Password hash cannot be empty.");
        }

        this.username = username.trim();
        this.email = email.trim();
        this.passwordHash = passwordHash;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }
}
