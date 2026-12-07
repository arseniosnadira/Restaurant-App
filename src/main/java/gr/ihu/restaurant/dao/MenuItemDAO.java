package gr.ihu.restaurant.dao;

import gr.ihu.restaurant.entity.MenuItem;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.List;

public class MenuItemDAO {
    private final SessionFactory sessionFactory;

    public MenuItemDAO(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public void printMenu(){
        // Για το gui μάλλον θέλει άλλη παράμετρο
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()){
            tx = session.beginTransaction();
            List<MenuItem> menu = session.createQuery("FROM MenuItem", MenuItem.class).
                    getResultList();
            tx.commit();
            menu.forEach(System.out::println);
        } catch (Exception e) {
            if(tx != null && tx.isActive()){
                tx.rollback();
            }
            e.printStackTrace();
        }
    }

    public void filteredMenuByCategory(String category){
        // Για το gui μάλλον θέλει άλλη παράμετρο
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()){
            tx = session.beginTransaction();
            List<MenuItem> menu = session.createQuery("FROM MenuItem dish WHERE dish.itemCategory = :dishCategory", MenuItem.class).
                    setParameter("dishCategory", category).
                    getResultList();
            tx.commit();
            menu.forEach(System.out::println);
        } catch (Exception e) {
            if(tx != null && tx.isActive()){
                tx.rollback();
            }
            e.printStackTrace();
        }
    }

}
