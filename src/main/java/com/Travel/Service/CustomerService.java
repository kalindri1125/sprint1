package com.Travel.Service;

import java.util.List;

import com.Travel.Entity.Booking;
import com.Travel.Entity.Customer;

public interface CustomerService
{
		Customer createCustomer(Customer customer);	
		List<Customer> getAllCustomers();
		Customer getCustomer(int customerId);
		List<Booking> getBookingByCustomerId(int customerId);
		Customer updateCustomer(int customerId, Customer updatedCustomer);
		String deleteCustomer(int customerId);
}
