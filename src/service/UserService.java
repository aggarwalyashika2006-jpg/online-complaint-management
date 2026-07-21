package service;

import model.User;
import repository.UserRepository;

import java.util.UUID;

public class UserService {

    private final UserRepository userRepository;

    private User loggedInUser;

    public UserService() {

        userRepository = new UserRepository();

        createDefaultAdmin();
    }

    private void createDefaultAdmin() {

        if (!userRepository.emailExists("admin@cms.com")) {

            User admin = new User(
                    "ADMIN001",
                    "System Administrator",
                    "admin@cms.com",
                    "admin123",
                    "ADMIN"
            );

            userRepository.add(admin);
        }
    }

    public boolean registerUser(String name,
                                String email,
                                String password) {

        if (name == null || name.trim().isEmpty()) {
            return false;
        }

        if (email == null || email.trim().isEmpty()) {
            return false;
        }

        if (password == null || password.trim().isEmpty()) {
            return false;
        }

        email = email.trim().toLowerCase();

        if (userRepository.emailExists(email)) {
            return false;
        }

        User user = new User(
                generateUserId(),
                name.trim(),
                email,
                password,
                "USER"
        );

        userRepository.add(user);

        return true;
    }

    public boolean login(String email,
                         String password) {

        User user = userRepository.findByEmail(email);

        if (user == null) {
            return false;
        }

        if (!user.getPassword().equals(password)) {
            return false;
        }

        loggedInUser = user;

        return true;
    }

    public void logout() {

        loggedInUser = null;
    }

    public boolean isLoggedIn() {

        return loggedInUser != null;
    }

    public User getLoggedInUser() {

        return loggedInUser;
    }

    public boolean isAdmin() {

        return loggedInUser != null &&
               loggedInUser.getRole().equalsIgnoreCase("ADMIN");
    }

    public User findUserById(String userId) {

        return userRepository.findById(userId);
    }

    public User findUserByEmail(String email) {

        return userRepository.findByEmail(email);
    }

    public boolean emailExists(String email) {

        return userRepository.emailExists(email);
    }

    private String generateUserId() {

        String id;

        do {

            id = "USR" +
                    UUID.randomUUID()
                            .toString()
                            .substring(0, 6)
                            .toUpperCase();

        } while (userRepository.findById(id) != null);

        return id;
    }
        public boolean changePassword(String oldPassword,
                                  String newPassword) {

        if (loggedInUser == null) {
            return false;
        }

        if (!loggedInUser.getPassword().equals(oldPassword)) {
            return false;
        }

        if (newPassword == null || newPassword.trim().isEmpty()) {
            return false;
        }

        loggedInUser.setPassword(newPassword);

        userRepository.update(loggedInUser);

        return true;
    }

    public void updateProfile(String name,
                              String email) {

        if (loggedInUser == null) {
            return;
        }

        if (name != null && !name.trim().isEmpty()) {
            loggedInUser.setName(name.trim());
        }

        if (email != null &&
                !email.trim().isEmpty()) {

            String newEmail = email.trim().toLowerCase();

            User existing = userRepository.findByEmail(newEmail);

            if (existing == null ||
                    existing.getUserId().equals(loggedInUser.getUserId())) {

                loggedInUser.setEmail(newEmail);
            }
        }

        userRepository.update(loggedInUser);
    }

    public void displayAllUsers() {

        if (userRepository.getAllUsers().isEmpty()) {

            System.out.println("\nNo users found.");

            return;
        }

        System.out.println("\n========== REGISTERED USERS ==========");

        for (User user : userRepository.getAllUsers()) {

            System.out.println("--------------------------------------");
            System.out.println("User ID : " + user.getUserId());
            System.out.println("Name    : " + user.getName());
            System.out.println("Email   : " + user.getEmail());
            System.out.println("Role    : " + user.getRole());
        }

        System.out.println("--------------------------------------");
    }

    public int getUserCount() {

        return userRepository.count();
    }

    public void saveUsers() {

        userRepository.save();
    }
}