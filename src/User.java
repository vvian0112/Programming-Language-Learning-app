// Programming Language Learning App - User Class (TMF 2954 Project)
// Creator: Member 3 (Vivian Ostavia, 101298)
// Purpose: Represents a user account and stores user information,
// including username, email address, and password hash.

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
