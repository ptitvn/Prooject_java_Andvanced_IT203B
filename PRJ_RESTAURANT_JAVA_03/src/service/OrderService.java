package service;

import dao.OrderDAO;
import model.Order;

public class OrderService {
    private final OrderDAO orderDAO = new OrderDAO();

    // Thêm đơn hàng
    public boolean addOrder(Order order) {
        return orderDAO.addOrder(order);
    }

    // Lấy đơn hàng theo ID
    public Order getOrderById(int id) {
        return orderDAO.getOrderById(id);
    }

    // Lấy đơn hàng đang hoạt động theo customer
    public Order getActiveOrderByCustomer(int customerId) {
        return orderDAO.getActiveOrderByCustomer(customerId);
    }

    //  Lấy đơn hàng đang hoạt động theo bàn
    public Order getActiveOrderByTable(int tableId) {
        return orderDAO.getActiveOrderByTable(tableId);
    }

    //  Thanh toán đơn hàng
    public boolean checkoutOrder(int id) {
        Order order = orderDAO.getOrderById(id);
        if (order == null) return false;

        order.setStatus("COMPLETED");
        return orderDAO.checkoutOrder(id);
    }
}
