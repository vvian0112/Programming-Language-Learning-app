// Creator: Vivian Ostavia (101298)
// This interface defines the actions that can be performed by a user in the application, including registration, login, and logout.

public interface UserActions {

    boolean register(User user);

    User login(String username, String password);

    void logout();
}
