package gr.ihu.restaurant.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class InsertionDAO {
    public static <T> void insert(T item, SessionFactory sessionFactory){
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()){
            tx = session.beginTransaction();
            session.persist(item);
            tx.commit();
            //to test and make a corresponding message
            //System.out.println("Customer inserted successfully.");
        } catch (Exception e) {
            if(tx != null && tx.isActive()){
                tx.rollback();
            }
            e.printStackTrace();
            throw e;
        }
    }
}
