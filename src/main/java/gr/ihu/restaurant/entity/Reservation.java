package gr.ihu.restaurant.entity;
import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "reservations")
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "reservation_id")
    private Integer reservationId;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "table_id")
    private RestaurantTable table;

    @Column(name = "res_datetime", nullable = false)
    private Timestamp resDatetime;

    public Reservation() {
    }
    //oxi timespamp kai to idio kai stis methodous apo katw
    public Reservation(Customer customer, RestaurantTable table) {
        this.customer = customer;
        this.table = table;
        //this.resDatetime = resDatetime;
    }

    public Integer getReservationId() {
        return reservationId;
    }

    public void setReservationId(Integer reservationId) {
        this.reservationId = reservationId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public RestaurantTable getTable() {
        return table;
    }

    public void setTable(RestaurantTable table) {
        this.table = table;
    }

    public Timestamp getResDatetime() {
        return resDatetime;
    }

    public void setResDatetime(Timestamp resDatetime) {
        this.resDatetime = resDatetime;
    }

    @Override
    public String toString() {
        return "-----RESERVATION DETAILS-----" +
                "\nReservation id: " + reservationId +
                "\nCustomer id: " + (customer != null ? customer.getCustomerId() : null)+
                "\nTable id: " + (table != null ? table.getTableId() : null) +
                "\nDate & Time: " + resDatetime;
    }
}

