package com.Travel.DaoIMPL;

import java.util.List;
import java.util.Scanner;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.query.Query;

import com.Travel.Dao.CancellationDAO;
import com.Travel.Entity.Booking;
import com.Travel.Entity.Cancellation;
import com.Travel.Util.HibernateUtil;

public class CancellationDaoIMPL implements CancellationDAO
{
	Scanner sc = new Scanner(System.in);

	@Override
	public Cancellation createCancellation(Cancellation cancellation)
	{
		try(Session session = HibernateUtil.getSession())
		{
			session.beginTransaction();
			session.save(cancellation);

			//Update the booking status to CANCELLED
			Booking booking = cancellation.getBookingEntity();
			if (booking != null) 
			{
				booking.setStatus(Booking.Status.CANCELLED);
				session.update(booking);
			}

			session.getTransaction().commit();

			return cancellation;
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
	public List<Cancellation> getAllCancellatoins() 
	{
		try(Session session = HibernateUtil.getSession())
		{
			// Execute HQL query to retrieve all Cancellation records
			Query<Cancellation> query = session.createQuery("FROM Cancellation");
			List<Cancellation> cancellationList = query.list();
			return cancellationList;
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
	public Cancellation getCancellation(int cancellationId) 
	{
		try(Session session = HibernateUtil.getSession())
		{
			Cancellation cancellation = session.get(Cancellation.class, cancellationId);
			return cancellation;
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
	public Cancellation getCancellationByBookingId(int bookingId) 
	{
		try(Session session = HibernateUtil.getSession())
		{
			// HQL query to fetch Cancellation using Booking ID
			Query<Cancellation> query = session.createQuery("FROM Cancellation WHERE booking.bookingId = :bookingId");
			query.setParameter("bookingId", bookingId);

			Cancellation cancellation = query.uniqueResult();
			return cancellation;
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
	public Cancellation updateCancellation(int cancellationId, Cancellation updatedCancellation) 
	{

		try(Session session = HibernateUtil.getSession())
		{
			Cancellation cancellation = session.get(Cancellation.class, cancellationId);

			session.beginTransaction();

			cancellation.setCancellationId(cancellationId);
			cancellation.setReason(updatedCancellation.getReason());
			cancellation.setRefundAmount(updatedCancellation.getRefundAmount());
			cancellation.setBookingEntity(updatedCancellation.getBookingEntity());

			session.saveOrUpdate(cancellation);
			session.getTransaction().commit();

			return cancellation;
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
	public String deleteCancellation(int cancellationId) 
	{

		String message = null;

		try(Session session = HibernateUtil.getSession())
		{
			Cancellation cancellation = session.get(Cancellation.class, cancellationId);

			session.beginTransaction();

			System.out.println("Are you sure you want to delete?");
			String status = sc.next();

			if(status.equalsIgnoreCase("yes"))
			{
				session.delete(cancellation);   // delete from DB
				session.getTransaction().commit();
				session.evict(cancellation);    // remove from session cache
				message = "Cancellation deleted successfully!";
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

}
