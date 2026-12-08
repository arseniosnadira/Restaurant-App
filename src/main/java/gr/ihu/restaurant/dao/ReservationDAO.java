package gr.ihu.restaurant.dao;

import gr.ihu.restaurant.entity.Customer;
import gr.ihu.restaurant.entity.Reservation;
import gr.ihu.restaurant.entity.RestaurantTable;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.StoredProcedureQuery;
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
            throw e;
        }
    }


    public List<Reservation> customerReservations(Integer customerId) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery(
                    "SELECT r FROM Reservation r LEFT JOIN FETCH r.customer LEFT JOIN FETCH r.table WHERE r.customer.customerId = :id",
                    Reservation.class
            ).setParameter("id", customerId).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        }
    }


    public String cancelReservation(Integer id){
        // Για το gui μάλλον θέλει άλλη παράμετρο
        Session session = sessionFactory.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            String outputMessage= session.createQuery("SELECT cancel_a_reservation(:res)", String.class).
                    setParameter("res", id).
                    getSingleResult();
            tx.commit();
            return outputMessage;
        } catch (Exception e) {
            if(tx != null){
                tx.rollback();
            }
            throw e;
        } finally {
            session.close();
        }

    }

    public List<Reservation> getAllReservations() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery(
                    "SELECT r FROM Reservation r LEFT JOIN FETCH r.customer LEFT JOIN FETCH r.table",
                    Reservation.class
            ).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        }
    }

}
