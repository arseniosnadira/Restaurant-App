package gr.ihu.restaurant.util;

import gr.ihu.restaurant.entity.*;
import gr.ihu.restaurant.log.AuditLog;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    private static final SessionFactory sessionFactory;

    static {
        try {
            sessionFactory = new Configuration().
                    configure().
                    addAnnotatedClass(Customer.class).
                    addAnnotatedClass(MenuItem.class).
                    addAnnotatedClass(Order.class).
                    addAnnotatedClass(OrderItems.class).
                    addAnnotatedClass(Reservation.class).
                    addAnnotatedClass(RestaurantTable.class).
                    addAnnotatedClass(AuditLog.class).
                    buildSessionFactory();
        } catch (Throwable e) {
            System.out.println("SessionFactory creation failed.");
            throw new ExceptionInInitializerError(e);
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    public static void shutDown(){
        sessionFactory.close();
    }
}
