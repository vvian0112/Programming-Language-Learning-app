// Programming Language Learning App - User Storage Module (TMF 2954 Project)
// Creator: Member 3 (Vivian Ostavia, 101298)
// Purpose: Manages user account storage, registration, login validation,
// password hashing, and logout operations using a text file.

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;

public class UserStorage implements UserActions {

    private static final String FILE_NAME = "users.txt";
    private User currentUser;

    @Override
    public boolean register(User user) {
        if (findUser(user.getUsername()) != null) {
            return false;
        }
        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(FILE_NAME, true))) {

            writer.write(user.getUsername() + "," +
                    user.getEmail() + "," +
                    user.getPasswordHash());
            writer.newLine();
            return true;

        } catch (IOException e) {
            System.out.println("Error saving account: " + e.getMessage());
            return false;
        }
    }

    @Override
    public User login(String username, String password) {
        User user = findUser(username);

        if (user != null &&
                user.getPasswordHash().equals(hashPassword(password))) {
            currentUser = user;
            return user;
        }
        return null;
    }

    @Override
    public void logout() {
        currentUser = null;
    }
    public User getCurrentUser() {
        return currentUser;
    }
    public User findUser(String username) {
        try (BufferedReader reader = new BufferedReader(
                new FileReader(FILE_NAME))) {

            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",", -1);
                if (data.length == 3 &&
                        data[0].equalsIgnoreCase(username)) {
                    return new User(data[0], data[1], data[2]);
                }
            }

        } catch (IOException e) {
            // Account file may not exist before registration.
        }

        return null;
    }

    public static String hashPassword(String password) {
        try {
            MessageDigest digest =
                    MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(
                    password.getBytes(StandardCharsets.UTF_8));
            StringBuilder result = new StringBuilder();
            for (byte b : hash) {
                result.append(String.format("%02x", b));
            }

            return result.toString();

        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }
}
