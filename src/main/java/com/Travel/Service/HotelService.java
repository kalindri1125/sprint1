package com.Travel.Service;

import java.util.List;

import com.Travel.Entity.Hotel;

public interface HotelService 
{
	Hotel createHotel(Hotel hotel);
	List<Hotel> getAllHotels();
	Hotel getHotel(int hotelId);
	Hotel updateHotel(int hotelId, Hotel updatedHotel);
	String deleteHotel(int hotelId);
}
