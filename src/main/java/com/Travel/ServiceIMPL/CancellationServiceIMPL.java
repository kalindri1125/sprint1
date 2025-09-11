package com.Travel.ServiceIMPL;

import java.util.List;

import com.Travel.Dao.CancellationDAO;
import com.Travel.DaoIMPL.CancellationDaoIMPL;
import com.Travel.Entity.Cancellation;
import com.Travel.Service.CancellationService;

public class CancellationServiceIMPL implements CancellationService
{
	CancellationDAO cancellationDAO = new CancellationDaoIMPL();

	@Override
	public Cancellation createCancellation(Cancellation cancellation) 
	{
		return cancellationDAO.createCancellation(cancellation);
	}

	@Override
	public List<Cancellation> getAllCancellatoins()
	{
		return cancellationDAO.getAllCancellatoins();
	}

	@Override
	public Cancellation getCancellation(int cancellationId) 
	{
		return cancellationDAO.getCancellation(cancellationId);
	}

	@Override
	public Cancellation getCancellationByBookingId(int bookingId)
	{
		return cancellationDAO.getCancellationByBookingId(bookingId);
	}

	@Override
	public Cancellation updateCancellation(int cancellationId, Cancellation updatedCancellation)
	{
		return cancellationDAO.updateCancellation(cancellationId, updatedCancellation);
	}

	@Override
	public String deleteCancellation(int cancellationId)
	{
		return cancellationDAO.deleteCancellation(cancellationId);
	}

}
