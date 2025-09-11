package com.Travel.DaoIMPL;

import java.util.List;
import java.util.Scanner;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.query.Query;

import com.Travel.Dao.HotelDAO;
import com.Travel.Entity.Hotel;
import com.Travel.Util.HibernateUtil;

public class HotelDaoIMPL implements HotelDAO
{

	Scanner sc = new Scanner(System.in);

	@Override
	public Hotel createHotel(Hotel hotel)
	{
		try(Session session = HibernateUtil.getSession())
		{
			session.beginTransaction();
			session.save(hotel);
			session.getTransaction().commit();

			return hotel;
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
	public List<Hotel> getAllHotels()
	{
		try(Session session = HibernateUtil.getSession())
		{
			// Execute HQL query to retrieve all Hotel data
			Query<Hotel> query = session.createQuery("FROM Hotel");
			List<Hotel> hotelList = query.list();
			return hotelList;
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
	public Hotel getHotel(int hotelId)
	{
		try(Session session = HibernateUtil.getSession())
		{
			Hotel hotel = session.get(Hotel.class, hotelId);
			return hotel;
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
	public Hotel updateHotel(int hotelId, Hotel updatedHotel)
	{
		try(Session session = HibernateUtil.getSession())
		{
			Hotel hotel = session.get(Hotel.class, hotelId);

			session.beginTransaction();

			hotel.setHotelId(hotelId);
			hotel.setName(updatedHotel.getName());
			hotel.setLocation(updatedHotel.getLocation());
			hotel.setRating(updatedHotel.getRating());
			hotel.setPackageEntity(updatedHotel.getPackageEntity());

			session.saveOrUpdate(hotel);
			session.getTransaction().commit();

			return hotel;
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
	public String deleteHotel(int hotelId)
	{

		String message = null;

		try(Session session = HibernateUtil.getSession())
		{
			Hotel hotel = session.get(Hotel.class, hotelId);

			session.beginTransaction();

			System.out.println("Are you sure you want to delete?");
			String status = sc.next();

			if(status.equalsIgnoreCase("yes"))
			{
				session.delete(hotel);   // delete from DB
				session.getTransaction().commit();
				session.evict(hotel);    // remove from session cache
				message = "Hotel deleted successfully!";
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
