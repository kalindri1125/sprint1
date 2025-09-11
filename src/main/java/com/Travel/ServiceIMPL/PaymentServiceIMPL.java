package com.Travel.ServiceIMPL;

import java.util.List;

import com.Travel.Dao.PaymentDAO;
import com.Travel.DaoIMPL.PaymentDaoIMPL;
import com.Travel.Entity.Payment;
import com.Travel.Entity.Payment.Mode;
import com.Travel.Service.PaymentService;

public class PaymentServiceIMPL implements PaymentService
{
	PaymentDAO paymentDAO = new PaymentDaoIMPL();

	@Override
	public Payment createPayment(Payment payment)
	{
		return paymentDAO.createPayment(payment);
	}

	@Override
	public List<Payment> getAllPayments() 
	{
		return paymentDAO.getAllPayments();
	}

	@Override
	public Payment getPayment(int paymentId)
	{
		return paymentDAO.getPayment(paymentId);
	}

	@Override
	public List<Payment> getPaymentByMode(Mode mode) 
	{
		return paymentDAO.getPaymentByMode(mode);
	}

	@Override
	public Payment updatePayment(int paymentId, Payment updatedPayment)
	{
		return paymentDAO.updatePayment(paymentId, updatedPayment);
	}

	@Override
	public String deletePayment(int paymentId)
	{
		return paymentDAO.deletePayment(paymentId);
	}
	
/*
	@Override
	public Payment getPaymentByBookingId(String bookingId) 
	{
		return paymentDAO.getPaymentByBookingId(bookingId);
	}
*/
	
}
