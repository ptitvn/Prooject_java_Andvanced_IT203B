package dao;

import model.User;
import util.DBConnection;
import util.ConsoleColor;

import java.sql.*;
import java.util.*;

public class UserDAO {
    private Connection conn = DBConnection.getConnection();

    // Kiểm tra username tồn tại
    public boolean existsByUsername(String username) {
        String sql = "SELECT COUNT(*) FROM users WHERE username=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1) > 0;
        } catch (Exception e) {
            System.out.println(ConsoleColor.RED + "Lỗi kiểm tra username: " + e.getMessage() + ConsoleColor.RESET);
        }
        return false;
    }

    // Đăng ký user mới
    public boolean register(User user) {
        String check = "SELECT id FROM users WHERE username=?";
        String insert = "INSERT INTO users(username, password, fullname, role, status) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection()) {

            // check tồn tại
            PreparedStatement ps1 = conn.prepareStatement(check);
            ps1.setString(1, user.getUsername());
            ResultSet rs = ps1.executeQuery();
            if (rs.next()) return false;

            // insert
            PreparedStatement ps2 = conn.prepareStatement(insert);
            ps2.setString(1, user.getUsername());
            ps2.setString(2, user.getPassword());
            ps2.setString(3, user.getFullname());
            ps2.setString(4, user.getRole());
            ps2.setString(5, user.getStatus());

            return ps2.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // Đăng nhập
    public User login(String username, String password) {
        String sql = "SELECT * FROM users WHERE username=? AND password=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new User(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("fullname"),
                        rs.getString("role"),
                        rs.getString("status")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // Lấy toàn bộ user
    public List<User> getAllUsers() {
        List<User> list = new ArrayList<>();
        String sql = "SELECT * FROM users";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new User(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("fullname"),
                        rs.getString("role"),
                        rs.getString("status")
                ));
            }
        } catch (Exception e) {
            System.out.println(ConsoleColor.RED + "Lỗi lấy danh sách user: " + e.getMessage() + ConsoleColor.RESET);
        }
        return list;
    }

    // Lấy user theo ID
    public User getUserById(int id) {
        String sql = "SELECT * FROM users WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new User(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("fullname"),
                        rs.getString("role"),
                        rs.getString("status")
                );
            }
        } catch (Exception e) {
            System.out.println(ConsoleColor.RED + "Lỗi lấy user theo ID: " + e.getMessage() + ConsoleColor.RESET);
        }
        return null;
    }

    // Sửa thông tin user
    public boolean updateUser(User u) {
        String sql = "UPDATE users SET fullname=?, role=?, status=? WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, u.getFullname());
            ps.setString(2, u.getRole());
            ps.setString(3, u.getStatus());
            ps.setInt(4, u.getId());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println(ConsoleColor.RED + "Lỗi sửa user: " + e.getMessage() + ConsoleColor.RESET);
        }
        return false;
    }

    // Xóa user
    public boolean deleteUser(int id) {
        String sql = "DELETE FROM users WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println(ConsoleColor.RED + "Lỗi xóa user: " + e.getMessage() + ConsoleColor.RESET);
        }
        return false;
    }

    public boolean disableUser(int id) {
        String sql = "UPDATE users SET status=? WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "DISABLED");
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println(ConsoleColor.RED + "Lỗi vô hiệu hóa user: " + e.getMessage() + ConsoleColor.RESET);
        }
        return false;
    }
    public boolean enableUser(int id) {
        String sql = "UPDATE users SET status=? WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "ACTIVE"); // khôi phục lại trạng thái
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println(ConsoleColor.RED + "Lỗi kích hoạt lại user: " + e.getMessage() + ConsoleColor.RESET);
        }
        return false;
    }


}
