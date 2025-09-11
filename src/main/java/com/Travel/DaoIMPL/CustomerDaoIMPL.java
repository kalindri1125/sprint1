package com.Travel.DaoIMPL;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.hibernate.HibernateException;
import org.hibernate.query.Query;
import org.hibernate.Session;

import com.Travel.Dao.CustomerDAO;
import com.Travel.Entity.Booking;
import com.Travel.Entity.Customer;
import com.Travel.Util.HibernateUtil;


public class CustomerDaoIMPL implements CustomerDAO
{
	Scanner sc=new Scanner(System.in);

	@Override
	public Customer createCustomer(Customer customer) 
	{
		try(Session session = HibernateUtil.getSession())
		{
			session.beginTransaction();
			session.save(customer);
			session.getTransaction().commit();

			return customer;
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
	public List<Customer> getAllCustomers() 
	{
		try(Session session = HibernateUtil.getSession())
		{
			// Execute HQL query to retrieve all Customer data
			Query<Customer> query = session.createQuery("FROM Customer");
			List<Customer> customerList = query.list();

			return customerList;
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
	public Customer getCustomer(int customerId)
	{
		try(Session session = HibernateUtil.getSession())
		{
			Customer customer = session.get(Customer.class, customerId);
			return customer;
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
	public List<Booking> getBookingByCustomerId(int customerId)
	{
		try(Session session = HibernateUtil.getSession())
		{
			Customer customer =  session.get(Customer.class, customerId);
			if(customer!=null)
			{
				List<Booking> bookings = new ArrayList<>();

				//Execute HQL query to retrieve all Booking data

				Query<Booking> query = session.createQuery("FROM Booking");
				List<Booking> bookingList = query.list();

				for(Booking b:bookingList)
				{
					if(b.getCustomerEntity().equals(customer))		//here CustomerEntity is customerId u can see This obj in Booking Entity
						bookings.add(b);
				}
				return bookings;
			}
			else
			{
				//throw new ResourceNotFoundException("Customer ID is not found");
				System.out.println("Customer ID Not Found...Try Again...");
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
		return null;
	}

	@Override
	public Customer updateCustomer(int customerId, Customer updatedCustomer) 
	{
		try(Session session = HibernateUtil.getSession())
		{
			Customer customer = session.get(Customer.class, customerId);

			session.beginTransaction();

			customer.setCustomerId(customerId);
			customer.setName(updatedCustomer.getName());
			customer.setEmail(updatedCustomer.getEmail());
			customer.setPassportNo(updatedCustomer.getPassportNo());
			customer.setPhoneNo(updatedCustomer.getPhoneNo());
			customer.setAddress(updatedCustomer.getAddress());
			customer.setBookings(updatedCustomer.getBookings());

			session.saveOrUpdate(customer);
			session.getTransaction().commit();

			return customer;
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
	public String deleteCustomer(int customerId)
	{
		String message = null;

		try(Session session = HibernateUtil.getSession())
		{
			Customer customer = session.get(Customer.class, customerId);

			session.beginTransaction();

			System.out.println("Are you sure you want to delete?");
			String status = sc.next();

			if(status.equalsIgnoreCase("yes"))
			{
				session.delete(customer);	//data will be deleted from DB
				session.getTransaction().commit();
				session.evict(customer);	//data will remove from session Cache
				message = "Customer deleted successfully!";
			}
			else
			{
				message =  "User wants to retain this object!!";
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
