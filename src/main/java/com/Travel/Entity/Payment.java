package com.Travel.Entity;

import java.math.BigInteger;
import java.sql.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;


@Entity
@Table(name = "payments")
public class Payment 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(unique = true)
	private int paymentId;

	@OneToOne
	@JoinColumn(name = "bookingId")
	private Booking booking;

	@Column(nullable = false)
	private BigInteger amount;

	@Column(nullable = false)
	private Date paymentDate;

//	@Column(nullable = false)
//	@Enumerated(EnumType.STRING)
//	private Status status = Status.PENDING;
//
//	@Column(nullable = false)
//	private int travelersCount;
//
//	public enum Status 
//	{
//		CONFIRMED, CANCELLED, PENDING 
//	}
//	
	
	@Enumerated(EnumType.STRING)		//name of the enum constant (as a string) in the DB
	@Column(nullable = false)
	private Mode mode = Mode.CARD;		//mode is a variable that can take only one value from the Mode enum.

	//	enum (short for enumeration) is a special data type in Java.
	//	It represents a fixed set of constants.
	public enum Mode		//enum ensures that only the predefined values can ever be stored
	{
		CASH ,CARD, ONLINE
	}


	//Default constructor
	public Payment() {
		super();
		// TODO Auto-generated constructor stub
	}


	//Parameterized constructor
	public Payment(int paymentId, Booking bookingEntity, BigInteger amount, Date paymentDate, Mode mode) {
		super();
		this.paymentId = paymentId;
		this.booking = bookingEntity;
		this.amount = amount;
		this.paymentDate = paymentDate;
		this.mode = mode;
	}

	//Getter & Setter
	public int getPaymentId() {
		return paymentId;
	}


	public void setPaymentId(int paymentId) {
		this.paymentId = paymentId;
	}


	public Booking getBookingEntity() {
		return booking;
	}


	public void setBookingEntity(Booking bookingEntity) {
		this.booking = bookingEntity;
	}


	public BigInteger getAmount() {
		return amount;
	}


	public void setAmount(BigInteger amount) {
		this.amount = amount;
	}


	public Date getPaymentDate() {
		return paymentDate;
	}


	public void setPaymentDate(Date paymentDate) {
		this.paymentDate = paymentDate;
	}


	public Mode getMode() {
		return mode;
	}


	public void setMode(Mode mode) {
		this.mode = mode;
	}


	//ToString

	@Override
	public String toString() {
		return "PaymentEntity [paymentId=" + paymentId + ", booking=" + (booking != null ? booking.getBookingId() : "null") + ", amount=" + amount
				+ ", paymentDate=" + paymentDate + ", mode=" + mode + "]";
	}





}







