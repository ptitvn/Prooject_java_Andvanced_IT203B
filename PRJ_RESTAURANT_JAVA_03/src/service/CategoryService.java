package service;

import dao.CategoryDAO;
import model.Category;

import java.util.List;

public class CategoryService {
    private CategoryDAO categoryDAO = new CategoryDAO();

    // Thêm category với kiểm tra hợp lệ
    public boolean addCategory(Category c) {
        if (c.getName() == null || c.getName().trim().isEmpty()) {
            return false; // tên rỗng
        }
        if (c.getName().length() > 50) {
            return false; // tên quá dài
        }
        return categoryDAO.addCategory(c);
    }

    // Sửa category với kiểm tra hợp lệ
    public boolean updateCategory(Category c) {
        if (c.getName() == null || c.getName().trim().isEmpty()) {
            return false; // tên rỗng
        }
        return categoryDAO.updateCategory(c);
    }

    // Xóa category
    public boolean deleteCategory(int id) {
        return categoryDAO.deleteCategory(id);
    }

    // Tìm kiếm category theo từ khóa
    public List<Category> searchCategory(String keyword) {
        return categoryDAO.searchCategory(keyword);
    }

    // Lấy danh sách category theo phân trang
    public List<Category> getCategories(int page, int size) {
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
        return categoryDAO.getCategoryById(id);
    }
}
