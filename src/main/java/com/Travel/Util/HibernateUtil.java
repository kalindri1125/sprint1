package com.Travel.Util;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.Travel.Entity.Booking;
import com.Travel.Entity.Cancellation;
import com.Travel.Entity.Customer;
import com.Travel.Entity.Hotel;
import com.Travel.Entity.Package;
import com.Travel.Entity.Payment;

public class HibernateUtil
{
	private static  final SessionFactory sessionFactory=buildSessionFactory();
	private  static SessionFactory buildSessionFactory()
	{
		try
		{
			return new Configuration().configure("hibernate.cfg.xml")
					.addAnnotatedClass(Customer.class)
					.addAnnotatedClass(Package.class)
					.addAnnotatedClass(Booking.class)
					.addAnnotatedClass(Payment.class)
					.addAnnotatedClass(Hotel.class)
					.addAnnotatedClass(Cancellation.class)
					.buildSessionFactory();

		}
		catch(Throwable e)
		{
			throw new ExceptionInInitializerError(e);
		}
	}

	public static SessionFactory getSessionFactory()
	{

		return sessionFactory;
	}

	public static Session getSession()
	{
		return getSessionFactory().openSession(); //Open session
	}
}
