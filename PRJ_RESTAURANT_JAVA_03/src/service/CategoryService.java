package service;

import dao.CategoryDAO;
import model.Category;

import java.util.List;

public class CategoryService {
    private CategoryDAO categoryDAO = new CategoryDAO();

    // Thêm category với kiểm tra hợp lệ + chống trùng
    public boolean addCategory(Category c) {
        if (c == null) return false;

        String name = c.getName();

        if (name == null || name.trim().isEmpty()) {
            return false; // tên rỗng
        }

        name = name.trim();

        if (name.length() > 50) {
            return false; // tên quá dài
        }

        // kiểm tra trùng tên
        List<Category> list = categoryDAO.getAllCategories();
        String finalName = name;
        boolean exists = list.stream()
                .anyMatch(cat -> cat.getName().equalsIgnoreCase(finalName));

        if (exists) {
            return false; // trùng tên
        }

        c.setName(name);
        return categoryDAO.addCategory(c);
    }

    // Sửa category với kiểm tra hợp lệ + chống trùng
    public boolean updateCategory(Category c) {
        if (c == null) return false;

        String name = c.getName();

        if (name == null || name.trim().isEmpty()) {
            return false;
        }

        name = name.trim();

        if (name.length() > 50) {
            return false;
        }

        // kiểm tra trùng tên (trừ chính nó)
        List<Category> list = categoryDAO.getAllCategories();
        String finalName = name;
        boolean exists = list.stream()
                .anyMatch(cat -> cat.getName().equalsIgnoreCase(finalName)
                        && cat.getId() != c.getId());

        if (exists) {
            return false;
        }

        c.setName(name);
        return categoryDAO.updateCategory(c);
    }

    // Xóa category (có thể kiểm tra ràng buộc nếu muốn nâng cao)
    public boolean deleteCategory(int id) {
        if (id <= 0) return false;
        return categoryDAO.deleteCategory(id);
    }

    // Tìm kiếm category theo từ khóa
    public List<Category> searchCategory(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return categoryDAO.getAllCategories();
        }
        return categoryDAO.searchCategory(keyword.trim());
    }

    // Lấy danh sách category theo phân trang
    public List<Category> getCategories(int page, int size) {
        if (page <= 0) page = 1;
        if (size <= 0) size = 10;
        return categoryDAO.getCategories(page, size);
    }

    // Đếm tổng số category
    public int countCategories() {
        return categoryDAO.countCategories();
    }

    // Lấy toàn bộ danh sách category
    public List<Category> getAllCategories() {
        return categoryDAO.getAllCategories();
    }

    // Lấy category theo ID
    public Category getCategoryById(int id) {
        if (id <= 0) return null;
        return categoryDAO.getCategoryById(id);
    }
}