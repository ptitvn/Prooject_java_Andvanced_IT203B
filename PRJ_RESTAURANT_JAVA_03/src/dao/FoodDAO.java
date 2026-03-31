package dao;

import model.Food;
import util.DBConnection;
import util.ConsoleColor;

import java.sql.*;
import java.util.*;

public class FoodDAO {
    private Connection conn = DBConnection.getConnection();

    // Thêm món
    public boolean addFood(Food f) {
        String sql = "INSERT INTO foods(name, price, stock) VALUES(?,?,?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, f.getName());
            ps.setDouble(2, f.getPrice());
            ps.setInt(3, f.getStock());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println(ConsoleColor.RED + "Lỗi thêm món: " + e.getMessage() + ConsoleColor.RESET);
        }
        return false;
    }

    // Lấy toàn bộ danh sách món
    public List<Food> getAllFoods() {
        List<Food> list = new ArrayList<>();
        String sql = "SELECT * FROM foods";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Food(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("price"),
                        rs.getInt("stock")
                ));
            }
        } catch (Exception e) {
            System.out.println(ConsoleColor.RED + "Lỗi lấy danh sách món: " + e.getMessage() + ConsoleColor.RESET);
        }
        return list;
    }

    // Lấy món theo ID
    public Food getFoodById(int id) {
        String sql = "SELECT * FROM foods WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Food(rs.getInt("id"), rs.getString("name"),
                            rs.getDouble("price"), rs.getInt("stock"));
                }
            }
        } catch (Exception e) {
            System.out.println(ConsoleColor.RED + "Lỗi lấy món theo ID: " + e.getMessage() + ConsoleColor.RESET);
        }
        return null;
    }

    // Sửa món
    public boolean updateFood(Food f) {
        String sql = "UPDATE foods SET name=?, price=?, stock=? WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, f.getName());
            ps.setDouble(2, f.getPrice());
            ps.setInt(3, f.getStock());
            ps.setInt(4, f.getId());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println(ConsoleColor.RED + "Lỗi sửa món: " + e.getMessage() + ConsoleColor.RESET);
        }
        return false;
    }

    // Xóa món
    public boolean deleteFood(int id) {
        String sql = "DELETE FROM foods WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println(ConsoleColor.RED + "Lỗi xóa món: " + e.getMessage() + ConsoleColor.RESET);
        }
        return false;
    }
}
