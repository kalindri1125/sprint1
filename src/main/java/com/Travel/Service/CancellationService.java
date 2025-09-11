package com.Travel.Service;

import java.util.List;

import com.Travel.Entity.Cancellation;

public interface CancellationService 
{
	Cancellation createCancellation(Cancellation cancellation);
	List<Cancellation> getAllCancellatoins();
	Cancellation getCancellation(int cancellationId);
	
	// Fetch cancellation record for a specific booking
	Cancellation getCancellationByBookingId(int bookingId);

	Cancellation updateCancellation(int cancellationId, Cancellation updatedCancellation);
	String deleteCancellation(int cancellationId);
}
