package gr.ihu.restaurant.entity;
import jakarta.persistence.*;

import java.math.BigDecimal;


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
    private String itemCategory;

    @Column(name = "unit_price", nullable = false)
    private BigDecimal price;

    @Column(name = "stock_quantity", nullable = false)
    private Integer stock;

    public MenuItem() {
    }

    //den xreiazetai full mallon
    public MenuItem(Integer menuId, String item, String itemCategory, BigDecimal price, Integer stock) {
        this.menuId = menuId;
        this.item = item;
        this.itemCategory = itemCategory;
        this.price = price;
        this.stock = stock;
    }

    //oute sets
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

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getItemCategory() {
        return itemCategory;
    }

    public void setItemCategory(String itemCategory) {
        this.itemCategory = itemCategory;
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
                "\nCategory: " + itemCategory +
                "\nPrice: " + price +
                "\nStock: " + stock;
    }
}
