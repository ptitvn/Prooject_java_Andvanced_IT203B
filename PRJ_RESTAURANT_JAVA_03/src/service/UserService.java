package service;

import dao.UserDAO;
import model.User;
import util.PasswordUtil;

import java.util.List;

public class UserService {
    private UserDAO userDAO = new UserDAO();

    // Đăng ký user mới (validate cơ bản)
    public boolean register(User user) {
        if (user.getUsername() == null || user.getUsername().trim().isEmpty()) {
            return false; // username rỗng
        }
        if (user.getUsername().contains(" ")) {
            return false; // username chứa khoảng trắng
        }
        if (user.getUsername().length() > 30) {
            return false; // username quá dài
        }
        if (user.getFullname() == null || user.getFullname().trim().isEmpty()) {
            return false; // fullname rỗng
        }
        if (user.getFullname().length() < 2 || user.getFullname().length() > 50) {
            return false; // fullname không hợp lệ
        }
        if (user.getPassword() == null || user.getPassword().length() < 6) {
            return false; // mật khẩu quá ngắn
        }

        // Hash mật khẩu trước khi lưu
        user.setPassword(PasswordUtil.hashPassword(user.getPassword()));
        return userDAO.register(user);
    }

    // Đăng nhập (validate cơ bản)
    public User login(String username, String password) {
        if (username == null || username.trim().isEmpty() ||
                password == null || password.trim().isEmpty()) {
            return null;
        }

        User user = userDAO.login(username, PasswordUtil.hashPassword(password));

        if (user != null && "DISABLED".equalsIgnoreCase(user.getStatus())) {
            return null;
        }

        return user;
    }

    // Quản lý user (CRUD)
    public List<User> getAllUsers() { return userDAO.getAllUsers(); }
    public User getUserById(int id) { return userDAO.getUserById(id); }
    public boolean updateUser(User u) { return userDAO.updateUser(u); }
    public boolean deleteUser(int id) { return userDAO.deleteUser(id); }
    //voo hieu hoa
    public boolean disableUser(int id) {
        return userDAO.disableUser(id);
    }
    public boolean enableUser(int id) {
        return userDAO.enableUser(id);
    }

}
