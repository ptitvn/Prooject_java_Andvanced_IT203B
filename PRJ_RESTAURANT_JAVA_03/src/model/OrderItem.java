package model;

public class OrderItem {
    private int id;
    private int orderId;
    private int foodId;   // khớp với cột food_id trong DB
    private int quantity;
    private double price;
    private String status;
    private String foodName; // tên món để hiển thị


    public OrderItem(int id, int orderId, int foodId, int quantity, double price, String status) {
        this.id = id;
        this.orderId = orderId;
        this.foodId = foodId;
        this.quantity = quantity;
        this.price = price;
        this.status = status;
    }

    // Getter
    public int getId() { return id; }
    public int getOrderId() { return orderId; }
    public int getFoodId() { return foodId; }
    public int getQuantity() { return quantity; }
    public double getPrice() { return price; }
    public String getStatus() { return status; }
    public String getFoodName() { return foodName; }

    // Setter
    public void setId(int id) { this.id = id; }
    public void setOrderId(int orderId) { this.orderId = orderId; }
    public void setFoodId(int foodId) { this.foodId = foodId; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setPrice(double price) { this.price = price; }
    public void setStatus(String status) { this.status = status; }
    public void setFoodName(String foodName) { this.foodName = foodName; }
}
