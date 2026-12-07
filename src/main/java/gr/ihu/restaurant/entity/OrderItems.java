package gr.ihu.restaurant.entity;
import gr.ihu.restaurant.compositeKeyForOrders.OrderItemsId;
import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "order_items")
public class OrderItems {

    @EmbeddedId
    private OrderItemsId id;

    @ManyToOne
    @MapsId("orderId")
    @JoinColumn(name = "order_id")
    private Order order;

    @ManyToOne
    @MapsId("menuId")
    @JoinColumn(name = "menu_id")
    private MenuItem item;

    @Column(name = "quantity")
    private Integer itemQuantity;

    @Column(name = "subtotal")
    private BigDecimal itemSubtotal;

    public OrderItems() {
    }

    public OrderItems(Order order, MenuItem item, Integer itemQuantity, BigDecimal itemSubtotal) {
        this.id = new OrderItemsId(order.getOrderId(), item.getMenuId());
        this.order = order;
        this.item = item;
        this.itemQuantity = itemQuantity;
        this.itemSubtotal = itemSubtotal;
    }

    public OrderItemsId getId() {
        return id;
    }

    public void setId(OrderItemsId id) {
        this.id = id;
    }

    public BigDecimal getItemSubtotal() {
        return itemSubtotal;
    }

    public void setItemSubtotal(BigDecimal itemSubtotal) {
        this.itemSubtotal = itemSubtotal;
    }

    public Integer getItemQuantity() {
        return itemQuantity;
    }

    public void setItemQuantity(Integer itemQuantity) {
        this.itemQuantity = itemQuantity;
    }

    public MenuItem getItem() {
        return item;
    }

    public void setItem(MenuItem item) {
        this.item = item;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    @Override
    public String toString() {
        return "-----ORDERED ITEM DETAILS-----" +
                "\nOrder id: " + order.getOrderId() +
                "\nItem id: " + item.getMenuId() +
                "\nQuantity: " + itemQuantity +
                "\nSubtotal: " + itemSubtotal;
    }
}
