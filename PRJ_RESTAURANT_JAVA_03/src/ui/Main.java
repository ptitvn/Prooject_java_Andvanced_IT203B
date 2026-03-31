package ui;

import model.User;
import service.UserService;
import util.ConsoleColor;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UserService userService = new UserService();

        while (true) {
            System.out.println("\n====================================");
            System.out.println("        HỆ THỐNG NHÀ HÀNG           ");
            System.out.println("====================================");
            System.out.println("1. Đăng ký (Customer)");
            System.out.println("2. Đăng nhập");
            System.out.println("0. Thoát chương trình");
            System.out.print("Chọn: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println(ConsoleColor.RED + "Lỗi: Vui lòng nhập số!" + ConsoleColor.RESET);
                continue;
            }

            switch (choice) {
                case 1 -> {
                    System.out.println("\n--- ĐĂNG KÝ TÀI KHOẢN ---");
                    String username = inputNotEmpty(sc, "Username: ");
                    // Sử dụng hàm kiểm tra mật khẩu riêng
                    String password = inputPassword(sc, "Password (tối thiểu 6 ký tự): ");
                    String fullname = inputNotEmpty(sc, "Fullname: ");

                    User newUser = new User(0, username, password, fullname, "CUSTOMER", "ACTIVE");
                    if (userService.register(newUser)) {
                        System.out.println(ConsoleColor.GREEN + "Đăng ký thành công!" + ConsoleColor.RESET);
                    } else {
                        System.out.println(ConsoleColor.RED + "Đăng ký thất bại! Tên đăng nhập đã tồn tại." + ConsoleColor.RESET);
                    }
                }
                case 2 -> {
                    System.out.println("\n--- ĐĂNG NHẬP ---");
                    String username = inputNotEmpty(sc, "Username: ");
                    String password = inputNotEmpty(sc, "Password: "); // Đăng nhập thì chỉ cần không trống là được

                    User loggedUser = userService.login(username, password);
                    if (loggedUser == null) {
                        System.out.println(ConsoleColor.RED + "Sai tài khoản hoặc mật khẩu!" + ConsoleColor.RESET);
                        break;
                    }

                    if ("INACTIVE".equalsIgnoreCase(loggedUser.getStatus())) {
                        System.out.println(ConsoleColor.RED + "Tài khoản đã bị khóa!" + ConsoleColor.RESET);
                        break;
                    }

                    System.out.println(ConsoleColor.GREEN + "\nChào mừng " + loggedUser.getFullname() + "!" + ConsoleColor.RESET);
                    handleUserNavigation(loggedUser, sc);
                }
                case 0 -> {
                    System.out.println("Đang thoát...");
                    return;
                }
            }
        }
    }

    /**
     * Hàm kiểm tra mật khẩu: Không trống và phải >= 6 ký tự
     */
    private static String inputPassword(Scanner sc, String label) {
        while (true) {
            System.out.print(label);
            String pass = sc.nextLine().trim();
            if (pass.length() >= 6) {
                return pass;
            }
            System.out.println(ConsoleColor.RED + " >> Lỗi: Mật khẩu phải có ít nhất 6 ký tự!" + ConsoleColor.RESET);
        }
    }

    /**
     * Hàm kiểm tra không được để trống chung
     */
    private static String inputNotEmpty(Scanner sc, String label) {
        while (true) {
            System.out.print(label);
            String input = sc.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println(ConsoleColor.RED + " >> Lỗi: Không được để trống!" + ConsoleColor.RESET);
        }
    }

    private static void handleUserNavigation(User user, Scanner sc) {
        String role = user.getRole().toUpperCase();
        switch (role) {
            case "CUSTOMER" -> new CustomerUI().showMenu(sc, user.getId());
            case "CHEF" -> new ChefUI().showMenu(sc);
            case "MANAGER", "ADMIN" -> new ManagerUI().showMenu(sc);
            default -> System.out.println(ConsoleColor.RED + "Lỗi quyền hạn!" + ConsoleColor.RESET);
        }
    }
}