package ui;

import model.Food;
import model.Order;
import model.OrderItem;
import model.Table;
import service.FoodService;
import service.OrderItemService;
import service.OrderService;
import service.TableService;
import util.ConsoleColor;

import java.util.List;
import java.util.Scanner;

public class CustomerUI {
    private final FoodService foodService = new FoodService();
    private final TableService tableService = new TableService();
    private final OrderService orderService = new OrderService();
    private final OrderItemService orderItemService = new OrderItemService();

    private Order currentOrder; // đơn hàng hiện tại của khách

    public void showMenu(Scanner sc, int customerId) {
        // Load lại đơn hàng đang hoạt động từ DB khi đăng nhập
        currentOrder = orderService.getActiveOrderByCustomer(customerId);

        while (true) {
            System.out.println("====================================");
            System.out.println("          MENU KHÁCH HÀNG           ");
            System.out.println("====================================");
            System.out.println("1. Xem thực đơn");
            System.out.println("2. Đặt bàn");
            System.out.println("3. Gọi món");
            System.out.println("4. Theo dõi món đã gọi");
            System.out.println("5. Hủy món");
            System.out.println("0. Đăng xuất");
            System.out.println("------------------------------------");
            System.out.print("Chọn: ");
            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println(ConsoleColor.RED + "Vui lòng nhập số hợp lệ!" + ConsoleColor.RESET);
                continue;
            }

            switch (choice) {
                case 1 -> viewMenu();
                case 2 -> bookTable(sc, customerId);
                case 3 -> orderFood(sc);
                case 4 -> trackOrders();
                case 5 -> cancelFood(sc);
                case 0 -> {
                    System.out.println(ConsoleColor.GREEN + "Đăng xuất!" + ConsoleColor.RESET);
                    return;
                }
                default -> System.out.println(ConsoleColor.RED + "Vui lòng nhập số hợp lệ!" + ConsoleColor.RESET);
            }
        }
    }

    private void viewMenu() {
        System.out.println("========== THỰC ĐƠN ==========");
        System.out.printf("%-5s %-20s %-10s %-10s\n", "ID", "Tên món", "Giá", "Tồn kho");
        for (Food f : foodService.getAllFoods()) {
            System.out.printf("%-5d %-20s %-10.2f %-10d\n", f.getId(), f.getName(), f.getPrice(), f.getStock());
        }
    }

    private void bookTable(Scanner sc, int customerId) {
        System.out.println("========== DANH SÁCH BÀN ==========");
        System.out.printf("%-5s %-10s %-10s %-10s\n", "ID", "Số bàn", "Sức chứa", "Trạng thái");
        for (Table t : tableService.getAllTables()) {
            System.out.printf("%-5d %-10d %-10d %-10s\n", t.getId(), t.getTableNumber(), t.getCapacity(), t.getStatus());
        }

        int tableId;
        while (true) {
            System.out.print("Nhập ID bàn muốn đặt: ");
            try {
                tableId = Integer.parseInt(sc.nextLine());
                break;
            } catch (NumberFormatException e) {
                System.out.println(ConsoleColor.RED + "ID bàn không hợp lệ, vui lòng nhập lại!" + ConsoleColor.RESET);
            }
        }

        Table chosenTable = tableService.getTableById(tableId);
        if (chosenTable == null || !chosenTable.getStatus().equals("AVAILABLE")) {
            System.out.println(ConsoleColor.RED + "Đặt bàn thất bại!" + ConsoleColor.RESET);
            return;
        }
        chosenTable.setStatus("OCCUPIED");
        tableService.updateTable(chosenTable);

        currentOrder = new Order(0, customerId, tableId, "PENDING", 0);
        if (orderService.addOrder(currentOrder)) {
            System.out.println(ConsoleColor.GREEN + "Đã đặt bàn số " + chosenTable.getTableNumber() + ConsoleColor.RESET);
            // currentOrder giờ đã có ID thực tế từ DB
        } else {
            System.out.println(ConsoleColor.RED + "Đặt bàn thất bại!" + ConsoleColor.RESET);
            currentOrder = null;
        }
    }

    private void orderFood(Scanner sc) {
        if (currentOrder == null || currentOrder.getId() <= 0) {
            System.out.println(ConsoleColor.YELLOW + "Bạn cần đặt bàn trước khi gọi món!" + ConsoleColor.RESET);
            return;
        }
        viewMenu();
        System.out.println("========== GỌI MÓN =============");

        int foodId;
        while (true) {
            System.out.print("Nhập ID món muốn gọi: ");
            try {
                foodId = Integer.parseInt(sc.nextLine());
                break;
            } catch (NumberFormatException e) {
                System.out.println(ConsoleColor.RED + "ID món không hợp lệ, vui lòng nhập lại!" + ConsoleColor.RESET);
            }
        }

        Food chosenFood = foodService.getFoodById(foodId);
        if (chosenFood == null) {
            System.out.println(ConsoleColor.RED + "Món không hợp lệ!" + ConsoleColor.RESET);
            return;
        }

        int qty;
        while (true) {
            System.out.print("Nhập số lượng: ");
            try {
                qty = Integer.parseInt(sc.nextLine());
                if (qty > 0 && qty <= chosenFood.getStock()) break;
                System.out.println(ConsoleColor.RED + "Số lượng không hợp lệ, vui lòng nhập lại!" + ConsoleColor.RESET);
            } catch (NumberFormatException e) {
                System.out.println(ConsoleColor.RED + "Số lượng không hợp lệ, vui lòng nhập lại!" + ConsoleColor.RESET);
            }
        }

        OrderItem oi = new OrderItem(0, currentOrder.getId(), foodId, qty, chosenFood.getPrice(), "PENDING");
        if (orderItemService.addOrderItem(oi)) {
            chosenFood.setStock(chosenFood.getStock() - qty);
            foodService.updateFood(chosenFood);
            System.out.println(ConsoleColor.GREEN + "Bạn đã gọi món: " + chosenFood.getName() + " x" + qty + ConsoleColor.RESET);
        } else {
            System.out.println(ConsoleColor.RED + "Gọi món thất bại!" + ConsoleColor.RESET);
        }
    }

    private void trackOrders() {
        if (currentOrder == null || currentOrder.getId() <= 0) {
            System.out.println(ConsoleColor.YELLOW + "Bạn chưa có đơn hàng nào!" + ConsoleColor.RESET);
            return;
        }
        List<OrderItem> items = orderItemService.getOrderItemsByOrder(currentOrder.getId());
        if (items.isEmpty()) {
            System.out.println(ConsoleColor.YELLOW + "Bạn chưa gọi món nào!" + ConsoleColor.RESET);
            return;
        }
        System.out.println("========== MÓN ĐÃ GỌI ==========");
        System.out.printf("%-5s %-20s %-10s %-10s\n", "ID", "Tên món", "Số lượng", "Trạng thái");
        for (OrderItem oi : items) {
            System.out.printf("%-5d %-20s %-10d %-10s\n", oi.getId(), oi.getFoodName(), oi.getQuantity(), oi.getStatus());
        }
    }

    private void cancelFood(Scanner sc) {
        if (currentOrder == null || currentOrder.getId() <= 0) {
            System.out.println(ConsoleColor.YELLOW + "Bạn chưa có đơn hàng nào!" + ConsoleColor.RESET);
            return;
        }
        trackOrders();

        int id;
        while (true) {
            System.out.print("Nhập ID món muốn hủy: ");
            try {
                id = Integer.parseInt(sc.nextLine());
                break;
            } catch (NumberFormatException e) {
                System.out.println(ConsoleColor.RED + "ID không hợp lệ, vui lòng nhập lại!" + ConsoleColor.RESET);
            }
        }

        OrderItem oi = orderItemService.getOrderItemById(id);
        if (oi == null || !oi.getStatus().equals("PENDING")) {
            System.out.println(ConsoleColor.RED + "Không thể hủy món này!" + ConsoleColor.RESET);
            return;
        }
        Food food = foodService.getFoodById(oi.getFoodId());
        food.setStock(food.getStock() + oi.getQuantity());
        foodService.updateFood(food);

        orderItemService.deleteOrderItem(id);
        System.out.println(ConsoleColor.GREEN + "Đã hủy món!" + ConsoleColor.RESET);
    }
}
