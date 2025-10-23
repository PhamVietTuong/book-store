package model;

public class User {
    private int id;
    private String username;
    private String password;
    private boolean status;
    private int role; //1 admin, 2 user

    public User() {
    }

    public User(String password, boolean status, String username, int role) {
        this.password = password;
        this.status = status;
        this.username = username;
        this.role = role;
    }

    public User(int id, String password, boolean status, String username, int role) {
        this.id = id;
        this.password = password;
        this.status = status;
        this.username = username;
        this.role = role;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getRole() {
        return role;
    }

    public void setRole(int role) {
        this.role = role;
    }
}
