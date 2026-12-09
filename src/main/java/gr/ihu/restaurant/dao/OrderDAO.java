package gr.ihu.restaurant.dao;

import gr.ihu.restaurant.entity.Order;
import gr.ihu.restaurant.entity.OrderItems;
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


    public List<OrderItems> orderDetails(Integer id){
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()){
            tx = session.beginTransaction();
            List<OrderItems> orderList = session.createQuery(
                    "SELECT oi FROM OrderItems oi INNER JOIN FETCH oi.order INNER JOIN FETCH oi.item WHERE oi.order.orderId = :id",
                    OrderItems.class
            ).setParameter("id", id).getResultList();
            tx.commit();
            return orderList;
        } catch (Exception e) {
            if(tx != null && tx.isActive()){
                tx.rollback();
            }
            e.printStackTrace();
            return List.of();
        }
    }

    public List<Order> getAllOrders() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery(
                    "SELECT o FROM Order o LEFT JOIN FETCH o.reservation",
                    Order.class
            ).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        }
    }

    public boolean deleteOrder(int orderId) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            Order o = session.find(Order.class, orderId);
            if (o != null) {
                session.remove(o);
                tx.commit();
                return true;
            }
            tx.rollback();
            return false;
        } catch (Exception e) {
            if (tx != null && tx.isActive()) tx.rollback();
            e.printStackTrace();
            throw e;
        }
    }

}
