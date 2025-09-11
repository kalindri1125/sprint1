package com.Travel.Service;

import java.util.List;

import com.Travel.Entity.Booking;

public interface BookingService
{
		Booking createBooking(Booking booking);
		List<Booking> getAllBookings();
		Booking getBooking(int bookingId);
		Booking updateBooking(int bookingId, Booking updatedBooking);
		String deleteBooking(int bookingId);
}
