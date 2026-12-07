import gr.ihu.restaurant.dao.*;
import gr.ihu.restaurant.entity.Customer;
import gr.ihu.restaurant.entity.MenuItem;
import gr.ihu.restaurant.entity.Reservation;
import gr.ihu.restaurant.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

public class Test {
    public static void main(String[] args) {
        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
        try (Session session = sessionFactory.openSession()) {
            System.out.println("Connection established!");
        } catch (Exception e) {
            System.out.println("Connection failed.");
        }
        //AuditLogDAO logDAO = new AuditLogDAO(sessionFactory);
        //logDAO.viewTableLog("orders");
        //CustomerDAO demo = new CustomerDAO(sessionFactory);
        //demo.searchCustomer("6987797494");
        //ReservationDAO demo = new ReservationDAO(sessionFactory);
        //OrderDAO demo = new OrderDAO(sessionFactory);
        RestaurantTableDAO demo = new RestaurantTableDAO(sessionFactory);
        try (Session session = sessionFactory.openSession()) {
            //demo.customerReservations(session.find(Customer.class, 5));
            //demo.reservationOrders(session.find(Reservation.class, 2));
            demo.printTables();
        } catch (Exception e) {
            System.out.println("Connection failed.");
        }

    }
}
