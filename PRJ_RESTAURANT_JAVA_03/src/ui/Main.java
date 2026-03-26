package ui;

import service.UserService;
import service.CategoryService;
import model.User;
import model.Category;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UserService userService = new UserService();
        CategoryService categoryService = new CategoryService();
        User currentUser = null;

        // Menu đăng ký / đăng nhập
        while (currentUser == null) {
            System.out.println("===== HỆ THỐNG NHÀ HÀNG =====");
            System.out.println("1. Đăng ký (Customer)");
            System.out.println("2. Đăng nhập");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            int choice = sc.nextInt(); sc.nextLine();

            switch (choice) {
                case 1:
                    userService.registerFlow(sc);
                    break;
                case 2:
                    currentUser = userService.loginFlow(sc);
                    break;
                case 0:
                    System.out.println("Thoát chương trình.");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }

        // Sau khi đăng nhập thành công → menu quản lý Category
        while (true) {
            System.out.println("=== MENU QUẢN LÝ CATEGORY ===");
            System.out.println("1. Thêm Category");
            System.out.println("2. Sửa Category");
            System.out.println("3. Xóa Category");
            System.out.println("4. Tìm kiếm Category");
            System.out.println("5. Xem Category (phân trang)");
            System.out.println("0. Đăng xuất");
            System.out.print("Chọn: ");
            int choice = sc.nextInt(); sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Tên category: ");
                    String name = sc.nextLine();
                    Category c = new Category(0, name);
                    if (categoryService.addCategory(c)) {
                        System.out.println("Thêm thành công!");
                    } else {
                        System.out.println("Thêm thất bại!");
                    }
                    break;

                case 2:
                    System.out.print("ID cần sửa: ");
                    int idUpdate = sc.nextInt(); sc.nextLine();
                    System.out.print("Tên mới: ");
                    String newName = sc.nextLine();
                    Category cUpdate = new Category(idUpdate, newName);
                    if (categoryService.updateCategory(cUpdate)) {
                        System.out.println("Cập nhật thành công!");
                    } else {
                        System.out.println("Cập nhật thất bại!");
                    }
                    break;

                case 3:
                    System.out.print("ID cần xóa: ");
                    int idDelete = sc.nextInt(); sc.nextLine();
                    if (categoryService.deleteCategory(idDelete)) {
                        System.out.println("Xóa thành công!");
                    } else {
                        System.out.println("Xóa thất bại!");
                    }
                    break;

                case 4:
                    System.out.print("Từ khóa: ");
                    String keyword = sc.nextLine();
                    List<Category> searchList = categoryService.searchCategory(keyword);
                    System.out.println("Kết quả tìm kiếm:");
                    for (Category cat : searchList) {
                        System.out.println(cat.getId() + " - " + cat.getName());
                    }
                    break;

                case 5:
                    int size = 3; // số bản ghi mỗi trang
                    int total = categoryService.countCategories();
                    int totalPages = (int) Math.ceil((double) total / size);
                    int currentPage = 1;
                    while (true) {
                        List<Category> list = categoryService.getCategories(currentPage, size);
                        System.out.println("Trang " + currentPage + "/" + totalPages);
                        for (Category cat : list) {
                            System.out.println(cat.getId() + " - " + cat.getName());
                        }
                        System.out.print("Nhập số trang (0 để thoát): ");
                        int nextPage = sc.nextInt(); sc.nextLine();
                        if (nextPage == 0) break;
                        if (nextPage >= 1 && nextPage <= totalPages) currentPage = nextPage;
                    }
                    break;

                case 0:
                    System.out.println("Đăng xuất thành công!");
                    return;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}
