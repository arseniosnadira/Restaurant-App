import gr.ihu.restaurant.Threads.ConcurrencyDemo;
import gr.ihu.restaurant.dao.*;
import gr.ihu.restaurant.entity.*;
import gr.ihu.restaurant.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

public class Test {
    public static void main(String[] args)  {
        /*SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
        try (Session session = sessionFactory.openSession()) {
            System.out.println("Connection established!");
        } catch (Exception e) {
            System.out.println("Connection failed.");
        }
        ReservationDAO demo1 = new ReservationDAO(sessionFactory);
        demo1.cancelReservation(100);
        OrderItemsDAO demo2 = new OrderItemsDAO(sessionFactory);
        demo2.orderItem(1,2, 100);*/
        //AuditLogDAO logDAO = new AuditLogDAO(sessionFactory);
        //logDAO.viewTableLog("reservations");
        //demo.orderItem(1, 4, 1);
        //demo.orderItem(1, 2, 100);
        //AuditLogDAO logDAO = new AuditLogDAO(sessionFactory);
        //logDAO.viewTableLog("orders");
        //CustomerDAO demo = new CustomerDAO(sessionFactory);
        //demo.searchCustomer("6987797494");
        /*ReservationDAO demo = new ReservationDAO(sessionFactory);
        OrderDAO demo = new OrderDAO(sessionFactory);
        //RestaurantTableDAO demo = new RestaurantTableDAO(sessionFactory);
        try (Session session = sessionFactory.openSession()) {
            //demo.customerReservations(session.find(Customer.class, 5));
            //demo.reservationOrders(session.find(Reservation.class, 2));
            demo.cancelReservation(1);
        } catch (Exception e) {
            System.out.println("Connection failed.");
        }*/
        /*Thread t1 = new Thread(new ConcurrencyDemo(5, 1, 1, 500));
        Thread t2 = new Thread(new ConcurrencyDemo(6, 1, 1, 2000));

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }*/
    }
}
