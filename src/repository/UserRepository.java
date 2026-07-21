package repository;

import model.User;
import utility.FileManager;

import java.util.ArrayList;
import java.util.List;

public class UserRepository {

    private static final String USER_FILE = "data/users.txt";

    private final ArrayList<User> users;

    public UserRepository() {
        users = loadUsers();
    }

    private ArrayList<User> loadUsers() {

        ArrayList<User> list = new ArrayList<>();

        List<String> lines = FileManager.readAllLines(USER_FILE);

        for (String line : lines) {

            if (line == null || line.trim().isEmpty()) {
                continue;
            }

            list.add(User.fromString(line));
        }

        return list;
    }

    public void save() {

        ArrayList<String> lines = new ArrayList<>();

        for (User user : users) {
            lines.add(user.toString());
        }

        FileManager.writeAllLines(USER_FILE, lines);
    }

    public void add(User user) {

        users.add(user);
        save();
    }

    public void update(User user) {

        for (int i = 0; i < users.size(); i++) {

            if (users.get(i).getUserId().equals(user.getUserId())) {

                users.set(i, user);
                save();
                return;
            }
        }
    }

    public boolean delete(String userId) {

        User user = findById(userId);

        if (user == null) {
            return false;
        }

        users.remove(user);
        save();

        return true;
    }

    public User findById(String userId) {

        for (User user : users) {

            if (user.getUserId().equalsIgnoreCase(userId)) {
                return user;
            }
        }

        return null;
    }

    public User findByEmail(String email) {

        if (email == null) {
            return null;
        }

        String searchEmail = email.trim().toLowerCase();

        for (User user : users) {

            if (user.getEmail().equalsIgnoreCase(searchEmail)) {
                return user;
            }
        }

        return null;
    }

    public boolean emailExists(String email) {
        return findByEmail(email) != null;
    }

    public ArrayList<User> getAllUsers() {
        return users;
    }

    public int count() {
        return users.size();
    }
}