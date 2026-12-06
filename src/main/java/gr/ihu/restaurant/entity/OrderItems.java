package gr.ihu.restaurant.entity;
import gr.ihu.restaurant.compositeKeyForOrders.OrderItemsId;
import jakarta.persistence.*;

@Entity
@Table(name = "order_items")
public class OrderItems {

    @EmbeddedId
    private OrderItemsId id;

    @ManyToOne
    @MapsId("order_id")
    @JoinColumn(name = "order_id")
    private Order order;

    @ManyToOne
    @MapsId("menu_id")
    @JoinColumn(name = "menu_id")
    private MenuItem item;

    @Column(name = "quantity")
    private Integer quantity;

    @Column(name = "subtotal")
    private Double subtotal;

    public OrderItems() {
    }

    public OrderItems(Order order, MenuItem item, Integer quantity, Double subtotal) {
        this.id = new OrderItemsId(order.getOrderId(), item.getMenuId());
        this.order = order;
        this.item = item;
        this.quantity = quantity;
        this.subtotal = subtotal;
    }

    public OrderItemsId getId() {
        return id;
    }

    public void setId(OrderItemsId id) {
        this.id = id;
    }

    public Double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(Double subtotal) {
        this.subtotal = subtotal;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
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
                "\nQuantity: " + quantity +
                "\nSubtotal: " + subtotal;
    }
}
