// Programming Language Learning App - User Actions Interface (TMF 2954 Project)
// Creator: Member 3 (Vivian Ostavia, 101298)
// Purpose: Defines the operations for user registration, login,
// and logout.

public interface UserActions {

    boolean register(User user);
    User login(String username, String password);
    void logout();
}
