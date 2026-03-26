package service;

import dao.UserDAO;
import model.User;
import util.PasswordUtil;
import java.util.Scanner;

public class UserService {
    private UserDAO userDAO = new UserDAO();

    public User registerFlow(Scanner sc) {
        System.out.print("Username: ");
        String u = sc.nextLine();
        System.out.print("Password: ");
        String p = sc.nextLine();
        User newUser = new User(0, u, PasswordUtil.hashPassword(p), "CUSTOMER", "ACTIVE");
        if (userDAO.register(newUser)) {
            System.out.println("Đăng ký thành công!");
            return newUser;
        }
        return null;
    }

    public User loginFlow(Scanner sc) {
        System.out.print("Username: ");
        String u = sc.nextLine();
        System.out.print("Password: ");
        String p = sc.nextLine();
        User logged = userDAO.login(u, PasswordUtil.hashPassword(p));
        if (logged != null) {
            System.out.println("Đăng nhập thành công!");
        } else {
            System.out.println("Sai thông tin!");
        }
        return logged;
    }
}
