package com.Travel.ServiceIMPL;

import java.util.List;

import com.Travel.Dao.BookingDAO;
import com.Travel.DaoIMPL.BookingDaoIMPL;
import com.Travel.Entity.Booking;
import com.Travel.Service.BookingService;

public class BookingServiceIMPL implements BookingService
{

	BookingDAO bookingDAO = new BookingDaoIMPL();

	@Override
	public Booking createBooking(Booking booking) 
	{
		return bookingDAO.createBooking(booking);
	}

	@Override
	public List<Booking> getAllBookings()
	{
		return bookingDAO.getAllBookings();
	}

	@Override
	public Booking getBooking(int bookingId) 
	{
		return bookingDAO.getBooking(bookingId);
	}

	@Override
	public Booking updateBooking(int bookingId, Booking updatedBooking)
	{
		return bookingDAO.updateBooking(bookingId, updatedBooking);
	}

	@Override
	public String deleteBooking(int bookingId)
	{
		return bookingDAO.deleteBooking(bookingId);
	}

}
