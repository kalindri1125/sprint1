package com.Travel.ServiceIMPL;

import java.util.List;

import com.Travel.Dao.CustomerDAO;
import com.Travel.DaoIMPL.CustomerDaoIMPL;
import com.Travel.Entity.Booking;
import com.Travel.Entity.Customer;
import com.Travel.Service.CustomerService;

public class CustomerServiceIMPL implements CustomerService
{
	CustomerDAO customerDAO = new CustomerDaoIMPL();

	@Override
	public Customer createCustomer(Customer customer) 
	{
		//invoke DaoIMPL method to save customer object

		return customerDAO.createCustomer(customer);
	}

	@Override
	public List<Customer> getAllCustomers()
	{
		return customerDAO.getAllCustomers();
	}

	@Override
	public Customer getCustomer(int customerId) 
	{
		return customerDAO.getCustomer(customerId);
	}

	@Override
	public List<Booking> getBookingByCustomerId(int customerId)
	{
		return customerDAO.getBookingByCustomerId(customerId);
	}

	@Override
	public Customer updateCustomer(int customerId, Customer updatedCustomer)
	{
		return customerDAO.updateCustomer(customerId, updatedCustomer);
	}

	@Override
	public String deleteCustomer(int customerId) 
	{
		return customerDAO.deleteCustomer(customerId);
	}

}
