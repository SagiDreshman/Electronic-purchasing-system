package NaamaDrory_TomerFridler;

public abstract class  User {
    private String username;
    private String password;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return this.username;
    }

    public String getPassword() {
        return this.password;
    }

    public boolean setUsername(String username) {
        return true;
    }

    public boolean setPassword(String password) {
        return true;
    }
}
