package com.Travel.Service;

import java.util.List;

import com.Travel.Entity.Payment;

public interface PaymentService
{
	Payment createPayment(Payment payment);
	List<Payment> getAllPayments();
	Payment getPayment(int paymentId);
	
	//  Fetch payment details for a specific booking
	// Payment getPaymentByBookingId(int bookingId);
	
	//Fetch all payments by payment mode (CASH, CARD, ONLINE)
	List<Payment> getPaymentByMode(Payment.Mode mode);
	
	Payment updatePayment(int paymentId, Payment updatedPayment);
	String deletePayment(int paymentId);
}
