import java.io.Serializable;

public class User implements Serializable {
    private String username;
    private String password;
    private Account account;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.account = new Account();
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public Account getAccount() {
        return account;
    }
}
