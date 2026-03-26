package dao;

import model.Category;
import java.sql.*;
import java.util.*;

public class CategoryDAO {
    private Connection conn = DBConnection.getConnection();

    // Thêm
    public boolean addCategory(Category c) {
        try {
            String sql = "INSERT INTO categories(name) VALUES(?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, c.getName());
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    // Sửa
    public boolean updateCategory(Category c) {
        try {
            String sql = "UPDATE categories SET name=? WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, c.getName());
            ps.setInt(2, c.getId());
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    // Xóa
    public boolean deleteCategory(int id) {
        try {
            String sql = "DELETE FROM categories WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    // Tìm kiếm theo từ khóa
    public List<Category> searchCategory(String keyword) {
        List<Category> list = new ArrayList<>();
        try {
            String sql = "SELECT * FROM categories WHERE name LIKE ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Category(rs.getInt("id"), rs.getString("name")));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    // Lấy danh sách theo phân trang
    public List<Category> getCategories(int page, int size) {
        List<Category> list = new ArrayList<>();
        try {
            String sql = "SELECT * FROM categories LIMIT ? OFFSET ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, size);
            ps.setInt(2, (page - 1) * size);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Category(rs.getInt("id"), rs.getString("name")));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    // Đếm tổng số category
    public int countCategories() {
        try {
            String sql = "SELECT COUNT(*) FROM categories";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) { e.printStackTrace(); }
        return 0;
    }
}
