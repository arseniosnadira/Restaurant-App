package gr.ihu.restaurant.dao;

import gr.ihu.restaurant.log.AuditLog;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.List;

public class AuditLogDAO {
    private final SessionFactory sessionFactory;

    public AuditLogDAO(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public List<AuditLog> viewTableLog(String tableName){
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()){
            tx = session.beginTransaction();
            List<AuditLog> logs = session.createQuery("FROM AuditLog a WHERE a.tableName = :tableName", AuditLog.class).
                    setParameter("tableName", tableName).
                    getResultList();
            tx.commit();
            return logs;
        } catch (Exception e) {
            if(tx != null && tx.isActive()){
                tx.rollback();
            }
            e.printStackTrace();
            return List.of();
        }
    }
}
