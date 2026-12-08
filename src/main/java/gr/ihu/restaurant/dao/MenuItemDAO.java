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

    public List<MenuItem> printMenu(){
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()){
            tx = session.beginTransaction();
            List<MenuItem> menu = session.createQuery("FROM MenuItem", MenuItem.class).
                    getResultList();
            tx.commit();
            return menu;
        } catch (Exception e) {
            if(tx != null && tx.isActive()){
                tx.rollback();
            }
            e.printStackTrace();
            return List.of();
        }
    }

    public List<MenuItem> filteredMenuByCategory(String category){
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()){
            tx = session.beginTransaction();
            List<MenuItem> menu = session.createQuery("FROM MenuItem dish WHERE dish.itemCategory = :dishCategory", MenuItem.class).
                    setParameter("dishCategory", category).
                    getResultList();
            tx.commit();
            return menu;
        } catch (Exception e) {
            if(tx != null && tx.isActive()){
                tx.rollback();
            }
            e.printStackTrace();
            return List.of();
        }
    }

}
