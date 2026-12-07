package gr.ihu.restaurant.Threads;

import gr.ihu.restaurant.entity.MenuItem;
import gr.ihu.restaurant.entity.Order;
import gr.ihu.restaurant.entity.OrderItems;
import gr.ihu.restaurant.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.math.BigDecimal;

public class ConcurrencyDemo implements Runnable{

    private Integer itemId;
    private Integer itemQuantity;
    private Integer orderId;
    private int sleepMillis;



    public ConcurrencyDemo(Integer orderId, Integer itemId, Integer itemQuantity, int sleepMillis) {
        this.itemId = itemId;
        this.itemQuantity = itemQuantity;
        this.orderId = orderId;
        this.sleepMillis = sleepMillis;
    }

    @Override
    public void run() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        try {
            MenuItem item = session.find(MenuItem.class, itemId);
            Integer itemStock = item.getStock();
            Thread.sleep(sleepMillis);
            Order order = session.find(Order.class, orderId);
            BigDecimal bQuantity = new BigDecimal(itemQuantity.intValue());
            if (itemStock >= itemQuantity){
                item.setStock(itemStock - itemQuantity);
                BigDecimal subtotal = bQuantity.multiply(item.getPrice());
                OrderItems newItem = new OrderItems(order, item, itemQuantity, subtotal);
                session.persist(newItem);
                BigDecimal total = order.getTotal().add(subtotal);
                order.setTotal(total);
                tx.commit();
            } else {
                System.out.println("There is not enough stock for your order!");
                tx.rollback();
            }
        } catch (Exception e) {
            if(tx != null && tx.isActive()){
                tx.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}
