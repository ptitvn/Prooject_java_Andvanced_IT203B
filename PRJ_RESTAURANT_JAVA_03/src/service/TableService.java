package service;

import dao.TableDAO;
import model.Table;
import java.util.List;

public class TableService {
    private TableDAO dao = new TableDAO();

    // Thêm bàn với kiểm tra hợp lệ
    public boolean addTable(Table t) {
        if (t.getCapacity() <= 0) {
            return false; // sức chứa không hợp lệ
        }
        if (t.getStatus() == null || t.getStatus().trim().isEmpty()) {
            t.setStatus("AVAILABLE"); // mặc định nếu chưa nhập
        }
        return dao.addTable(t);
    }

    // Lấy toàn bộ danh sách bàn
    public List<Table> getAllTables() {
        return dao.getAllTables();
    }

    // Lấy bàn theo ID
    public Table getTableById(int id) {
        return dao.getTableById(id);
    }

    // Sửa bàn với kiểm tra hợp lệ
    public boolean updateTable(Table t) {
        if (t.getCapacity() <= 0) {
            return false; // sức chứa không hợp lệ
        }
        if (t.getStatus() == null || t.getStatus().trim().isEmpty()) {
            return false; // trạng thái không hợp lệ
        }
        return dao.updateTable(t);
    }

    // Xóa bàn
    public boolean deleteTable(int id) {
        return dao.deleteTable(id);
    }

    // ✅ Giải phóng bàn (set status = AVAILABLE)
    public boolean releaseTable(int tableId) {
        return dao.releaseTable(tableId);
    }
}