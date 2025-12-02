import java.io.*;
import java.util.*;

public class Bank {
    private HashMap<String, User> users = new HashMap<>();
    private final String FILE_NAME = "bankdata.dat";

    public Bank() {
        loadData();
    }

    public boolean registerUser(String username, String password) {
        if (users.containsKey(username)) return false;
        users.put(username, new User(username, password));
        saveData();
        return true;
    }

    public User login(String username, String password) {
        User user = users.get(username);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }

    private void loadData() {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) return;

            ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILE_NAME));
            users = (HashMap<String, User>) in.readObject();
            in.close();
        } catch (Exception e) {
            System.out.println("Error loading data.");
        }
    }

    private void saveData() {
        try {
            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_NAME));
            out.writeObject(users);
            out.close();
        } catch (Exception e) {
            System.out.println("Error saving data.");
        }
    }
}
