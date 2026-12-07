package gr.ihu.restaurant.dao;

import gr.ihu.restaurant.entity.Customer;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class CustomerDAO {
    private final SessionFactory sessionFactory;

    public CustomerDAO(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public void insertCustomer(Customer c){
        //InsertionDAO.insert(c, sessionFactory);
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()){
            tx = session.beginTransaction();
            session.persist(c);
            tx.commit();
            System.out.println("Customer inserted successfully.");
        } catch (Exception e) {
            if(tx != null && tx.isActive()){
                tx.rollback();
            }
            e.printStackTrace();
            throw e;
        }
    }

    public void searchCustomer(String cellphone){
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()){
            tx = session.beginTransaction();
            Customer customer = session.createQuery("FROM Customer c WHERE c.cellphone = :cellphoneToSearch", Customer.class).
                    setParameter("cellphoneToSearch", cellphone).
                    getSingleResult();
            tx.commit();
            customer.toString();
        } catch (Exception e) {
            if(tx != null && tx.isActive()){
                tx.rollback();
            }
            e.printStackTrace();
        }
    }
}
