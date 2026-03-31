package ui;

import model.User;
import service.UserService;
import util.ConsoleColor;

import java.util.List;
import java.util.Scanner;

public class UserUI {
    private final UserService userService = new UserService();

    public void showMenu(Scanner sc) {
        while (true) {
            System.out.println("========== QUẢN LÝ USER ==========");
            System.out.println("1. Xem danh sách");
            System.out.println("2. Thêm user");
            System.out.println("3. Sửa user");
            System.out.println("4. Xóa user");
            System.out.println("0. Quay lại");
            System.out.print("Chọn: ");
            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println(ConsoleColor.RED + "Vui lòng nhập số hợp lệ!" + ConsoleColor.RESET);
                continue;
            }

            switch (choice) {
                case 1 -> viewUsers();
                case 2 -> addUser(sc);
                case 3 -> updateUser(sc);
                case 4 -> deleteUser(sc);
                case 0 -> { return; }
                default -> System.out.println(ConsoleColor.RED + "Vui lòng nhập số hợp lệ!" + ConsoleColor.RESET);
            }
        }
    }

    private void viewUsers() {
        List<User> users = userService.getAllUsers();
        System.out.printf("%-5s %-15s %-20s %-10s %-10s\n", "ID", "Username", "Fullname", "Role", "Status");
        for (User u : users) {
            System.out.printf("%-5d %-15s %-20s %-10s %-10s\n",
                    u.getId(), u.getUsername(), u.getFullname(), u.getRole(), u.getStatus());
        }
    }

    private void addUser(Scanner sc) {
        System.out.print("Username: ");
        String username = sc.nextLine();
        System.out.print("Password: ");
        String password = sc.nextLine();
        System.out.print("Fullname: ");
        String fullname = sc.nextLine();
        System.out.print("Role (CUSTOMER/CHEF/MANAGER/ADMIN): ");
        String role = sc.nextLine().toUpperCase().trim();

        User newUser = new User(0, username, password, fullname, role, "ACTIVE");
        if (userService.register(newUser)) {
            System.out.println(ConsoleColor.GREEN + "Thêm user thành công!" + ConsoleColor.RESET);
        } else {
            System.out.println(ConsoleColor.RED + "Thêm user thất bại!" + ConsoleColor.RESET);
        }
    }

    private void updateUser(Scanner sc) {
        System.out.print("Nhập ID user cần sửa: ");
        int id = Integer.parseInt(sc.nextLine());
        User u = userService.getUserById(id);
        if (u == null) {
            System.out.println(ConsoleColor.YELLOW + "User không tồn tại!" + ConsoleColor.RESET);
            return;
        }
        System.out.print("Fullname mới (" + u.getFullname() + "): ");
        String fullname = sc.nextLine();
        if (!fullname.isEmpty()) u.setFullname(fullname);

        System.out.print("Role mới (" + u.getRole() + "): ");
        String role = sc.nextLine();
        if (!role.isEmpty()) u.setRole(role.toUpperCase().trim());

        System.out.print("Status mới (" + u.getStatus() + "): ");
        String status = sc.nextLine();
        if (!status.isEmpty()) u.setStatus(status.toUpperCase().trim());

        if (userService.updateUser(u)) {
            System.out.println(ConsoleColor.GREEN + "Cập nhật user thành công!" + ConsoleColor.RESET);
        } else {
            System.out.println(ConsoleColor.RED + "Cập nhật user thất bại!" + ConsoleColor.RESET);
        }
    }

    private void deleteUser(Scanner sc) {
        System.out.print("Nhập ID user cần xóa: ");
        int id = Integer.parseInt(sc.nextLine());
        if (userService.deleteUser(id)) {
            System.out.println(ConsoleColor.GREEN + "Xóa user thành công!" + ConsoleColor.RESET);
        } else {
            System.out.println(ConsoleColor.RED + "Xóa user thất bại!" + ConsoleColor.RESET);
        }
    }
}
