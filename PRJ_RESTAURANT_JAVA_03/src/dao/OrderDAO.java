package dao;

import model.Order;
import util.DBConnection;
import java.sql.*;

public class OrderDAO {
    private Connection conn = DBConnection.getConnection();

    // Thêm đơn hàng
    public boolean addOrder(Order order) {
        String sql = "INSERT INTO orders(customer_id, table_id, status, total_amount, order_time) VALUES(?,?,?,?,NOW())";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, order.getCustomerId());
            ps.setInt(2, order.getTableId());
            ps.setString(3, order.getStatus());
            ps.setDouble(4, order.getTotalAmount());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("Lỗi thêm đơn hàng: " + e.getMessage());
        }
        return false;
    }

    // Lấy đơn hàng theo ID
    public Order getOrderById(int id) {
        String sql = "SELECT * FROM orders WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Order o = new Order(
                        rs.getInt("id"),
                        rs.getInt("customer_id"),
                        rs.getInt("table_id"),
                        rs.getString("status"),
                        rs.getDouble("total_amount")
                );
                o.setOrderTime(rs.getTimestamp("order_time"));
                return o;
            }
        } catch (Exception e) {
            System.out.println("Lỗi lấy đơn hàng theo ID: " + e.getMessage());
        }
        return null;
    }

    // Lấy đơn hàng đang hoạt động theo customer
    public Order getActiveOrderByCustomer(int customerId) {
        String sql = "SELECT * FROM orders WHERE customer_id=? AND status='PENDING' LIMIT 1";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, customerId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Order o = new Order(
                        rs.getInt("id"),
                        rs.getInt("customer_id"),
                        rs.getInt("table_id"),
                        rs.getString("status"),
                        rs.getDouble("total_amount")
                );
                o.setOrderTime(rs.getTimestamp("order_time"));
                return o;
            }
        } catch (Exception e) {
            System.out.println("Lỗi lấy đơn hàng theo customer: " + e.getMessage());
        }
        return null;
    }

    // ✅ Lấy đơn hàng đang hoạt động theo bàn
    public Order getActiveOrderByTable(int tableId) {
        String sql = "SELECT * FROM orders WHERE table_id=? AND status='PENDING' LIMIT 1";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, tableId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Order o = new Order(
                        rs.getInt("id"),
                        rs.getInt("customer_id"),
                        rs.getInt("table_id"),
                        rs.getString("status"),
                        rs.getDouble("total_amount")
                );
                o.setOrderTime(rs.getTimestamp("order_time"));
                return o;
            }
        } catch (Exception e) {
            System.out.println("Lỗi lấy đơn hàng theo bàn: " + e.getMessage());
        }
        return null;
    }

    // Thanh toán đơn hàng
    public boolean checkoutOrder(int orderId) {
        // Nếu DB cho phép COMPLETED thì dùng COMPLETED
        String sql = "UPDATE orders SET status='COMPLETED' WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, orderId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {

        }
        return false;
    }
}