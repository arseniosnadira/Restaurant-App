package gr.ihu.restaurant.dao;

import gr.ihu.restaurant.entity.RestaurantTable;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.List;

public class RestaurantTableDAO {
    private final SessionFactory sessionFactory;

    public RestaurantTableDAO(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public void printTables(){
        // Για το gui μάλλον θέλει άλλη παράμετρο
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()){
            tx = session.beginTransaction();
            List<RestaurantTable> tables = session.createQuery("FROM RestaurantTable", RestaurantTable.class).
                    getResultList();
            tx.commit();
            tables.forEach(System.out::println);
        } catch (Exception e) {
            if(tx != null && tx.isActive()){
                tx.rollback();
            }
            e.printStackTrace();
        }
    }

}
