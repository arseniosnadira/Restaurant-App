package gr.ihu.restaurant.entity;
import jakarta.persistence.*;

@Entity
@Table(name = "restaurant_tables")
public class RestaurantTable {
    @Id
    @Column(name = "table_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer tableId;

    @Column(name = "capacity", nullable = false)
    private Integer tableCapacity;

    @Column(name = "category", nullable = false)
    private String tableCategory;
    public RestaurantTable() {
    }
    //oxi pk se con kai methods
    /*public RestaurantTable(Integer id, Integer tableCapacity, String tableCategory) {
        tableId = id;
        this.tableCapacity = tableCapacity;
        this.tableCategory = tableCategory;
    }*/

    public void setTableId(Integer tableId) {
        this.tableId = tableId;
    }

    public void setTableCapacity(Integer tableCapacity) {
        this.tableCapacity = tableCapacity;
    }

    public void setTableCategory(String tableCategory) {
        this.tableCategory = tableCategory;
    }

    public Integer getTableId() {
        return tableId;
    }

    public Integer getTableCapacity() {
        return tableCapacity;
    }

    public String getTableCategory() {
        return tableCategory;
    }

    @Override
    public String toString() {
        return "-----TABLE DETAILS-----" +
                "\nTable id: " + tableId +
                "\nCapacity: " + tableCapacity +
                "\nCategory: " + tableCategory;
    }
}