package gr.ihu.restaurant.entity;
import jakarta.persistence.*;

@Entity
@Table(name = "customers")
public class Customer {
    @Id
    @Column(name = "customer_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer customerId;

    @Column(name = "full_name", nullable = false)
    private String fullName;

    @Column(name = "phone", nullable = false)
    private String cellphone;

    @Column(name = "email")
    private String eMail;

    public Customer(){}
    //oxi id
    /*public Customer(Integer id, String name, String cellphone, String eMail){
        customerId = id;
        fullName = name;
        this.cellphone = cellphone;
        this.eMail = eMail;
    }*/
    //oxi set id
    public Integer getCustomerId() {
        return customerId;
    }

    public String getFullName() {
        return fullName;
    }

    public String geteMail() {
        return eMail;
    }

    public String getCellphone() {
        return cellphone;
    }

    public void setCustomerId(Integer customerId) {
        this.customerId = customerId;
    }

    public void seteMail(String eMail) {
        this.eMail = eMail;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setCellphone(String cellphone) {
        this.cellphone = cellphone;
    }

    @Override
    public String toString() {
        return "-----CUSTOMER DETAILS-----" +
                "\nCustomer id: " + customerId +
                "\nFull name: " + fullName +
                "\nPhone: " + cellphone +
                "\nEmail: " + eMail;
    }
}
