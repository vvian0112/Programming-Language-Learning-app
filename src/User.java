// Creator: Vivian Ostavia (101298)
// This class represents a user in the application, storing their username, email, and password hash.

public class User {

    private String username;
    private String email;
    private String passwordHash;

    public User(String username, String email, String passwordHash) {
        this.username = username;
        this.email = email;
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
