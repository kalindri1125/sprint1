package com.Travel.DaoIMPL;

import java.util.List;
import java.util.Scanner;

import org.hibernate.HibernateException;
import org.hibernate.query.Query;
import org.hibernate.Session;

import com.Travel.Dao.BookingDAO;
import com.Travel.Entity.Booking;
import com.Travel.Entity.Payment;
import com.Travel.Util.HibernateUtil;

public class BookingDaoIMPL implements BookingDAO
{
	Scanner sc = new Scanner(System.in);

	@Override
	public Booking createBooking(Booking booking) 
	{
		try(Session session = HibernateUtil.getSession())
		{
			session.beginTransaction();
			session.save(booking);
			session.getTransaction().commit();

			return booking;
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
	public List<Booking> getAllBookings() 
	{
		try(Session session = HibernateUtil.getSession())
		{
			// Execute HQL query to retrieve all Booking data
			Query<Booking> query = session.createQuery("FROM Booking");
			List<Booking> bookingList = query.list();

			return bookingList;
		}
		catch(HibernateException e)
		{
			System.out.println(e);
		}
		catch (Exception e)
		{
			System.out.println(e);
		}
		return null;
	}

	@Override
	public Booking getBooking(int bookingId)
	{
		try(Session session = HibernateUtil.getSession())
		{
			Booking booking = session.get(Booking.class, bookingId);
			return booking;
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
	public Booking updateBooking(int bookingId, Booking updatedBooking)
	{
		try(Session session = HibernateUtil.getSession())
		{
			Booking booking = session.get(Booking.class, bookingId);

			session.beginTransaction();

			booking.setBookingId(bookingId);
			booking.setBookingDate(updatedBooking.getBookingDate());
			booking.setStatus(updatedBooking.getStatus());
			booking.setTravelersCount(updatedBooking.getTravelersCount());
			booking.setCustomerEntity(updatedBooking.getCustomerEntity());
			booking.setPackageEntity(updatedBooking.getPackageEntity());

			session.saveOrUpdate(booking);
			session.getTransaction().commit();

			return booking;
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
	public String deleteBooking(int bookingId) 
	{
		String message = null;

		try(Session session = HibernateUtil.getSession())
		{
			Booking booking = session.get(Booking.class, bookingId);

			session.beginTransaction();

			System.out.println("Are you sure you want to delete?");
			String status = sc.next();

			if(status.equalsIgnoreCase("yes"))
			{

				session.delete(booking);   // data will be deleted from DB
				session.getTransaction().commit();
				session.evict(booking);    // data removed from session cache
				message = "Booking deleted successfully!";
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
		catch (Exception e) 
		{
			System.out.println(e);
		}

		return message;
	}

}
