package com.Travel.Dao;

import java.util.List;

import com.Travel.Entity.Booking;

public interface BookingDAO 
{
	// Create a new booking and return booking object
	Booking createBooking(Booking booking);
	
	// Fetch all bookings from database
	List<Booking> getAllBookings();
	
	// Fetch booking details by ID
	Booking getBooking(int bookingId);
	
	//update
	Booking updateBooking(int bookingId, Booking updatedBooking);
	
	//delete
	String deleteBooking(int bookingId);
}
