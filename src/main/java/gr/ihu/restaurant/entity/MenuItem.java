package gr.ihu.restaurant.entity;
import jakarta.persistence.*;


@Entity
@Table(name = "menu_items")
public class MenuItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "menu_id")
    private Integer menuId;

    @Column(name = "item_name", nullable = false)
    private String item;

    @Column(name = "category", nullable = false)
    private String category;

    @Column(name = "unit_price", nullable = false)
    private Double price;

    @Column(name = "stock_quantity", nullable = false)
    private Integer stock;

    public MenuItem() {
    }

    public MenuItem(Integer menuId, String item, String category, Double price, Integer stock) {
        this.menuId = menuId;
        this.item = item;
        this.category = category;
        this.price = price;
        this.stock = stock;
    }

    public Integer getMenuId() {
        return menuId;
    }

    public void setMenuId(Integer menuId) {
        this.menuId = menuId;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    @Override
    public String toString() {
        return "-----ITEM DETAILS-----" +
                "\nItem id: " + menuId +
                "\nItem name: " + item +
                "\nCategory: " + category +
                "\nPrice: " + price +
                "\nStock: " + stock;
    }
}
