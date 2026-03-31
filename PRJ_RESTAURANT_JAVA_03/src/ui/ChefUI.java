package ui;

import model.OrderItem;
import service.OrderItemService;
import util.ConsoleColor;

import java.util.List;
import java.util.Scanner;

public class ChefUI {
    private final OrderItemService orderItemService = new OrderItemService();

    public void showMenu(Scanner sc) {
        while (true) {
            System.out.println("========== MENU ĐẦU BẾP ==========");
            System.out.println("1. Xem món khách đang gọi");
            System.out.println("2. Cập nhật trạng thái món");
            System.out.println("0. Quay lại");
            System.out.print("Chọn: ");
            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println(ConsoleColor.RED + "Vui lòng nhập số hợp lệ!" + ConsoleColor.RESET);
                continue;
            }

            switch (choice) {
                case 1 -> viewPendingItems();
                case 2 -> updateItemStatus(sc);
                case 0 -> { return; }
                default -> System.out.println(ConsoleColor.RED + "Vui lòng nhập số hợp lệ!" + ConsoleColor.RESET);
            }
        }
    }

    // Xem danh sách món đang chờ
    private void viewPendingItems() {
        List<OrderItem> items = orderItemService.getPendingItems();
        if (items.isEmpty()) {
            System.out.println(ConsoleColor.YELLOW + "Không có món nào đang chờ!" + ConsoleColor.RESET);
            return;
        }
        System.out.printf("%-5s %-20s %-10s %-10s\n", "ID", "Tên món", "Số lượng", "Trạng thái");
        for (OrderItem oi : items) {
            System.out.printf("%-5d %-20s %-10d %-10s\n",
                    oi.getId(), oi.getFoodName(), oi.getQuantity(), oi.getStatus());
        }
    }

    // Cập nhật trạng thái món
    private void updateItemStatus(Scanner sc) {
        viewPendingItems();
        System.out.print("Nhập ID món muốn cập nhật: ");
        int id;
        try {
            id = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println(ConsoleColor.RED + "ID không hợp lệ!" + ConsoleColor.RESET);
            return;
        }
        System.out.print("Nhập trạng thái mới (COOKING/READY/SERVED): ");
        String status = sc.nextLine().toUpperCase().trim();
        if (!status.equals("COOKING") && !status.equals("READY") && !status.equals("SERVED")) {
            System.out.println(ConsoleColor.RED + "Trạng thái không hợp lệ!" + ConsoleColor.RESET);
            return;
        }
        if (orderItemService.updateStatus(id, status)) {
            System.out.println(ConsoleColor.GREEN + "Cập nhật trạng thái thành công!" + ConsoleColor.RESET);
        } else {
            System.out.println(ConsoleColor.RED + "Cập nhật trạng thái thất bại!" + ConsoleColor.RESET);
        }
    }
}
