package model;

public class Category {
    private int id;
    private String name;

    // Constructor mặc định
    public Category() {
    }

    // Constructor đầy đủ
    public Category(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getter & Setter
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Hiển thị thông tin dễ debug
    @Override
    public String toString() {
        return String.format("Category{id=%d, name='%s'}", id, name);
    }
}
