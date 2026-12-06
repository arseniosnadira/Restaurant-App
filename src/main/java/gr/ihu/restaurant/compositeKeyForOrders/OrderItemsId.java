package gr.ihu.restaurant.compositeKeyForOrders;
import jakarta.persistence.*;
import java.io.Serializable;

@Embeddable
public class OrderItemsId implements Serializable {
    @Column(name = "order_id")
    private Integer orderId;

    @Column(name = "menu_id")
    private Integer menuId;

    public OrderItemsId(Integer orderId, Integer menuId) {
        this.orderId = orderId;
        this.menuId = menuId;
    }

    public OrderItemsId() {
    }

    public Integer getOrderId() {
        return orderId;
    }

    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }

    public Integer getMenuId() {
        return menuId;
    }

    public void setMenuId(Integer menuId) {
        this.menuId = menuId;
    }
}
