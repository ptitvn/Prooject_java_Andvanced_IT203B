package dao;

import model.Table;
import util.DBConnection;
import util.ConsoleColor;

import java.sql.*;
import java.util.*;

public class TableDAO {
    private Connection conn = DBConnection.getConnection();

    public boolean addTable(Table t) {
        String sql = "INSERT INTO tables(table_number, capacity, status) VALUES(?,?,?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, t.getTableNumber());
            ps.setInt(2, t.getCapacity());
            ps.setString(3, t.getStatus().toUpperCase().trim());
            return ps.executeUpdate() > 0;
        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println(ConsoleColor.RED + "Trùng số bàn!" + ConsoleColor.RESET);
            return false;
        } catch (Exception e) {
            System.out.println(ConsoleColor.RED + "Lỗi thêm bàn: " + e.getMessage() + ConsoleColor.RESET);
            return false;
        }
    }

    public boolean updateTable(Table t) {
        String sql = "UPDATE tables SET table_number=?, capacity=?, status=? WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, t.getTableNumber());
            ps.setInt(2, t.getCapacity());
            ps.setString(3, t.getStatus().toUpperCase().trim());
            ps.setInt(4, t.getId());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println(ConsoleColor.RED + "Lỗi sửa bàn: " + e.getMessage() + ConsoleColor.RESET);
            return false;
        }
    }

    public List<Table> getAllTables() {
        List<Table> list = new ArrayList<>();
        String sql = "SELECT * FROM tables";
        try (Statement st = conn.createStatement()) {
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                list.add(new Table(rs.getInt("id"), rs.getInt("table_number"),
                        rs.getInt("capacity"), rs.getString("status")));
            }
        } catch (Exception e) {
            System.out.println(ConsoleColor.RED + "Lỗi lấy danh sách bàn: " + e.getMessage() + ConsoleColor.RESET);
        }
        return list;
    }

    public Table getTableById(int id) {
        String sql = "SELECT * FROM tables WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Table(rs.getInt("id"), rs.getInt("table_number"),
                        rs.getInt("capacity"), rs.getString("status"));
            }
        } catch (Exception e) {
            System.out.println(ConsoleColor.RED + "Lỗi lấy bàn theo ID: " + e.getMessage() + ConsoleColor.RESET);
        }
        return null;
    }

    public boolean deleteTable(int id) {
        String sql = "DELETE FROM tables WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println(ConsoleColor.RED + "Lỗi xóa bàn: " + e.getMessage() + ConsoleColor.RESET);
            return false;
        }
    }

    // ✅ Giải phóng bàn sau khi checkout
    public boolean releaseTable(int tableId) {
        String sql = "UPDATE tables SET status='AVAILABLE' WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, tableId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println(ConsoleColor.RED + "Lỗi cập nhật trạng thái bàn: " + e.getMessage() + ConsoleColor.RESET);
        }
        return false;
    }
}
