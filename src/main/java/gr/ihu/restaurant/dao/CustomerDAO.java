package gr.ihu.restaurant.dao;

import gr.ihu.restaurant.entity.Customer;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.List;

public class CustomerDAO {
    private final SessionFactory sessionFactory;

    public CustomerDAO(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public void insertCustomer(Customer c){
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()){
            tx = session.beginTransaction();
            session.persist(c);
            tx.commit();
        } catch (Exception e) {
            if(tx != null && tx.isActive()){
                tx.rollback();
            }
            e.printStackTrace();
            throw e;
        }
    }

    public Customer searchCustomer(String cellphone){
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()){
            tx = session.beginTransaction();
            Customer customer = session.createQuery("FROM Customer c WHERE c.cellphone = :cellphoneToSearch", Customer.class).
                    setParameter("cellphoneToSearch", cellphone).
                    getSingleResult();
            tx.commit();
            return customer;
        } catch (Exception e) {
            if(tx != null && tx.isActive()){
                tx.rollback();
            }
            e.printStackTrace();
            return null;
        }
    }

    public List<Customer> getAllCustomers() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("FROM Customer", Customer.class).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        }


    }

    public boolean deleteCustomer(int customerId) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            Customer c = session.find(Customer.class, customerId);
            if (c != null) {
                session.remove(c);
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
