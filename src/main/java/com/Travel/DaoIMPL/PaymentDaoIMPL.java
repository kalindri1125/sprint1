package com.Travel.DaoIMPL;

import java.util.List;
import java.util.Scanner;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.query.Query;

import com.Travel.Dao.PaymentDAO;
import com.Travel.Entity.Payment;
import com.Travel.Entity.Payment.Mode;
import com.Travel.Util.HibernateUtil;

public class PaymentDaoIMPL implements PaymentDAO
{
	Scanner sc = new Scanner(System.in);

	@Override
	public Payment createPayment(Payment payment) 
	{
		try(Session session = HibernateUtil.getSession())
		{
			session.beginTransaction();
			session.save(payment);
			session.getTransaction().commit();

			return payment;
		}
		catch(HibernateException e)
		{
			System.out.println(e);
		}
		catch(Exception e) 
		{
			System.out.println(e);
		}

		return null;
	}

	@Override
	public List<Payment> getAllPayments()
	{
		try(Session session = HibernateUtil.getSession())
		{
			// Execute HQL query to retrieve all Payment data
			Query<Payment> query = session.createQuery("FROM Payment");
			List<Payment> paymentList = query.list();
			return paymentList;
		}
		catch(HibernateException e)
		{
			System.out.println(e);
		}
		catch(Exception e) 
		{
			System.out.println(e);
		}

		return null;
	}

	@Override
	public Payment getPayment(int paymentId)
	{
		try(Session session = HibernateUtil.getSession())
		{
			Payment payment = session.get(Payment.class, paymentId);
			return payment;
		}
		catch(HibernateException e)
		{
			System.out.println(e);
		}
		catch(Exception e) 
		{
			System.out.println(e);
		}

		return null;
	}

	@Override
	public List<Payment> getPaymentByMode(Mode mode)
	{
		try(Session session = HibernateUtil.getSession())
		{
			// HQL query to filter by enum mode
			Query<Payment> query = session.createQuery("FROM Payment WHERE mode = :mode");
			query.setParameter("mode", mode);
			List<Payment> payments = query.list();
			return payments;
		}
		catch(HibernateException e)
		{
			System.out.println(e);
		}
		catch(Exception e) 
		{
			System.out.println(e);
		}

		return null;
	}

	@Override
	public Payment updatePayment(int paymentId, Payment updatedPayment)
	{

		try(Session session = HibernateUtil.getSession())
		{
			Payment payment = session.get(Payment.class, paymentId);

			session.beginTransaction();

			payment.setPaymentId(paymentId);
			payment.setPaymentDate(updatedPayment.getPaymentDate());
			payment.setAmount(updatedPayment.getAmount());
			payment.setMode(updatedPayment.getMode());
			payment.setBookingEntity(updatedPayment.getBookingEntity());

			session.saveOrUpdate(payment);
			session.getTransaction().commit();

			return payment;
		}
		catch(HibernateException e)
		{
			System.out.println(e);
		}
		catch(Exception e) 
		{
			System.out.println(e);
		}

		return null;
	}

	@Override
	public String deletePayment(int paymentId) 
	{

		String message = null;

		try(Session session = HibernateUtil.getSession())
		{
			Payment payment = session.get(Payment.class, paymentId);

			session.beginTransaction();

			System.out.println("Are you sure you want to delete?");
			String status = sc.next();

			if(status.equalsIgnoreCase("yes"))
			{
				session.delete(payment);   // delete from DB
				session.getTransaction().commit();
				session.evict(payment);    // remove from session cache
				message = "Payment deleted successfully!";
			}
			else
			{
				message = "User wants to retain this object!!";
			}
		}
		catch(HibernateException e)
		{
			System.out.println(e);
		}
		catch(Exception e) 
		{
			System.out.println(e);
		}

		return message;
	}



/*
	@Override
	public Payment getPaymentByBookingId(int bookingId)
	{
		try(Session session = HibernateUtil.getSession())
		{
	        // HQL query to fetch Payment using Booking ID

			Query<Payment> query =  session.createQuery("FROM Payment WHERE booking.bookingId = :bookingId");
			query.setParameter("bookingId", bookingId);

			Payment payment = query.uniqueResult();
			return payment;
		}
		catch(HibernateException e)
		{
			System.out.println(e);
		}
		catch(Exception e)
		{
			System.out.println(e);
		}

		return null;
	}
*/	 

}
