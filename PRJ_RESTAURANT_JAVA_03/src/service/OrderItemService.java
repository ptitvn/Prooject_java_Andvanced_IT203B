package service;

import dao.OrderItemDAO;
import model.OrderItem;

import java.util.List;

public class OrderItemService {
    private final OrderItemDAO orderItemDAO = new OrderItemDAO();

    // ✅ Thêm món: nếu đã có món cùng orderId + foodId + status thì cộng dồn số lượng
    public boolean addOrderItem(OrderItem oi) {
        OrderItem existing = orderItemDAO.findByOrderAndFoodAndStatus(
                oi.getOrderId(),
                oi.getFoodId(),
                oi.getStatus()
        );
        if (existing != null) {
            existing.setQuantity(existing.getQuantity() + oi.getQuantity());
            return orderItemDAO.updateOrderItemQuantity(existing);
        } else {
            return orderItemDAO.addOrderItem(oi);
        }
    }

    // Lấy danh sách món theo order
    public List<OrderItem> getOrderItemsByOrder(int orderId) {
        return orderItemDAO.getOrderItemsByOrder(orderId);
    }

    // Lấy một món theo ID
    public OrderItem getOrderItemById(int id) {
        return orderItemDAO.getOrderItemById(id);
    }

    // Xóa món
    public boolean deleteOrderItem(int id) {
        return orderItemDAO.deleteOrderItem(id);
    }

    // Lấy tất cả món chưa SERVED (cho đầu bếp)
    public List<OrderItem> getPendingItems() {
        return orderItemDAO.getPendingItems();
    }

    // Cập nhật trạng thái món
    public boolean updateStatus(int id, String status) {
        return orderItemDAO.updateStatus(id, status);
    }
}
