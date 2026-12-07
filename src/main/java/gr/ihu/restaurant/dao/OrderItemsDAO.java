package gr.ihu.restaurant.dao;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class OrderItemsDAO {
    private final SessionFactory sessionFctory;


    public OrderItemsDAO(SessionFactory sessionFctory) {
        this.sessionFctory = sessionFctory;
    }

    public void orderItem (Integer orderId, Integer menuItemId, Integer amount){
        Session session = sessionFctory.openSession();
        Transaction tx = null;
        try {
            String outputMessage = session.createQuery("SELECT order_an_item(:orderId, :itemId, :amount)", String.class).
                    setParameter("orderId", orderId).
                    setParameter("itemId", menuItemId).
                    setParameter("amount", amount).
                    getSingleResult();
            System.out.println(outputMessage);
            tx.commit();
        } catch (Exception e) {
            if (tx != null){
                tx.rollback();
            }
            throw e;
        } finally {
            session.close();
        }
    }
}
