package com.Travel.Dao;

import java.util.List;

import com.Travel.Entity.Booking;
import com.Travel.Entity.Customer;

//Provides CRUD operations and extra methods related to customer data

public interface CustomerDAO
{
	// Create a new customer and return customer object
	Customer createCustomer(Customer customer);	
	
	// Fetch all customers from database
	List<Customer> getAllCustomers();
	
	// Fetch customer details by ID
	Customer getCustomer(int customerId);
	
	// Fetch all bookings details by Customer Id
	List<Booking> getBookingByCustomerId(int customerId);
	
	// Update existing customer
	// Parameter- id and updatedCustomer and return Customer object
	Customer updateCustomer(int customerId, Customer updatedCustomer);
	
	// Delete Customer by Id
	String deleteCustomer(int customerId);
}
