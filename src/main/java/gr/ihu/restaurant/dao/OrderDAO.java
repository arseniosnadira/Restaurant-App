package gr.ihu.restaurant.dao;

import gr.ihu.restaurant.entity.Customer;
import gr.ihu.restaurant.entity.Order;
import gr.ihu.restaurant.entity.Reservation;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.List;

public class OrderDAO {
    private final SessionFactory sessionFactory;

    public OrderDAO(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public void insertOrder(Order o){
        //InsertionDAO.insert(c, sessionFactory);
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()){
            tx = session.beginTransaction();
            session.persist(o);
            tx.commit();
            System.out.println("Order inserted successfully.");
        } catch (Exception e) {
            if(tx != null && tx.isActive()){
                tx.rollback();
            }
            e.printStackTrace();
            throw e; //TO inform GUI
        }
    }


    public void reservationOrders(Reservation r){
        // Για το gui μάλλον θέλει άλλη παράμετρο
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()){
            tx = session.beginTransaction();
            List<Order> orderList = session.createQuery("FROM Order o WHERE o.reservation.reservationId = :id", Order.class).
                    setParameter("id", r.getReservationId()).
                    getResultList();
            tx.commit();
            orderList.forEach(System.out::println);
        } catch (Exception e) {
            if(tx != null && tx.isActive()){
                tx.rollback();
            }
            e.printStackTrace();
        }
    }
}
