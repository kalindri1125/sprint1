package com.Travel.Dao;

import java.util.List;

import com.Travel.Entity.Hotel;

public interface HotelDAO
{
	Hotel createHotel(Hotel hotel);
	List<Hotel> getAllHotels();
	Hotel getHotel(int hotelId);
	Hotel updateHotel(int hotelId, Hotel updatedHotel);
	String deleteHotel(int hotelId);
}
