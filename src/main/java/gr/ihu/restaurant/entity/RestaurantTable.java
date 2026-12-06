package gr.ihu.restaurant.entity;
import jakarta.persistence.*;

@Entity
@Table(name = "restaurant_tables")
public class RestaurantTable {
    @Id
    @Column(name = "table_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer table_id;

    @Column(name = "capacity", nullable = false)
    private Integer capacity;

    @Column(name = "category", nullable = false)
    private String category;
    public RestaurantTable() {
    }

    public RestaurantTable(Integer id, Integer capacity, String category) {
        table_id = id;
        this.capacity = capacity;
        this.category = category;
    }

    public void setTable_id(Integer table_id) {
        this.table_id = table_id;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Integer getTable_id() {
        return table_id;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public String getCategory() {
        return category;
    }

    @Override
    public String toString() {
        return "-----TABLE DETAILS-----" +
                "\nTable id: " + table_id +
                "\nCapacity: " + capacity +
                "\nCategory: " + category;
    }
}