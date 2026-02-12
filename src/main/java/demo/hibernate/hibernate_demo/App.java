package demo.hibernate.hibernate_demo;

import org.hibernate.Session;
import org.hibernate.Transaction;

import demo.hibernate.enitites.Employee;
import demo.hibernate.util.HbUtils;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	Session session = HbUtils.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

       Employee s = new Employee();
        s.setName("John");

        session.persist(s);

        tx.commit();
        session.close();

        System.out.println("Employee saved!");    }
}
