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

    public void cancelReservation(Integer id){
        // Για το gui μάλλον θέλει άλλη παράμετρο
        Session session = sessionFactory.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            String outputMessage= session.createQuery("SELECT cancel_a_reservation(:res)", String.class).
                    setParameter("res", id).
                    getSingleResult();
            System.out.println(outputMessage);
            tx.commit();
        } catch (Exception e) {
            if(tx != null){
                tx.rollback();
            }
            throw e;
        } finally {
            session.close();
        }

    }
}
