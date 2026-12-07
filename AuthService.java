import java.util.ArrayList;

public class AuthService {
    private final ArrayList<User> users = new ArrayList<>();

    public boolean registerUser(String username, String password) {
        if (username.isBlank() || password.isBlank()) return false;
        for (User user : users) {
            if (user.getUsername().equalsIgnoreCase(username)) return false;
        }
        users.add(new User(username, password));
        return true;
    }

    public User loginUser(String username, String password) {
        for (User user : users) {
            if (user.getUsername().equalsIgnoreCase(username)
                    && user.getPassword().equals(password)) return user;
        }
        return null;
    }

    public boolean resetPassword(String username, String newPassword) {
        if (newPassword.isBlank()) return false;
        for (User user : users) {
            if (user.getUsername().equalsIgnoreCase(username)) {
                user.setPassword(newPassword);
                return true;
            }
        }
        return false;
    }
}
