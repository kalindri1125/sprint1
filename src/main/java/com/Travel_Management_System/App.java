package com.Travel_Management_System;

//import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

//import com.Travel.Entity.Customer;
import com.Travel.Util.HibernateUtil;




/**
 * Hello world!
 */
public class App 
{
    public static void main(String[] args) 
    {
        //System.out.println("Hello World!");
    	
    	//obtain session factory
        SessionFactory factory = HibernateUtil.getSessionFactory();
               
       
        //open a new session
        Session session = factory.openSession();
        
        //begin transaction
        Transaction t = session.beginTransaction();
        
        //insert data
        
        //We can add data like this But in project we need to add multiple data so it's lengthy process, so we create mainOperation 
        //Then run AllOperation
        
        
//        Customer c1 = new Customer();
//        c1.setCustomerId("c1");
//        c1.setName("Shruti");
//        c1.setEmail("Shruti@gmail.com");
//        c1.setPhoneNo("1234567890");
//        c1.setPassportNo("P1254s0");
//        c1.setAddress("Ahmedabad");
//        
//        Customer c2 = new Customer();
//        c2.setCustomerId("c2");
//        c2.setName("Hetvi");
//        c2.setEmail("Hetvi@gmail.com");
//        c2.setPhoneNo("9988556611");
//        c2.setPassportNo("P58Hw25");
//        c2.setAddress("Surat");
       
        //Save data
     	//persistent state
//        session.save(c1);
//        session.save(c2);
//        
//        System.out.println("Record inserted.....");
//      
//        List<Customer> customer = session.createQuery("from Customer",Customer.class).getResultList();
//        System.out.println("--------------------------------Customer--------------------------------");
//        
//        for(Customer c : customer)
//        {
//        	System.out.println(c);
//        }
//        
        
        
        
        //Retrieve data
           
        
        //Display data
        
        //Commit transaction
        t.commit();
        
        //Close session
        session.close();
        
        //close session factory
        factory.close();
    }
}
