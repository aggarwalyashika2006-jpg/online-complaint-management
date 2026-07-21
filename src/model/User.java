package model;

import java.io.Serializable;
import java.util.Objects;

public class User implements Serializable {

    private static final long serialVersionUID = 1L;

    private String userId;
    private String name;
    private String email;
    private String password;
    private String role;

    public User() {
    }

    public User(String userId,
                String name,
                String email,
                String password,
                String role) {

        this.userId = userId;
        this.name = name;
        this.email = email.trim().toLowerCase();
        this.password = password;
        this.role = role.toUpperCase();
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email.trim().toLowerCase();
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role.toUpperCase();
    }

    @Override
    public String toString() {

        return userId + "|" +
               name + "|" +
               email + "|" +
               password + "|" +
               role;
    }

    public static User fromString(String line) {

        String[] parts = line.split("\\|", -1);

        return new User(
                parts[0],
                parts[1],
                parts[2],
                parts[3],
                parts[4]
        );
    }

    @Override
    public boolean equals(Object object) {

        if (this == object)
            return true;

        if (!(object instanceof User))
            return false;

        User user = (User) object;

        return Objects.equals(email, user.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(email);
    }
}