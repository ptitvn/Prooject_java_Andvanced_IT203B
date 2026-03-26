package dao;

import model.User;
import java.sql.*;

public class UserDAO {
    private Connection conn = DBConnection.getConnection();

    public boolean existsByUsername(String username) {
        try {
            String sql = "SELECT COUNT(*) FROM users WHERE username=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1) > 0;
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    public boolean register(User user) {
        try {
            if (existsByUsername(user.getUsername())) {
                System.out.println("Username đã tồn tại!");
                return false;
            }
            String sql = "INSERT INTO users(username,password,role,status) VALUES(?,?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getRole());
            ps.setString(4, user.getStatus());
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    public User login(String username, String password) {
        try {
            String sql = "SELECT * FROM users WHERE username=? AND password=? AND status='ACTIVE'";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new User(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("role"),
                        rs.getString("status")
                );
            }
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }
}
