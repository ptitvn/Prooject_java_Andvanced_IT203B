package service;

import dao.FoodDAO;
import model.Food;

import java.util.List;

public class FoodService {
    private FoodDAO dao = new FoodDAO();

    // Thêm món với kiểm tra hợp lệ
    public boolean addFood(Food f) {
        if (f.getName() == null || f.getName().trim().isEmpty()) return false;
        if (f.getPrice() <= 0) return false;
        if (f.getStock() < 0) return false;

        // kiểm tra trùng tên
        List<Food> allFoods = dao.getAllFoods();
        boolean exists = allFoods.stream()
                .anyMatch(food -> food.getName().equalsIgnoreCase(f.getName()));
        if (exists) {
            return false;
        }

        return dao.addFood(f);
    }


    // Lấy toàn bộ danh sách món
    public List<Food> getAllFoods() {
        return dao.getAllFoods();
    }

    // Lấy món theo ID
    public Food getFoodById(int id) {
        return dao.getFoodById(id);
    }

    // Sửa món với kiểm tra hợp lệ
    public boolean updateFood(Food f) {
        if (f.getName() == null || f.getName().trim().isEmpty()) {
            return false; // tên rỗng
        }
        if (f.getPrice() <= 0) {
            return false; // giá không hợp lệ
        }
        if (f.getStock() < 0) {
            return false; // tồn kho không hợp lệ
        }
        return dao.updateFood(f);
    }

    // Xóa món
    public boolean deleteFood(int id) {
        return dao.deleteFood(id);
    }
}
