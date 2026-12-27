
// Programming Language Learning App - User Storage Module (TMF 2954 Project)
// Creator: Vivian Ostavia (101298)
// Purpose: Manages user account storage, registration, login validation,
// password hashing, and logout operations using a text file.
// Tester: Yashini

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class UserStorage implements UserActions {

    private static final String FILE_NAME = "users.txt";

    private User currentUser;

    // Register a new user account
    @Override
    public boolean register(User user) {

        if (user == null ||
                !isValidField(user.getUsername()) ||
                !isValidField(user.getEmail()) ||
                !isValidField(user.getPasswordHash())) {
            return false;
        }

        if (findUser(user.getUsername()) != null) {
            return false;
        }

        try (BufferedWriter writer = Files.newBufferedWriter(
                Paths.get(FILE_NAME),
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND)) {

            writer.write(user.getUsername() + "," +
                    user.getEmail() + "," +
                    user.getPasswordHash());

            writer.newLine();
            return true;

        } catch (IOException e) {
            System.out.println(
                    "Error saving account: " + e.getMessage());
            return false;
        }
    }

    // Authenticate an existing user
    @Override
    public User login(String username, String password) {

        if (username == null || username.trim().isEmpty()
                || password == null || password.isEmpty()) {
            return null;
        }

        User user = findUser(username.trim());

        if (user != null) {

            String enteredHash = hashPassword(password);

            boolean passwordMatches = MessageDigest.isEqual(
                    user.getPasswordHash().getBytes(StandardCharsets.US_ASCII),
                    enteredHash.getBytes(StandardCharsets.US_ASCII));

            if (passwordMatches) {
                currentUser = user;
                return user;
            }
        }

        currentUser = null;
        return null;
    }

    // Clear the current user session
    @Override
    public void logout() {
        currentUser = null;
    }

    // Return the currently logged-in user
    public User getCurrentUser() {
        return currentUser;
    }

    // Find a user by username
    public User findUser(String username) {

        if (username == null || username.trim().isEmpty()) {
            return null;
        }

        try (BufferedReader reader = Files.newBufferedReader(
                Paths.get(FILE_NAME),
                StandardCharsets.UTF_8)) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length == 3 &&
                        data[0].equalsIgnoreCase(username.trim())) {

                    return new User(
                            data[0],
                            data[1],
                            data[2]);
                }
            }

        } catch (NoSuchFileException e) {
            // The account file does not exist yet.
        } catch (IOException e) {
            System.out.println(
                    "Error reading account file: " + e.getMessage());
        }

        return null;
    }

    // Validate fields used in the comma-separated account file
    private boolean isValidField(String value) {

        return value != null
                && !value.trim().isEmpty()
                && !value.contains(",")
                && !value.contains("\n")
                && !value.contains("\r");
    }

    // Convert a password into a SHA-256 hash
    public static String hashPassword(String password) {

        if (password == null || password.isEmpty()) {
            throw new IllegalArgumentException(
                    "Password cannot be empty.");
        }

        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");

            byte[] hash = digest.digest(
                    password.getBytes(StandardCharsets.UTF_8));

            StringBuilder result = new StringBuilder();

            for (byte b : hash) {
                result.append(String.format("%02x", b & 0xff));
            }

            return result.toString();

        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(
                    "SHA-256 algorithm is unavailable.", e);
        }
    }
}
