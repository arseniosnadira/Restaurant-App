package gr.ihu.restaurant.Threads;

import gr.ihu.restaurant.entity.MenuItem;
import gr.ihu.restaurant.entity.Order;
import gr.ihu.restaurant.entity.OrderItems;
import gr.ihu.restaurant.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.math.BigDecimal;

import javax.swing.*;
import java.math.BigDecimal;
import java.util.function.Consumer;

public class ConcurrencyDemo implements Runnable {

    private Integer itemId;
    private Integer itemQuantity;
    private Integer orderId;
    private int sleepMillis;
    private Consumer<String> onResult;

    public ConcurrencyDemo(Integer orderId, Integer itemId, Integer itemQuantity, int sleepMillis) {
        this(orderId, itemId, itemQuantity, sleepMillis, null);
    }

    public ConcurrencyDemo(Integer orderId, Integer itemId, Integer itemQuantity, int sleepMillis, Consumer<String> onResult) {
        this.orderId = orderId;
        this.itemId = itemId;
        this.itemQuantity = itemQuantity;
        this.sleepMillis = sleepMillis;
        this.onResult = onResult;
    }

    private void notifyGui(String message) {
        if (onResult != null) {
            SwingUtilities.invokeLater(() -> onResult.accept(message));
        }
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
            if (itemStock >= itemQuantity) {
                item.setStock(itemStock - itemQuantity);
                BigDecimal subtotal = bQuantity.multiply(item.getPrice());
                OrderItems newItem = new OrderItems(order, item, itemQuantity, subtotal);
                session.persist(newItem);
                BigDecimal total = order.getTotal().add(subtotal);
                order.setTotal(total);
                tx.commit();
                notifyGui("ΕΠΙΤΥΧΙΑ: Η παραγγελία σου (#" + orderId + ") ολοκληρώθηκε! Νέο απόθεμα: " + item.getStock());
            } else {
                tx.rollback();
                notifyGui("ΑΠΟΡΡΙΨΗ: Δεν υπάρχει αρκετό απόθεμα για την παραγγελία σου.");
            }
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            e.printStackTrace();
            notifyGui("ΣΦΑΛΜΑ ΤΑΥΤΟΧΡΟΝΙΣΜΟΥ (Rollback): " + e.getMessage());
        } finally {
            session.close();
        }
    }
}

