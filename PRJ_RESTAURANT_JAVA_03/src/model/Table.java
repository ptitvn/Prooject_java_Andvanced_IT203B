package model;

public class Table {
    private int id;
    private int tableNumber;
    private int capacity;
    private String status;

    // Constructor mặc định
    public Table() {}

    // Constructor đầy đủ
    public Table(int id, int tableNumber, int capacity, String status) {
        this.id = id;
        this.tableNumber = tableNumber;
        this.capacity = capacity;
        this.status = status;
    }

    // Getter & Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getTableNumber() { return tableNumber; }
    public void setTableNumber(int tableNumber) { this.tableNumber = tableNumber; }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    // Hiển thị thông tin dễ debug
    @Override
    public String toString() {
        return String.format("Table{id=%d, tableNumber=%d, capacity=%d, status='%s'}",
                id, tableNumber, capacity, status);
    }
}
