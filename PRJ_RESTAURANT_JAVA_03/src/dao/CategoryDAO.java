package dao;

import model.Category;
import util.DBConnection;
import util.ConsoleColor;

import java.sql.*;
import java.util.*;

public class CategoryDAO {
    private Connection conn = DBConnection.getConnection();

    // Thêm
    public boolean addCategory(Category c) {
        String sql = "INSERT INTO categories(name) VALUES(?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getName());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println(ConsoleColor.RED + "Lỗi thêm category: " + e.getMessage() + ConsoleColor.RESET);
        }
        return false;
    }

    // Sửa
    public boolean updateCategory(Category c) {
        String sql = "UPDATE categories SET name=? WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getName());
            ps.setInt(2, c.getId());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println(ConsoleColor.RED + "Lỗi sửa category: " + e.getMessage() + ConsoleColor.RESET);
        }
        return false;
    }

    // Xóa
    public boolean deleteCategory(int id) {
        String sql = "DELETE FROM categories WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println(ConsoleColor.RED + "Lỗi xóa category: " + e.getMessage() + ConsoleColor.RESET);
        }
        return false;
    }

    // Lấy category theo ID
    public Category getCategoryById(int id) {
        String sql = "SELECT * FROM categories WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Category(rs.getInt("id"), rs.getString("name"));
                }
            }
        } catch (Exception e) {
            System.out.println(ConsoleColor.RED + "Lỗi lấy category theo ID: " + e.getMessage() + ConsoleColor.RESET);
        }
        return null;
    }

    // Lấy toàn bộ danh sách
    public List<Category> getAllCategories() {
        List<Category> list = new ArrayList<>();
        String sql = "SELECT * FROM categories";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Category(rs.getInt("id"), rs.getString("name")));
            }
        } catch (Exception e) {
            System.out.println(ConsoleColor.RED + "Lỗi lấy danh sách category: " + e.getMessage() + ConsoleColor.RESET);
        }
        return list;
    }

    // Tìm kiếm theo từ khóa
    public List<Category> searchCategory(String keyword) {
        List<Category> list = new ArrayList<>();
        String sql = "SELECT * FROM categories WHERE name LIKE ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Category(rs.getInt("id"), rs.getString("name")));
                }
            }
        } catch (Exception e) {
            System.out.println(ConsoleColor.RED + "Lỗi tìm kiếm category: " + e.getMessage() + ConsoleColor.RESET);
        }
        return list;
    }

    // Lấy danh sách theo phân trang
    public List<Category> getCategories(int page, int size) {
        List<Category> list = new ArrayList<>();
        String sql = "SELECT * FROM categories LIMIT ? OFFSET ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, size);
            ps.setInt(2, (page - 1) * size);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Category(rs.getInt("id"), rs.getString("name")));
                }
            }
        } catch (Exception e) {
            System.out.println(ConsoleColor.RED + "Lỗi phân trang category: " + e.getMessage() + ConsoleColor.RESET);
        }
        return list;
    }

    // Đếm tổng số category
    public int countCategories() {
        String sql = "SELECT COUNT(*) FROM categories";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {
            System.out.println(ConsoleColor.RED + "Lỗi đếm category: " + e.getMessage() + ConsoleColor.RESET);
        }
        return 0;
    }
}
