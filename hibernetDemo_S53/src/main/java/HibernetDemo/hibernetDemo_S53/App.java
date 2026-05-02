package HibernetDemo.hibernetDemo_S53;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    	StandardServiceRegistry ssr = new StandardServiceRegistryBuilder().configure().build();
    	Metadata md = new MetadataSources(ssr).getMetadataBuilder().build();
    	SessionFactory sf = md.getSessionFactoryBuilder().build();
    	Session s = sf.openSession(); 
    	Transaction t;
    	// Create Employee Object
    	Employee e = new Employee();
    	System.out.println("First Name before Update : "+e.getFname());
    	System.out.println("Second Name before Update :" +e.getLname());
    	//To update the record 2
    	e.setFname("KL");
    	e.setLname("University");
    	//Save object in the table
    	s.save(e); //Session object saves the employee object in the table
    	//Invoke the transaction
    	t = s.beginTransaction();
    	t.commit();
    	System.out.println("Record updated successfully");
    	System.out.println("First Name after Update : "+e.getFname());
    	System.out.println("Second Name after Update :" +e.getLname());

    }
}
