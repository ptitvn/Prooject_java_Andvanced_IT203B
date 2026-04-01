package dao;

import model.OrderItem;
import util.DBConnection;
import util.ConsoleColor;

import java.sql.*;
import java.util.*;

public class OrderItemDAO {
    private final Connection conn = DBConnection.getConnection();

    // thêm món vào order_items
    public boolean addOrderItem(OrderItem oi) {
        String sql = "INSERT INTO order_items(order_id, food_id, quantity, price, status) VALUES(?,?,?,?,?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, oi.getOrderId());
            ps.setInt(2, oi.getFoodId());
            ps.setInt(3, oi.getQuantity());
            ps.setDouble(4, oi.getPrice());
            ps.setString(5, oi.getStatus());
            int rows = ps.executeUpdate();
            if (rows > 0) {
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    oi.setId(rs.getInt(1));
                }
                return true;
            }
        } catch (Exception e) {
            System.out.println(ConsoleColor.RED + "Lỗi thêm order_item: " + e.getMessage() + ConsoleColor.RESET);
        }
        return false;
    }

    // cập nhật số lượng (dùng khi gộp món)
    public boolean updateOrderItemQuantity(OrderItem oi) {
        String sql = "UPDATE order_items SET quantity=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, oi.getQuantity());
            ps.setInt(2, oi.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // tìm món theo orderId + foodId + status
    public OrderItem findByOrderAndFoodAndStatus(int orderId, int foodId, String status) {
        String sql = "SELECT * FROM order_items WHERE order_id=? AND food_id=? AND status=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, orderId);
            ps.setInt(2, foodId);
            ps.setString(3, status);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new OrderItem(
                        rs.getInt("id"),
                        rs.getInt("order_id"),
                        rs.getInt("food_id"),
                        rs.getInt("quantity"),
                        rs.getDouble("price"),
                        rs.getString("status")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // lấy danh sách món theo order_id
    public List<OrderItem> getOrderItemsByOrder(int orderId) {
        List<OrderItem> list = new ArrayList<>();
        String sql = "SELECT oi.*, f.name FROM order_items oi JOIN foods f ON oi.food_id=f.id WHERE order_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, orderId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                OrderItem oi = new OrderItem(rs.getInt("id"), rs.getInt("order_id"),
                        rs.getInt("food_id"), rs.getInt("quantity"),
                        rs.getDouble("price"), rs.getString("status"));
                oi.setFoodName(rs.getString("name"));
                list.add(oi);
            }
        } catch (Exception e) {
            System.out.println(ConsoleColor.RED + "Lỗi lấy order_items: " + e.getMessage() + ConsoleColor.RESET);
        }
        return list;
    }

    // lấy một món theo id
    public OrderItem getOrderItemById(int id) {
        String sql = "SELECT oi.*, f.name FROM order_items oi JOIN foods f ON oi.food_id=f.id WHERE oi.id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                OrderItem oi = new OrderItem(rs.getInt("id"), rs.getInt("order_id"),
                        rs.getInt("food_id"), rs.getInt("quantity"),
                        rs.getDouble("price"), rs.getString("status"));
                oi.setFoodName(rs.getString("name"));
                return oi;
            }
        } catch (Exception e) {
            System.out.println(ConsoleColor.RED + "Lỗi lấy order_item: " + e.getMessage() + ConsoleColor.RESET);
        }
        return null;
    }

    // xóa món theo id
    public boolean deleteOrderItem(int id) {
        String sql = "DELETE FROM order_items WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println(ConsoleColor.RED + "Lỗi xóa order_item: " + e.getMessage() + ConsoleColor.RESET);
        }
        return false;
    }

    // lấy tất cả món chưa SERVED (cho đầu bếp)
    public List<OrderItem> getPendingItems() {
        List<OrderItem> list = new ArrayList<>();

        String sql = """
        SELECT oi.*, f.name AS food_name
        FROM order_items oi
        JOIN foods f ON oi.food_id = f.id
        WHERE oi.status != 'SERVED'
        ORDER BY oi.id DESC
    """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                OrderItem oi = new OrderItem(
                        rs.getInt("id"),
                        rs.getInt("order_id"),
                        rs.getInt("food_id"),
                        rs.getInt("quantity"),
                        rs.getDouble("price"),
                        rs.getString("status")
                );
                oi.setFoodName(rs.getString("food_name"));
                list.add(oi);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // cập nhật trạng thái món
    public boolean updateStatus(int id, String status) {
        String sql = "UPDATE order_items SET status=? WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println(ConsoleColor.RED + "Lỗi cập nhật trạng thái món: " + e.getMessage() + ConsoleColor.RESET);
        }
        return false;
    }
}
