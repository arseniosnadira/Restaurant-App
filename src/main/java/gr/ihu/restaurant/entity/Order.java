package gr.ihu.restaurant.entity;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.sql.Timestamp;

@Entity
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_id")
    private Integer orderId;

    @ManyToOne
    @JoinColumn(name = "reservation_id", nullable = false)
    private Reservation reservation;

    @Column(name = "total_amount", nullable = false)
    private BigDecimal total;

    @Column(name = "order_time", nullable = false)
    private Timestamp orderDatetime;


    public Order() {
    }
    
    public Order(Integer orderId, Reservation reservation, BigDecimal total, Timestamp orderDatetime) {
        this.orderId = orderId;
        this.reservation = reservation;
        this.total = total;
        this.orderDatetime = orderDatetime;
    }

    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }

    public void setReservation(Reservation reservation) {
        this.reservation = reservation;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public void setResDatetime(Timestamp orderDatetime) {
        this.orderDatetime = orderDatetime;
    }

    public Integer getOrderId() {
        return orderId;
    }

    public Reservation getReservation() {
        return reservation;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public Timestamp getOrderDatetime() {
        return orderDatetime;
    }

    @Override
    public String toString() {
        return "-----ORDER DETAILS-----" +
                "\nOrder id: " + orderId +
                "\nReservation id: " + (reservation != null ? reservation.getReservationId() : null)+
                "\nTotal Amount: " + total +
                "\nDate & Time: " + orderDatetime;
    }
}
