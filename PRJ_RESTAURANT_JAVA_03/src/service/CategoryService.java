package service;

import dao.CategoryDAO;
import model.Category;
import java.util.List;

public class CategoryService {
    private CategoryDAO categoryDAO = new CategoryDAO();

    public boolean addCategory(Category c) { return categoryDAO.addCategory(c); }
    public boolean updateCategory(Category c) { return categoryDAO.updateCategory(c); }
    public boolean deleteCategory(int id) { return categoryDAO.deleteCategory(id); }
    public List<Category> searchCategory(String keyword) { return categoryDAO.searchCategory(keyword); }
    public List<Category> getCategories(int page, int size) { return categoryDAO.getCategories(page, size); }
    public int countCategories() { return categoryDAO.countCategories(); }
}
