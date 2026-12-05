import gr.ihu.restaurant.util.HibernateUtil;
import org.hibernate.Session;

public class TestConnection {
    public static void main(String[] args) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            System.out.println("Connection established!");
        } catch (Exception e) {
            System.out.println("Connection failed.");
        }
    }
}
