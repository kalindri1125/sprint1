package com.Travel.ServiceIMPL;

import java.util.List;

import com.Travel.Dao.HotelDAO;
import com.Travel.DaoIMPL.HotelDaoIMPL;
import com.Travel.Entity.Hotel;
import com.Travel.Service.HotelService;

public class HotelServiceIMPL implements HotelService
{
	HotelDAO hotelDAO = new HotelDaoIMPL();

	@Override
	public Hotel createHotel(Hotel hotel)
	{
		return hotelDAO.createHotel(hotel);
	}

	@Override
	public List<Hotel> getAllHotels() 
	{
		return hotelDAO.getAllHotels();
	}

	@Override
	public Hotel getHotel(int hotelId)
	{
		return hotelDAO.getHotel(hotelId);
	}

	@Override
	public Hotel updateHotel(int hotelId, Hotel updatedHotel)
	{
		return hotelDAO.updateHotel(hotelId, updatedHotel);
	}

	@Override
	public String deleteHotel(int hotelId)
	{
		return hotelDAO.deleteHotel(hotelId);
	}

}
