
// Programming Language Learning App - User Actions Interface (TMF 2954 Project)
// Creator: Vivian Ostavia (101298)
// Purpose: Defines the operations for user registration, login,
// and logout.
// Tester: Noami

public interface UserActions {

    /**
     * Registers a new user account.
     *
     * @param user user account information
     * @return true if registration is successful
     */
    boolean register(User user);

    /**
     * Authenticates a user using username and password.
     *
     * @param username account username
     * @param password plain-text password entered during login
     * @return authenticated User, or null if login fails
     */
    User login(String username, String password);

    /**
     * Logs out the currently authenticated user.
     */
    void logout();
}
