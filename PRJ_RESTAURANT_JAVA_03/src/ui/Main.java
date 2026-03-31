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
            System.out.println("====================================");
            System.out.println("        HỆ THỐNG NHÀ HÀNG           ");
            System.out.println("====================================");
            System.out.println("1. Đăng ký (Customer)");
            System.out.println("2. Đăng nhập");
            System.out.println("0. Thoát chương trình");
            System.out.println("------------------------------------");
            System.out.print("Chọn: ");
            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println(ConsoleColor.RED + "Vui lòng nhập số hợp lệ!" + ConsoleColor.RESET);
                continue;
            }

            switch (choice) {
                case 1 -> {
                    System.out.print("Username: ");
                    String username = sc.nextLine();
                    System.out.print("Password: ");
                    String password = sc.nextLine();
                    System.out.print("Fullname: ");
                    String fullname = sc.nextLine();

                    User newUser = new User(0, username, password, fullname, "CUSTOMER", "ACTIVE");
                    if (userService.register(newUser)) {
                        System.out.println(ConsoleColor.GREEN + "Đăng ký thành công!" + ConsoleColor.RESET);
                    } else {
                        System.out.println(ConsoleColor.RED + "Đăng ký thất bại!" + ConsoleColor.RESET);
                    }
                }
                case 2 -> {
                    System.out.print("Username: ");
                    String username = sc.nextLine();
                    System.out.print("Password: ");
                    String password = sc.nextLine();

                    User loggedUser = userService.login(username, password);
                    if (loggedUser == null) {
                        System.out.println(ConsoleColor.RED + "Đăng nhập thất bại!" + ConsoleColor.RESET);
                        break;
                    }
                    System.out.println(ConsoleColor.GREEN + "Đăng nhập thành công! Xin chào, "
                            + loggedUser.getFullname() + ConsoleColor.RESET);

                    switch (loggedUser.getRole()) {
                        case "CUSTOMER" -> {
                            CustomerUI customerUI = new CustomerUI();
                            customerUI.showMenu(sc, loggedUser.getId());
                        }
                        case "CHEF" -> {
                            ChefUI chefUI = new ChefUI();
                            chefUI.showMenu(sc);
                        }
                        case "MANAGER", "ADMIN" -> {
                            ManagerUI managerUI = new ManagerUI();
                            managerUI.showMenu(sc);
                        }
                        default -> System.out.println(ConsoleColor.RED + "Role không hợp lệ!" + ConsoleColor.RESET);
                    }
                }
                case 0 -> {
                    System.out.println(ConsoleColor.GREEN + "Thoát chương trình!" + ConsoleColor.RESET);
                    return;
                }
                default -> System.out.println(ConsoleColor.RED + "Vui lòng nhập số hợp lệ!" + ConsoleColor.RESET);
            }
        }
    }
}
