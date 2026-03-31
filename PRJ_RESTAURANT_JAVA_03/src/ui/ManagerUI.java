package ui;

import service.FoodService;
import service.TableService;
import service.CategoryService;
import service.UserService;
import service.OrderService;
import service.OrderItemService;
import model.Food;
import model.Table;
import model.Category;
import model.User;
import model.Order;
import model.OrderItem;
import util.ConsoleColor;

import java.text.DecimalFormat;
import java.util.*;

public class ManagerUI {
    public static void showMenu(Scanner sc) {
        FoodService foodService = new FoodService();
        TableService tableService = new TableService();
        CategoryService categoryService = new CategoryService();
        UserService userService = new UserService();
        OrderService orderService = new OrderService();
        OrderItemService orderItemService = new OrderItemService();

        while (true) {
            System.out.println("====================================");
            System.out.println("       MENU QUẢN LÝ NHÀ HÀNG        ");
            System.out.println("====================================");
            System.out.println("1. Quản lý Món ăn");
            System.out.println("2. Quản lý Bàn ăn");
            System.out.println("3. Quản lý Danh mục");
            System.out.println("4. Quản lý User");
            System.out.println("5. Thanh toán & Hóa đơn");
            System.out.println("6. Duyệt món theo bàn");
            System.out.println("0. Đăng xuất");
            System.out.println("------------------------------------");
            System.out.print("Chọn: ");
            int choice = readInt(sc);

            switch (choice) {
                case 1 -> manageFoods(sc, foodService);
                case 2 -> manageTables(sc, tableService);
                case 3 -> manageCategories(sc, categoryService);
                case 4 -> manageUsers(sc, userService);
                case 5 -> checkout(sc, orderService, tableService, orderItemService);
                case 6 -> approveItems(sc, orderService, orderItemService);
                case 0 -> {
                    System.out.println(ConsoleColor.GREEN + "Đăng xuất!" + ConsoleColor.RESET);
                    return;
                }
                default -> System.out.println(ConsoleColor.RED + "Lựa chọn không hợp lệ!" + ConsoleColor.RESET);
            }
        }
    }

    private static int readInt(Scanner sc) {
        while (true) {
            String input = sc.nextLine();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print(ConsoleColor.RED + "Vui lòng nhập số hợp lệ: " + ConsoleColor.RESET);
            }
        }
    }

    private static double readDouble(Scanner sc) {
        while (true) {
            String input = sc.nextLine();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.print(ConsoleColor.RED + "Vui lòng nhập số thực hợp lệ: " + ConsoleColor.RESET);
            }
        }
    }

    // ================= FOOD CRUD =================
    private static void manageFoods(Scanner sc, FoodService foodService) {
        while (true) {
            System.out.println("========== QUẢN LÝ MÓN ĂN ==========");
            System.out.println("1. Xem danh sách");
            System.out.println("2. Thêm món");
            System.out.println("3. Sửa món");
            System.out.println("4. Xóa món");
            System.out.println("5. Tìm kiếm món theo tên");
            System.out.println("0. Quay lại");
            System.out.print("Chọn: ");
            int choice = readInt(sc);

            switch (choice) {
                case 1 -> {
                    System.out.printf("%-5s %-20s %-10s %-10s\n", "ID", "Tên món", "Giá", "Tồn kho");
                    for (Food f : foodService.getAllFoods()) {
                        System.out.printf("%-5d %-20s %-10.2f %-10d\n",
                                f.getId(), f.getName(), f.getPrice(), f.getStock());
                    }
                }
                case 2 -> {
                    String name;
                    do {
                        System.out.print("Tên món: ");
                        name = sc.nextLine().trim();
                        if (name.isEmpty())
                            System.out.println(ConsoleColor.RED + "Tên món không được để trống!" + ConsoleColor.RESET);
                    } while (name.isEmpty());

                    double price;
                    do {
                        System.out.print("Giá: ");
                        price = readDouble(sc);
                        if (price <= 0)
                            System.out.println(ConsoleColor.RED + "Giá phải lớn hơn 0!" + ConsoleColor.RESET);
                    } while (price <= 0);

                    int stock;
                    do {
                        System.out.print("Tồn kho: ");
                        stock = readInt(sc);
                        if (stock < 0)
                            System.out.println(ConsoleColor.RED + "Tồn kho không hợp lệ!" + ConsoleColor.RESET);
                    } while (stock < 0);

                    if (foodService.addFood(new Food(0, name, price, stock))) {
                        System.out.println(ConsoleColor.GREEN + "Đã thêm món!" + ConsoleColor.RESET);
                    } else {
                        System.out.println(ConsoleColor.RED + "Thêm món thất bại!" + ConsoleColor.RESET);
                    }
                }
                case 3 -> {
                    System.out.print("ID món cần sửa: ");
                    int id = readInt(sc);
                    Food f = foodService.getFoodById(id);
                    if (f == null) {
                        System.out.println(ConsoleColor.YELLOW + "Không tìm thấy món!" + ConsoleColor.RESET);
                    } else {
                        System.out.print("Tên mới (Enter giữ nguyên): ");
                        String newName = sc.nextLine();
                        if (!newName.isEmpty()) f.setName(newName);

                        System.out.print("Giá mới (-1 giữ nguyên): ");
                        double newPrice = readDouble(sc);
                        if (newPrice > 0) f.setPrice(newPrice);

                        System.out.print("Tồn kho mới (-1 giữ nguyên): ");
                        int newStock = readInt(sc);
                        if (newStock >= 0) f.setStock(newStock);

                        if (foodService.updateFood(f)) {
                            System.out.println(ConsoleColor.GREEN + "Đã sửa món!" + ConsoleColor.RESET);
                        } else {
                            System.out.println(ConsoleColor.RED + "Sửa món thất bại!" + ConsoleColor.RESET);
                        }
                    }
                }
                case 4 -> {
                    System.out.print("ID món cần xóa: ");
                    int id = readInt(sc);
                    Food f = foodService.getFoodById(id);
                    if (f == null) {
                        System.out.println(ConsoleColor.YELLOW + "Không tìm thấy món!" + ConsoleColor.RESET);
                    } else {
                        System.out.println("Bạn có chắc muốn xóa " + f.getName() + "? (y/n)");
                        String confirm = sc.nextLine();
                        if (confirm.equalsIgnoreCase("y")) {
                            if (foodService.deleteFood(id)) {
                                System.out.println(ConsoleColor.GREEN + "Đã xóa món!" + ConsoleColor.RESET);
                            } else {
                                System.out.println(ConsoleColor.RED + "Xóa món thất bại!" + ConsoleColor.RESET);
                            }
                        }
                    }
                }
                case 5 -> {
                    System.out.print("Nhập tên món muốn tìm: ");
                    String keyword = sc.nextLine().trim();
                    var results = foodService.getAllFoods().stream()
                            .filter(food -> food.getName().toLowerCase().contains(keyword.toLowerCase()))
                            .toList();
                    if (results.isEmpty()) {
                        System.out.println(ConsoleColor.YELLOW + "Không tìm thấy món nào phù hợp!" + ConsoleColor.RESET);
                    } else {
                        System.out.printf("%-5s %-20s %-10s %-10s\n", "ID", "Tên món", "Giá", "Tồn kho");
                        for (Food f : results) {
                            System.out.printf("%-5d %-20s %-10.2f %-10d\n",
                                    f.getId(), f.getName(), f.getPrice(), f.getStock());
                        }
                    }
                }
                case 0 -> {
                    return;
                }
            }
        }
    }

    // ================= TABLE CRUD =================
    private static void manageTables(Scanner sc, TableService tableService) {
        while (true) {
            System.out.println("========== QUẢN LÝ BÀN ĂN ==========");
            System.out.println("1. Xem danh sách");
            System.out.println("2. Thêm bàn");
            System.out.println("3. Sửa bàn");
            System.out.println("4. Xóa bàn");
            System.out.println("0. Quay lại");
            System.out.print("Chọn: ");
            int choice = readInt(sc);

            switch (choice) {
                case 1 -> {
                    System.out.printf("%-5s %-10s %-10s %-10s\n", "ID", "Số bàn", "Sức chứa", "Trạng thái");
                    for (Table t : tableService.getAllTables()) {
                        System.out.printf("%-5d %-10d %-10d %-10s\n",
                                t.getId(), t.getTableNumber(), t.getCapacity(), t.getStatus());
                    }
                }
                case 2 -> {
                    int number;
                    do {
                        System.out.print("Số bàn: ");
                        number = readInt(sc);
                        if (number <= 0)
                            System.out.println(ConsoleColor.RED + "Số bàn phải lớn hơn 0!" + ConsoleColor.RESET);
                    } while (number <= 0);

                    int capacity;
                    do {
                        System.out.print("Sức chứa: ");
                        capacity = readInt(sc);
                        if (capacity <= 0)
                            System.out.println(ConsoleColor.RED + "Sức chứa phải lớn hơn 0!" + ConsoleColor.RESET);
                    } while (capacity <= 0);

                    if (tableService.addTable(new Table(0, number, capacity, "AVAILABLE"))) {
                        System.out.println(ConsoleColor.GREEN + "Đã thêm bàn!" + ConsoleColor.RESET);
                    } else {
                        System.out.println(ConsoleColor.RED + "Thêm bàn thất bại!" + ConsoleColor.RESET);
                    }
                }
                case 3 -> {
                    System.out.print("ID bàn cần sửa: ");
                    int id = readInt(sc);
                    Table t = tableService.getTableById(id);
                    if (t == null) {
                        System.out.println(ConsoleColor.YELLOW + "Không tìm thấy bàn!" + ConsoleColor.RESET);
                    } else {
                        System.out.print("Số bàn mới (-1 giữ nguyên): ");
                        int newNumber = readInt(sc);
                        if (newNumber > 0) t.setTableNumber(newNumber);

                        System.out.print("Sức chứa mới (-1 giữ nguyên): ");
                        int newCapacity = readInt(sc);
                        if (newCapacity > 0) t.setCapacity(newCapacity);

                        System.out.print("Trạng thái mới AVAILABLE | OCCUPIED (Enter giữ nguyên): ");
                        String newStatus = sc.nextLine();
                        if (!newStatus.isEmpty()) t.setStatus(newStatus);

                        if (tableService.updateTable(t)) {
                            System.out.println(ConsoleColor.GREEN + "Đã sửa bàn!" + ConsoleColor.RESET);
                        } else {
                            System.out.println(ConsoleColor.RED + "Sửa bàn thất bại!" + ConsoleColor.RESET);
                        }
                    }
                }
                case 4 -> {
                    System.out.print("ID bàn cần xóa: ");
                    int id = readInt(sc);
                    Table t = tableService.getTableById(id);
                    if (t == null) {
                        System.out.println(ConsoleColor.YELLOW + "Không tìm thấy bàn!" + ConsoleColor.RESET);
                    } else {
                        System.out.println("Bạn có chắc muốn xóa bàn số " + t.getTableNumber() + "? (y/n)");
                        String confirm = sc.nextLine();
                        if (confirm.equalsIgnoreCase("y")) {
                            if (tableService.deleteTable(id)) {
                                System.out.println(ConsoleColor.GREEN + "Đã xóa bàn!" + ConsoleColor.RESET);
                            } else {
                                System.out.println(ConsoleColor.RED + "Xóa bàn thất bại!" + ConsoleColor.RESET);
                            }
                        }
                    }
                }
                case 0 -> {
                    return;
                }
            }
        }
    }

    // ================= CATEGORY CRUD =================
    private static void manageCategories(Scanner sc, CategoryService categoryService) {
        while (true) {
            System.out.println("========== QUẢN LÝ DANH MỤC ==========");
            System.out.println("1. Xem danh sách");
            System.out.println("2. Thêm danh mục");
            System.out.println("3. Sửa danh mục");
            System.out.println("4. Xóa danh mục");
            System.out.println("0. Quay lại");
            System.out.print("Chọn: ");
            int choice = readInt(sc);

            switch (choice) {
                case 1 -> categoryService.getAllCategories()
                        .forEach(c -> System.out.printf("%-5d %-20s\n", c.getId(), c.getName()));
                case 2 -> {
                    String name;
                    do {
                        System.out.print("Tên danh mục: ");
                        name = sc.nextLine().trim();
                        if (name.isEmpty())
                            System.out.println(ConsoleColor.RED + "Tên danh mục không được để trống!" + ConsoleColor.RESET);
                    } while (name.isEmpty());

                    if (categoryService.addCategory(new Category(0, name))) {
                        System.out.println(ConsoleColor.GREEN + "Đã thêm danh mục!" + ConsoleColor.RESET);
                    } else {
                        System.out.println(ConsoleColor.RED + "Thêm danh mục thất bại!" + ConsoleColor.RESET);
                    }
                }
                case 3 -> {
                    System.out.print("ID danh mục cần sửa: ");
                    int id = readInt(sc);
                    Category c = categoryService.getCategoryById(id);
                    if (c == null) {
                        System.out.println(ConsoleColor.YELLOW + "Không tìm thấy danh mục!" + ConsoleColor.RESET);
                    } else {
                        String newName;
                        do {
                            System.out.print("Tên mới: ");
                            newName = sc.nextLine().trim();
                            if (newName.isEmpty())
                                System.out.println(ConsoleColor.RED + "Tên mới không được để trống!" + ConsoleColor.RESET);
                        } while (newName.isEmpty());

                        c.setName(newName);
                        if (categoryService.updateCategory(c)) {
                            System.out.println(ConsoleColor.GREEN + "Đã sửa danh mục!" + ConsoleColor.RESET);
                        } else {
                            System.out.println(ConsoleColor.RED + "Sửa danh mục thất bại!" + ConsoleColor.RESET);
                        }
                    }
                }
                case 4 -> {
                    System.out.print("ID danh mục cần xóa: ");
                    int id = readInt(sc);
                    Category c = categoryService.getCategoryById(id);
                    if (c == null) {
                        System.out.println(ConsoleColor.YELLOW + "Không tìm thấy danh mục!" + ConsoleColor.RESET);
                    } else {
                        System.out.println("Bạn có chắc muốn xóa " + c.getName() + "? (y/n)");
                        String confirm = sc.nextLine();
                        if (confirm.equalsIgnoreCase("y")) {
                            if (categoryService.deleteCategory(id)) {
                                System.out.println(ConsoleColor.GREEN + "Đã xóa danh mục!" + ConsoleColor.RESET);
                            } else {
                                System.out.println(ConsoleColor.RED + "Xóa danh mục thất bại!" + ConsoleColor.RESET);
                            }
                        }
                    }
                }
                case 0 -> {
                    return;
                }
            }
        }
    }

    // ================= USER CRUD =================
    private static void manageUsers(Scanner sc, UserService userService) {
        while (true) {
            System.out.println("========== QUẢN LÝ USER ==========");
            System.out.println("1. Xem danh sách");
            System.out.println("2. Tạo tài khoản đầu bếp mới");
            System.out.println("3. Vô hiệu hóa user");
            System.out.println("4. Xóa user");
            System.out.println("5. Bỏ vô hiệu hóa");
            System.out.println("0. Quay lại");
            System.out.print("Chọn: ");
            int choice = readInt(sc);

            switch (choice) {
                case 1 -> userService.getAllUsers()
                        .forEach(u -> System.out.printf("%-5d %-15s %-20s %-10s %-10s\n",
                                u.getId(), u.getUsername(), u.getFullname(), u.getRole(), u.getStatus()));
                case 2 -> {
                    String username;
                    do {
                        System.out.print("Username: ");
                        username = sc.nextLine().trim();
                        if (username.isEmpty()) {
                            System.out.println(ConsoleColor.RED + "Username không được để trống!" + ConsoleColor.RESET);
                        }
                    } while (username.isEmpty());

                    String password;
                    do {
                        System.out.print("Password: ");
                        password = sc.nextLine().trim();
                        if (password.isEmpty()) {
                            System.out.println(ConsoleColor.RED + "Password không được để trống!" + ConsoleColor.RESET);
                        }
                    } while (password.isEmpty());

                    String fullname;
                    do {
                        System.out.print("Fullname: ");
                        fullname = sc.nextLine().trim();
                        if (fullname.isEmpty()) {
                            System.out.println(ConsoleColor.RED + "Fullname không được để trống!" + ConsoleColor.RESET);
                        }
                    } while (fullname.isEmpty());

                    User chef = new User(0, username, password, fullname, "CHEF", "ACTIVE");
                    if (userService.register(chef)) {
                        System.out.println(ConsoleColor.GREEN + "Đã tạo tài khoản đầu bếp!" + ConsoleColor.RESET);
                    } else {
                        System.out.println(ConsoleColor.RED + "Tạo tài khoản thất bại!" + ConsoleColor.RESET);
                    }
                }

                case 3 -> {
                    System.out.print("ID user cần vô hiệu hóa: ");
                    int id = readInt(sc);

                    User u = userService.getUserById(id);
                    if (u == null) {
                        System.out.println(ConsoleColor.YELLOW + "Không tìm thấy user với ID này!" + ConsoleColor.RESET);
                    } else if (u.getRole().equals("ADMIN")) {
                        System.out.println(ConsoleColor.YELLOW + "Không thể vô hiệu hóa tài khoản ADMIN!" + ConsoleColor.RESET);
                    } else {
                        if (u.getStatus().equals("DISABLED")) {
                            System.out.println(ConsoleColor.YELLOW + "User này đã bị vô hiệu hóa trước đó!" + ConsoleColor.RESET);
                        } else {
                            boolean success = userService.disableUser(id);
                            if (success) {
                                System.out.println(ConsoleColor.GREEN + "Đã vô hiệu hóa user: " + u.getUsername() + ConsoleColor.RESET);
                            } else {
                                System.out.println(ConsoleColor.RED + "Không thể vô hiệu hóa user này!" + ConsoleColor.RESET);
                            }
                        }
                    }
                }

                case 4 -> {
                    System.out.print("ID user cần xóa: ");
                    int id = readInt(sc);
                    User u = userService.getUserById(id);
                    if (u == null) {
                        System.out.println(ConsoleColor.YELLOW + "Không tìm thấy user với ID này!" + ConsoleColor.RESET);
                    } else {
                        System.out.println("Bạn có chắc muốn xóa user " + u.getUsername() + "? (y/n)");
                        String confirm = sc.nextLine();
                        if (confirm.equalsIgnoreCase("y")) {
                            if (userService.deleteUser(id)) {
                                System.out.println(ConsoleColor.GREEN + "Đã xóa user!" + ConsoleColor.RESET);
                            } else {
                                System.out.println(ConsoleColor.RED + "Xóa user thất bại!" + ConsoleColor.RESET);
                            }
                        }
                    }
                }
                case 5 -> {
                    System.out.print("ID user cần kích hoạt lại: ");
                    int id = readInt(sc);
                    User u = userService.getUserById(id);
                    if (u == null) {
                        System.out.println(ConsoleColor.YELLOW + "Không tìm thấy user với ID này!" + ConsoleColor.RESET);
                    } else if (u.getStatus().equals("ACTIVE")) {
                        System.out.println(ConsoleColor.YELLOW + "User này đang hoạt động rồi!" + ConsoleColor.RESET);
                    } else {
                        if (userService.enableUser(id)) {
                            System.out.println(ConsoleColor.GREEN + "Đã kích hoạt lại user: " + u.getUsername() + ConsoleColor.RESET);
                        } else {
                            System.out.println(ConsoleColor.RED + "Không thể kích hoạt lại user này!" + ConsoleColor.RESET);
                        }
                    }
                }


                case 0 -> {
                    return;
                }
            }
        }
    }

    // ================= THANH TOÁN & HÓA ĐƠN =================
    private static void checkout(Scanner sc, OrderService orderService, TableService tableService, OrderItemService orderItemService) {
        System.out.print("Nhập ID bàn muốn thanh toán: ");
        int tableId = readInt(sc);

        Order order = orderService.getActiveOrderByTable(tableId);
        if (order == null) {
            System.out.println(ConsoleColor.YELLOW + "Không có đơn hàng nào cho bàn này!" + ConsoleColor.RESET);
            return;
        }

        List<OrderItem> items = orderItemService.getOrderItemsByOrder(order.getId());
        double total = items.stream().mapToDouble(i -> i.getPrice() * i.getQuantity()).sum();

        //  Định dạng số tiền
        DecimalFormat df = new DecimalFormat("#,###.00");
        System.out.println("Tổng tiền bàn " + tableId + ": " + df.format(total) + " đ");

        if (orderService.checkoutOrder(order.getId())) {
            tableService.releaseTable(tableId);
            System.out.println(ConsoleColor.GREEN + "Thanh toán thành công, bàn đã được giải phóng!" + ConsoleColor.RESET);
        } else {
            System.out.println(ConsoleColor.RED + "Thanh toán thất bại!" + ConsoleColor.RESET);
        }
    }

    // ================= DUYỆT MÓN THEO BÀN =================
    private static void approveItems(Scanner sc, OrderService orderService, OrderItemService orderItemService) {
        System.out.print("Nhập ID bàn muốn duyệt món: ");
        int tableId = readInt(sc);

        Order order = orderService.getActiveOrderByTable(tableId);
        if (order == null) {
            System.out.println(ConsoleColor.YELLOW + "Không có đơn hàng nào cho bàn này!" + ConsoleColor.RESET);
            return;
        }

        List<OrderItem> items = orderItemService.getOrderItemsByOrder(order.getId());
        System.out.printf("%-5s %-20s %-10s %-10s\n", "ID", "Tên món", "Số lượng", "Trạng thái");
        for (OrderItem oi : items) {
            System.out.printf("%-5d %-20s %-10d %-10s\n", oi.getId(), oi.getFoodName(), oi.getQuantity(), oi.getStatus());
        }

        System.out.print("Nhập ID món muốn duyệt: ");
        int id = readInt(sc);
        OrderItem oi = orderItemService.getOrderItemById(id);

        if (oi == null) {
            System.out.println(ConsoleColor.RED + "Món không hợp lệ!" + ConsoleColor.RESET);
            return;
        }

        if (oi.getStatus().equals("READY")) {
            if (orderItemService.updateStatus(id, "SERVED")) {
                System.out.println(ConsoleColor.GREEN + "Món đã được duyệt và SERVED!" + ConsoleColor.RESET);
            } else {
                System.out.println(ConsoleColor.RED + "Duyệt món thất bại!" + ConsoleColor.RESET);
            }
        } else {
            System.out.println(ConsoleColor.YELLOW + "Chỉ duyệt món đã nấu xong (READY)!" + ConsoleColor.RESET);
        }
    }
}