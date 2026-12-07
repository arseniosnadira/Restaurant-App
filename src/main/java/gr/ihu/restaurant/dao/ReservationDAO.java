package gr.ihu.restaurant.dao;

import gr.ihu.restaurant.entity.Customer;
import gr.ihu.restaurant.entity.Reservation;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.List;

public class ReservationDAO {
    private final SessionFactory sessionFactory;

    public ReservationDAO(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public void insertReservation(Reservation r){
        //InsertionDAO.insert(r, sessionFactory);
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()){
            tx = session.beginTransaction();
            session.persist(r);
            tx.commit();
            System.out.println("Reservation inserted successfully.");
        } catch (Exception e) {
            if(tx != null && tx.isActive()){
                tx.rollback();
            }
            e.printStackTrace();
        }
    }


    public void customerReservations(Customer c){
        // Για το gui μάλλον θέλει άλλη παράμετρο
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()){
            tx = session.beginTransaction();
            List<Reservation> reservationList = session.createQuery("FROM Reservation r WHERE r.customer.customerId = :id", Reservation.class).
                    setParameter("id", c.getCustomerId()).
                    getResultList();
            tx.commit();
            reservationList.forEach(System.out::println);
        } catch (Exception e) {
            if(tx != null && tx.isActive()){
                tx.rollback();
            }
            e.printStackTrace();
        }
    }
}
