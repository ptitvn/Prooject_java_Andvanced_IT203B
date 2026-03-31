package model;

public class User {
    private int id;
    private String username;
    private String password;   // mật khẩu
    private String fullname;
    private String role;
    private String status;

    // Constructor mặc định
    public User() {
    }

    // Constructor đầy đủ
    public User(int id, String username, String password, String fullname, String role, String status) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.fullname = fullname;
        this.role = role;
        this.status = status;
    }

    // Getter
    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getFullname() {
        return fullname;
    }

    public String getRole() {
        return role;
    }

    public String getStatus() {
        return status;
    }

    // Setter
    public void setId(int id) {
        this.id = id;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Hiển thị thông tin dễ debug (không in password)
    @Override
    public String toString() {
        return String.format("User{id=%d, username='%s', fullname='%s', role='%s', status='%s'}",
                id, username, fullname, role, status);
    }
}
