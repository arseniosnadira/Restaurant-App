package gr.ihu.restaurant.entity;
import jakarta.persistence.*;

@Entity
@Table(name = "customers")
public class Customer {
    @Id
    @Column(name = "customer_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer customer_id;

    @Column(name = "full_name", nullable = false)
    private String full_name;

    @Column(name = "phone", nullable = false)
    private String phone;

    @Column(name = "email")
    private String email;

    public Customer(){}

    public Customer(Integer id, String name, String phone, String email){
        customer_id = id;
        full_name = name;
        this.phone = phone;
        this.email = email;
    }

    public Integer getCustomer_id() {
        return customer_id;
    }

    public String getFull_name() {
        return full_name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public void setCustomer_id(Integer customer_id) {
        this.customer_id = customer_id;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setFull_name(String full_name) {
        this.full_name = full_name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public String toString() {
        return "-----CUSTOMER DETAILS-----" +
                "\nCustomer id: " + customer_id +
                "\nFull name: " + full_name +
                "\nPhone: " + phone +
                "\nEmail: " + email;
    }
}
